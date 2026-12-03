namespace Ppid.Sdk.Nucleo;

/// <summary>
/// Relógio injetável: permite testar a renovação do token e as esperas de retentativa sem dormir de verdade.
/// O cancelamento é o <see cref="CancellationToken"/>.
/// </summary>
public interface IRelogio
{
    /// <summary>Instante atual, em milissegundos desde a época Unix.</summary>
    long Agora();

    /// <summary>Espera <paramref name="ms"/> milissegundos; lança <see cref="OperationCanceledException"/> se cancelado.</summary>
    Task Dormir(long ms, CancellationToken ct);
}

/// <summary>Relógio de verdade (<see cref="DateTimeOffset.UtcNow"/> e <see cref="Task.Delay(int, CancellationToken)"/>).</summary>
public sealed class RelogioPadrao : IRelogio
{
    /// <summary>Instância única.</summary>
    public static readonly RelogioPadrao Instancia = new();

    private RelogioPadrao()
    {
    }

    /// <inheritdoc />
    public long Agora() => DateTimeOffset.UtcNow.ToUnixTimeMilliseconds();

    /// <inheritdoc />
    public Task Dormir(long ms, CancellationToken ct) =>
        ms > 0 ? Task.Delay(TimeSpan.FromMilliseconds(ms), ct) : Task.CompletedTask;

    /// <inheritdoc />
    public override string ToString() => "RelogioPadrao";
}

/// <summary>
/// Registro opcional de eventos (<c>token.trocado</c>, <c>http.retentativa</c>, <c>http.erro</c>).
/// Nunca recebe chave, segredo, <c>access_token</c> nem <c>uploadToken</c>.
/// </summary>
public interface IPpidLogger
{
    /// <param name="nivel"><c>"debug"</c>, <c>"info"</c> ou <c>"warn"</c>.</param>
    /// <param name="evento">Nome do evento.</param>
    /// <param name="dados">Campos do evento.</param>
    void Log(string nivel, string evento, IReadOnlyDictionary<string, object?>? dados);
}
