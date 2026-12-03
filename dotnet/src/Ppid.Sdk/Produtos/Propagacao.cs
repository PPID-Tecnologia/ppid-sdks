using System.Collections.Concurrent;
using Ppid.Sdk.Nucleo;

namespace Ppid.Sdk.Produtos;

/// <summary>
/// Uma operação biométrica é admitida no Core e só chega ao serviço de KYC pelo outbox, alguns centésimos de segundo
/// depois. Nessa janela o envio de imagem volta 409 <c>OPERATION_NOT_READY</c> e a leitura volta 404. As fachadas
/// esperam a propagação com este backoff, separado da retentativa genérica do núcleo.
/// </summary>
internal static class Propagacao
{
    /// <summary>Janela de propagação: até quando, depois da criação por este cliente, um 404 ainda é "não chegou".</summary>
    public const long JanelaMs = 15_000;

    /// <summary>Primeira espera entre tentativas; dobra a cada repetição até <see cref="EsperaMaximaMs"/>.</summary>
    public const long EsperaInicialMs = 250;

    public const long EsperaMaximaMs = 2_000;

    /// <summary>Espera antes da repetição <paramref name="n"/> (a partir de 0): 250, 500, 1000, 2000, 2000… (sem jitter).</summary>
    public static long Espera(int n) => Math.Min(EsperaMaximaMs, EsperaInicialMs << Math.Min(n, 10));

    /// <summary>409 <c>OPERATION_NOT_READY</c>: o KYC ainda não conhece a operação; o envio não foi aceito e pode ser repetido.</summary>
    public static bool NaoPronta(PpidError erro) => erro is { Status: 409, Code: "OPERATION_NOT_READY" };

    /// <summary>404 <c>RESOURCE_NOT_FOUND</c> (do serviço): a operação ainda não chegou ao KYC. Outro 404 (rota, gateway) não conta.</summary>
    public static bool NaoEncontrado(PpidError erro) => erro is { Status: 404, Code: "RESOURCE_NOT_FOUND" };

    /// <summary>
    /// Fim da espera pela chegada da operação no envio da imagem: o menor entre o prazo informado e a janela de 15 s,
    /// contado de <paramref name="agora"/>. Uma operação que nunca chega aparece em até 15 s.
    /// </summary>
    public static long LimiteEnvio(long agora, TimeSpan? prazo) =>
        agora + Math.Min(prazo is { } p ? (long)p.TotalMilliseconds : JanelaMs, JanelaMs);

    /// <summary>
    /// Ids criados por este cliente e o instante da criação (relógio injetado). Entradas fora da janela saem a cada
    /// registro, então o mapa não cresce sem limite. Seguro para várias threads.
    /// </summary>
    internal sealed class Recentes
    {
        private readonly ConcurrentDictionary<string, long> _criadas = new();
        private readonly IRelogio _relogio;

        public Recentes(IRelogio relogio) => _relogio = relogio;

        public void Registrar(string id)
        {
            var agora = _relogio.Agora();
            foreach (var (chave, em) in _criadas)
            {
                if (agora - em >= JanelaMs)
                {
                    _criadas.TryRemove(new KeyValuePair<string, long>(chave, em));
                }
            }
            _criadas[id] = agora;
        }

        /// <summary>Quantos ids estão no registro (testes).</summary>
        public int Tamanho => _criadas.Count;

        /// <summary>Fim da janela de propagação do id, ou nulo se o id não foi criado aqui (ou a janela já passou).</summary>
        public long? Limite(string id)
        {
            if (!_criadas.TryGetValue(id, out var em))
            {
                return null;
            }
            var limite = em + JanelaMs;
            if (_relogio.Agora() >= limite)
            {
                _criadas.TryRemove(new KeyValuePair<string, long>(id, em));
                return null;
            }
            return limite;
        }

        /// <inheritdoc />
        public override string ToString() => "Recentes";
    }

    /// <summary>
    /// Chama <paramref name="fn"/> e, enquanto o erro for <paramref name="repetir"/>, espera o backoff e chama de novo,
    /// até <paramref name="limite"/> (instante do relógio). A última tentativa acontece no limite; depois disso sobe o
    /// último erro. Cancelamento ⇒ <see cref="OperationCanceledException"/>.
    /// </summary>
    public static async Task<T> Repetir<T>(Func<Task<T>> fn, Func<PpidError, bool> repetir, long limite, IRelogio relogio,
        CancellationToken ct)
    {
        for (var n = 0; ; n++)
        {
            ct.ThrowIfCancellationRequested();
            try
            {
                return await fn().ConfigureAwait(false);
            }
            catch (PpidError erro) when (repetir(erro))
            {
                // Cancelado com o 409/404 já na mão: vale o cancelamento, como no TS e no Java.
                ct.ThrowIfCancellationRequested();
                var restante = limite - relogio.Agora();
                if (restante <= 0)
                {
                    throw;
                }
                await relogio.Dormir(Math.Min(Espera(n), restante), ct).ConfigureAwait(false);
            }
        }
    }

    /// <summary>Como <see cref="Repetir{T}"/>, para chamadas sem valor (envio de imagem).</summary>
    public static Task Repetir(Func<Task> fn, Func<PpidError, bool> repetir, long limite, IRelogio relogio,
        CancellationToken ct) =>
        Repetir(async () =>
        {
            await fn().ConfigureAwait(false);
            return true;
        }, repetir, limite, relogio, ct);

    /// <summary>Leitura de uma operação: 404 de um id criado aqui, dentro da janela, é repetido; id desconhecido sobe na hora.</summary>
    public static Task<T> Ler<T>(Func<Task<T>> fn, Recentes recentes, string id, IRelogio relogio, CancellationToken ct)
    {
        var limite = recentes.Limite(id);
        return limite is { } l ? Repetir(fn, NaoEncontrado, l, relogio, ct) : fn();
    }
}
