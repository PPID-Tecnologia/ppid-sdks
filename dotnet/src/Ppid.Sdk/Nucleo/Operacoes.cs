using System.Reflection;
using System.Text.Json;
using System.Text.RegularExpressions;

namespace Ppid.Sdk.Nucleo;

/// <summary>
/// Listas de <c>contrato/operacoes.json</c> (embutido como recurso): quais POST levam <c>Idempotency-Key</c>
/// e quais podem ser repetidos sem ela.
/// </summary>
internal static class Operacoes
{
    private sealed record Entrada(string Metodo, Regex Caminho);

    private static readonly IReadOnlyList<Entrada> Idempotentes;
    private static readonly IReadOnlyList<Entrada> RepeticaoSegura;

    static Operacoes()
    {
        using var fluxo = typeof(Operacoes).Assembly.GetManifestResourceStream("operacoes.json")
            ?? throw new InvalidOperationException("Recurso operacoes.json ausente do pacote do SDK.");
        using var doc = JsonDocument.Parse(fluxo);
        Idempotentes = Compilar(doc.RootElement.GetProperty("idempotentes"));
        RepeticaoSegura = Compilar(doc.RootElement.GetProperty("repeticaoSegura"));
    }

    /// <summary>Converte <c>"POST /v1/x/{id}/y"</c> em método + expressão do caminho (<c>{x}</c> = um segmento).</summary>
    private static IReadOnlyList<Entrada> Compilar(JsonElement entradas)
    {
        var lista = new List<Entrada>();
        foreach (var e in entradas.EnumerateArray())
        {
            var partes = e.GetString()!.Split(' ', 2);
            var segmentos = partes[1].Split('/');
            var padrao = string.Join("/", segmentos.Select(s =>
                s.StartsWith('{') && s.EndsWith('}') ? "[^/]+" : Regex.Escape(s)));
            lista.Add(new Entrada(partes[0], new Regex("^" + padrao + @"\z", RegexOptions.CultureInvariant)));
        }
        return lista;
    }

    private static bool Casa(IReadOnlyList<Entrada> lista, string metodo, string caminho)
    {
        var limpo = caminho.Length > 1 ? caminho.TrimEnd('/') : caminho;
        return lista.Any(e => e.Metodo == metodo && e.Caminho.IsMatch(limpo));
    }

    public static bool Idempotente(string metodo, string caminho) => Casa(Idempotentes, metodo, caminho);

    public static bool RepeticaoSeguraDe(string metodo, string caminho) => Casa(RepeticaoSegura, metodo, caminho);
}
