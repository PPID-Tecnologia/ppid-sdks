using System.Net;
using System.Text;
using System.Text.Json;
using StandardWebhooks;
using StandardWebhooks.Exceptions;

namespace Ppid.Sdk;

/// <summary>A assinatura, a data ou os cabeçalhos do webhook não conferem. A mensagem nunca revela o segredo.</summary>
public sealed class WebhookInvalido : Exception
{
    /// <summary>Cria o erro.</summary>
    public WebhookInvalido(string mensagem)
        : base(mensagem)
    {
    }
}

/// <summary>
/// Verificação de webhooks da PPID (padrão Standard Webhooks) pela biblioteca oficial: cabeçalhos
/// <c>webhook-id</c>, <c>webhook-timestamp</c> e <c>webhook-signature</c> (nomes sem diferenciar maiúsculas),
/// tolerância de 5 minutos, várias assinaturas separadas por espaço.
/// </summary>
public static class Webhooks
{
    private static readonly UTF8Encoding Utf8Estrito = new(false, true);

    /// <summary>
    /// Confere a assinatura e devolve o evento como JSON. <paramref name="corpo"/> são os bytes exatos recebidos
    /// (sem reserializar). Falha ⇒ <see cref="WebhookInvalido"/>.
    /// </summary>
    public static JsonElement Verificar(byte[] corpo, IDictionary<string, string> cabecalhos, string segredo)
    {
        ArgumentNullException.ThrowIfNull(corpo);
        ArgumentNullException.ThrowIfNull(cabecalhos);
        if (string.IsNullOrEmpty(segredo))
        {
            throw new WebhookInvalido("O segredo do webhook não foi informado.");
        }
        var minusculas = new Dictionary<string, string>(StringComparer.OrdinalIgnoreCase);
        foreach (var (nome, valor) in cabecalhos)
        {
            minusculas[nome] = valor;
        }

        Webhook webhook;
        try
        {
            webhook = new Webhook(segredo);
        }
        catch (Exception e) when (e is FormatException or EmptyWebhookSecretException or ArgumentException)
        {
            throw new WebhookInvalido("O segredo do webhook é inválido.");
        }

        string texto;
        try
        {
            texto = Utf8Estrito.GetString(corpo);
        }
        catch (DecoderFallbackException)
        {
            throw new WebhookInvalido("O corpo do webhook não é UTF-8 válido.");
        }

        try
        {
            // A versão 1.3.0 só aceita a coleção de cabeçalhos do .NET (que já ignora maiúsculas e minúsculas).
            var colecao = new WebHeaderCollection();
            foreach (var nome in new[] { "webhook-id", "webhook-timestamp", "webhook-signature" })
            {
                if (minusculas.TryGetValue(nome, out var valor))
                {
                    colecao.Add(nome, valor);
                }
            }
            webhook.Verify(texto, colecao);
        }
        catch (Exception e) when (e is WebhookVerificationException or ArgumentException)
        {
            throw new WebhookInvalido("Assinatura do webhook inválida, vencida ou com cabeçalhos ausentes.");
        }

        try
        {
            using var doc = JsonDocument.Parse(corpo);
            if (doc.RootElement.ValueKind != JsonValueKind.Object)
            {
                throw new WebhookInvalido("O corpo do webhook não é um objeto JSON.");
            }
            return doc.RootElement.Clone();
        }
        catch (JsonException)
        {
            throw new WebhookInvalido("O corpo do webhook não é JSON válido.");
        }
    }
}
