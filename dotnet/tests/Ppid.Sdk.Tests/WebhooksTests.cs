using System.Security.Cryptography;
using System.Text;
using System.Text.Json;
using Xunit;

namespace Ppid.Sdk.Tests;

/// <summary>C16: verificação de webhooks (Standard Webhooks) pela biblioteca oficial.</summary>
public sealed class WebhooksTests
{
    // Segredo de teste no formato do padrão: whsec_ + base64. Nunca um segredo real.
    private static readonly byte[] ChaveBruta = Encoding.UTF8.GetBytes("segredo-de-teste-0123456789abcdef");
    private static readonly string Segredo = "whsec_" + Convert.ToBase64String(ChaveBruta);

    private static readonly byte[] Corpo = Encoding.UTF8.GetBytes("{\"type\":\"dossier.settled\",\"data\":{\"id\":\"dos_1\",\"valor\":12345678901234567890.5,\"nome\":\"ação\"}}");

    private static long Agora() => DateTimeOffset.UtcNow.ToUnixTimeSeconds();

    // A assinatura é calculada aqui, sem a biblioteca, para o teste não depender do que ele verifica.
    private static string Assinar(string id, long timestamp, byte[] corpo, byte[]? chave = null)
    {
        var conteudo = Encoding.UTF8.GetBytes($"{id}.{timestamp}.").Concat(corpo).ToArray();
        using var hmac = new HMACSHA256(chave ?? ChaveBruta);
        return "v1," + Convert.ToBase64String(hmac.ComputeHash(conteudo));
    }

    private static Dictionary<string, string> Cabecalhos(long? timestamp = null, string id = "msg_1", string? assinatura = null, byte[]? corpo = null)
    {
        var t = timestamp ?? Agora();
        return new Dictionary<string, string>
        {
            ["webhook-id"] = id,
            ["webhook-timestamp"] = t.ToString(),
            ["webhook-signature"] = assinatura ?? Assinar(id, t, corpo ?? Corpo),
        };
    }

    [Fact]
    public void C16_assinatura_valida_devolve_o_evento_json()
    {
        var evento = Webhooks.Verificar(Corpo, Cabecalhos(), Segredo);

        Assert.Equal("dossier.settled", evento.GetProperty("type").GetString());
        Assert.Equal("dos_1", evento.GetProperty("data").GetProperty("id").GetString());
        Assert.Equal("ação", evento.GetProperty("data").GetProperty("nome").GetString());
    }

    [Fact]
    public void C16_o_evento_devolvido_sobrevive_ao_descarte_do_documento_e_mantem_a_precisao_dos_numeros()
    {
        var evento = Webhooks.Verificar(Corpo, Cabecalhos(), Segredo);

        GC.Collect();
        Assert.Equal("12345678901234567890.5", evento.GetProperty("data").GetProperty("valor").GetRawText());
    }

    [Fact]
    public void C16_nomes_dos_cabecalhos_nao_diferenciam_maiusculas()
    {
        var originais = Cabecalhos();
        var cabecalhos = new Dictionary<string, string>
        {
            ["Webhook-Id"] = originais["webhook-id"],
            ["WEBHOOK-TIMESTAMP"] = originais["webhook-timestamp"],
            ["Webhook-Signature"] = originais["webhook-signature"],
        };

        Assert.Equal("dossier.settled", Webhooks.Verificar(Corpo, cabecalhos, Segredo).GetProperty("type").GetString());
    }

    [Fact]
    public void C16_varias_assinaturas_com_uma_valida_e_aceito()
    {
        var t = Agora();
        var errada = Assinar("msg_1", t, Corpo, Encoding.UTF8.GetBytes("outro-segredo-qualquer-0123456789"));
        var certa = Assinar("msg_1", t, Corpo);
        var cabecalhos = Cabecalhos(t, assinatura: errada + " " + certa + " v1,ZZZZ");

        Webhooks.Verificar(Corpo, cabecalhos, Segredo);
    }

    [Fact]
    public void C16_assinatura_errada_e_recusada()
    {
        var cabecalhos = Cabecalhos(assinatura: Assinar("msg_1", Agora(), Corpo, Encoding.UTF8.GetBytes("outro-segredo-qualquer-0123456789")));

        Assert.Throws<WebhookInvalido>(() => Webhooks.Verificar(Corpo, cabecalhos, Segredo));
    }

    [Fact]
    public void C16_corpo_alterado_e_recusado()
    {
        var alterado = Encoding.UTF8.GetBytes(Encoding.UTF8.GetString(Corpo).Replace("dos_1", "dos_2"));

        Assert.Throws<WebhookInvalido>(() => Webhooks.Verificar(alterado, Cabecalhos(), Segredo));
    }

