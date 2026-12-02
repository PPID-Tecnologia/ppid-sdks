using System.Text.Json;

namespace Ppid.Sdk.Nucleo;

/// <summary>
/// Erro devolvido pela API (ou falha de rede, de tempo ou de chave, com <see cref="Status"/> 0).
/// Nunca carrega chave nem token.
/// </summary>
public class PpidError : Exception
{
    /// <summary>Status HTTP (0 quando não houve resposta: rede, tempo ou chave inválida).</summary>
    public int Status { get; }

    /// <summary>Código estável do erro (ex.: <c>NOT_FOUND</c>), ou nulo.</summary>
    public string? Code { get; }

    /// <summary>Título do problema.</summary>
    public string? Title { get; }

    /// <summary>Detalhe do problema.</summary>
    public string? Detail { get; }

    /// <summary>Repetir a mesma requisição é seguro.</summary>
    public bool Retryable { get; }

    /// <summary>Identificador de correlação, para suporte.</summary>
    public string? CorrelationId { get; }

    /// <summary>Campo <c>instance</c> do problem+json.</summary>
    public string? Instance { get; }

    /// <summary>Campo <c>type</c> do problem+json.</summary>
    public string? Type { get; }

    /// <summary>Cria o erro; a mensagem é montada só com campos do servidor, nunca com chave nem token.</summary>
    public PpidError(int status, string? code, string? title, string? detail, bool retryable,
        string? correlationId = null, string? instance = null, string? type = null, Exception? causa = null)
        : base(MontarMensagem(status, code, title, detail, correlationId), causa)
    {
        Status = status;
        Code = code;
        Title = title;
        Detail = detail;
        Retryable = retryable;
        CorrelationId = correlationId;
        Instance = instance;
        Type = type;
    }

    private static string MontarMensagem(int status, string? code, string? title, string? detail, string? correlationId)
    {
        var titulo = title ?? (status != 0 ? $"Erro HTTP {status}" : "Falha na chamada");
        var sb = new System.Text.StringBuilder(titulo);
        if (!string.IsNullOrEmpty(detail))
        {
            sb.Append(": ").Append(detail);
        }
        sb.Append(" (status ").Append(status);
        if (!string.IsNullOrEmpty(code))
        {
            sb.Append(", ").Append(code);
        }
        if (!string.IsNullOrEmpty(correlationId))
        {
            sb.Append(", correlationId ").Append(correlationId);
        }
        return sb.Append(')').ToString();
    }

    /// <summary>Falha de transporte (rede ou tempo), sem resposta do servidor; a causa fica em <see cref="Exception.InnerException"/>.</summary>
    internal static PpidError DeRede(bool tempo, long timeoutMs, Exception? causa) =>
        tempo
            ? new PpidError(0, "TEMPO_ESGOTADO", "Tempo esgotado",
                $"O servidor não respondeu em {timeoutMs} ms.", true, causa: causa)
            : new PpidError(0, "FALHA_DE_REDE", "Falha de rede",
                "Não foi possível falar com o servidor.", true, causa: causa);

    private static string? Texto(JsonElement o, string campo) =>
        o.TryGetProperty(campo, out var e) && e.ValueKind == JsonValueKind.String ? e.GetString() : null;

    /// <summary>
    /// Monta um <see cref="PpidError"/> a partir do corpo <c>problem+json</c> (ou de um erro OAuth
    /// <c>{error, error_description}</c>). Corpo vazio ou ilegível ⇒ só o status.
    /// </summary>
    public static PpidError DeProblema(int status, string? corpo)
    {
        JsonDocument? doc = null;
        try
        {
            if (!string.IsNullOrWhiteSpace(corpo))
            {
                doc = JsonDocument.Parse(corpo);
            }
        }
        catch (JsonException)
        {
            // corpo que não é JSON: fica só o status
        }
        using (doc)
        {
            var o = doc is { RootElement.ValueKind: JsonValueKind.Object } ? doc.RootElement : default;
            if (o.ValueKind != JsonValueKind.Object)
            {
                return new PpidError(status, null, null, null, false);
            }
            var st = o.TryGetProperty("status", out var s) && s.ValueKind == JsonValueKind.Number && s.TryGetInt32(out var n)
                ? n : status;
            var code = Texto(o, "code") ?? Texto(o, "error");
            var detail = Texto(o, "detail") ?? Texto(o, "error_description");
            var retryable = o.TryGetProperty("retryable", out var r) && r.ValueKind == JsonValueKind.True;
            return new PpidError(st, code, Texto(o, "title"), detail, retryable,
                Texto(o, "correlationId"), Texto(o, "instance"), Texto(o, "type"));
        }
    }
}

/// <summary>O prazo de espera de uma operação acabou antes do resultado final.</summary>
public class PpidTempoEsgotado : Exception
{
    /// <summary>Identificador da operação que ainda não terminou.</summary>
    public string OperacaoId { get; }

    /// <summary>Cria o erro de prazo.</summary>
    public PpidTempoEsgotado(string operacaoId, long prazoMs)
        : base($"O prazo de {prazoMs} ms acabou antes do resultado final da operação {operacaoId}.")
    {
        OperacaoId = operacaoId;
    }
}
