namespace Ppid.Sdk.Produtos;

/// <summary>Opções comuns dos quatro <c>AguardarAsync</c>.</summary>
public sealed class OpcoesAguardar
{
    /// <summary>
    /// Tempo máximo de espera pelo resultado final. Ausente: dossiê 150 s; FaceMatch e liveness passiva 60 s;
    /// liveness ativa até <c>expiraEm</c> + 30 s (sessão aberta por este cliente) ou 10 min.
    /// </summary>
    public TimeSpan? Prazo { get; init; }

    /// <inheritdoc />
    public override string ToString() => "OpcoesAguardar";
}