    [Fact]
    public void C16_timestamp_com_mais_de_5_minutos_e_recusado_no_passado_e_no_futuro()
    {
        Assert.Throws<WebhookInvalido>(() => Webhooks.Verificar(Corpo, Cabecalhos(Agora() - 6 * 60), Segredo));
        Assert.Throws<WebhookInvalido>(() => Webhooks.Verificar(Corpo, Cabecalhos(Agora() + 6 * 60), Segredo));
    }

    [Fact]
    public void C16_timestamp_dentro_de_5_minutos_e_aceito()
    {
        Webhooks.Verificar(Corpo, Cabecalhos(Agora() - 4 * 60), Segredo);
        Webhooks.Verificar(Corpo, Cabecalhos(Agora() + 4 * 60), Segredo);
    }

    [Theory]
    [InlineData("webhook-id")]
    [InlineData("webhook-timestamp")]
    [InlineData("webhook-signature")]
    public void C16_cabecalho_ausente_e_recusado(string ausente)
    {
        var cabecalhos = Cabecalhos();
        cabecalhos.Remove(ausente);

        Assert.Throws<WebhookInvalido>(() => Webhooks.Verificar(Corpo, cabecalhos, Segredo));
    }

    [Fact]
    public void C16_timestamp_que_nao_e_numero_e_recusado()
    {
        var cabecalhos = Cabecalhos();
        cabecalhos["webhook-timestamp"] = "ontem";

        Assert.Throws<WebhookInvalido>(() => Webhooks.Verificar(Corpo, cabecalhos, Segredo));
    }

    [Fact]
    public void C16_cabecalhos_com_caracteres_invalidos_sao_recusados_sem_excecao_estranha()
    {
        var cabecalhos = Cabecalhos();
        cabecalhos["webhook-id"] = "msg\r\n1";

        Assert.Throws<WebhookInvalido>(() => Webhooks.Verificar(Corpo, cabecalhos, Segredo));
    }

    [Fact]
    public void C16_segredo_invalido_ou_vazio_e_recusado_e_nunca_aparece_na_mensagem()
    {
        var cabecalhos = Cabecalhos();
        var invalido = "whsec_isto-nao-e-base64-SEGREDO-VAZADO!!";

        var e1 = Assert.Throws<WebhookInvalido>(() => Webhooks.Verificar(Corpo, cabecalhos, invalido));
        var e2 = Assert.Throws<WebhookInvalido>(() => Webhooks.Verificar(Corpo, cabecalhos, ""));
        var e3 = Assert.Throws<WebhookInvalido>(() => Webhooks.Verificar(Corpo, cabecalhos, "whsec_" + Convert.ToBase64String(Encoding.UTF8.GetBytes("outro-segredo-qualquer-0123456789"))));

        foreach (var e in new[] { e1, e2, e3 })
        {
            Assert.DoesNotContain("SEGREDO-VAZADO", e.ToString());
            Assert.DoesNotContain(Convert.ToBase64String(ChaveBruta), e.ToString());
            Assert.DoesNotContain("whsec_", e.ToString());
        }
    }

    [Fact]
    public void C16_segredo_sem_prefixo_whsec_tambem_funciona()
    {
        Webhooks.Verificar(Corpo, Cabecalhos(), Convert.ToBase64String(ChaveBruta));
    }

    [Fact]
    public void C16_corpo_assinado_que_nao_e_json_objeto_e_recusado()
    {
        foreach (var texto in new[] { "isto nao e json", "[1,2,3]", "\"texto\"" })
        {
            var corpo = Encoding.UTF8.GetBytes(texto);

            Assert.Throws<WebhookInvalido>(() => Webhooks.Verificar(corpo, Cabecalhos(corpo: corpo), Segredo));
        }
    }

    [Fact]
    public void C16_corpo_com_bytes_utf8_invalidos_e_recusado()
    {
        var corpo = new byte[] { (byte)'{', 0xFF, 0xFE, (byte)'}' };

        Assert.Throws<WebhookInvalido>(() => Webhooks.Verificar(corpo, Cabecalhos(corpo: corpo), Segredo));
    }

    [Fact]
    public void C16_o_tipo_de_retorno_e_json_element()
    {
        JsonElement evento = Webhooks.Verificar(Corpo, Cabecalhos(), Segredo);

        Assert.Equal(JsonValueKind.Object, evento.ValueKind);
    }
}
