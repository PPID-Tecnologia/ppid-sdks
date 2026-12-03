using System.Text;
using System.Text.RegularExpressions;

namespace Ppid.Sdk.Nucleo;

/// <summary>
/// Chave de API já conferida. Guarda só o <c>client_id</c> e o ambiente: o texto da chave não fica aqui.
/// </summary>
internal sealed class Chave
{
    // Forma: <sbx|live>_key_<id 26 Crockford>_<segredo 52>_<crc 7> (Crockford minúsculo, sem i, l, o, u).
    private const string Alfabeto = "0123456789abcdefghjkmnpqrstvwxyz";
    private static readonly Regex Forma = new(
        @"^(?<amb>sbx|live)_key_(?<id>[0-9a-hjkmnp-tv-z]{26})_[0-9a-hjkmnp-tv-z]{52}_(?<crc>[0-9a-hjkmnp-tv-z]{7})\z",
        RegexOptions.CultureInvariant);

    private static readonly uint[] TabelaCrc = MontarTabelaCrc();

    /// <summary><c>apk_&lt;id&gt;</c>: o <c>client_id</c> da troca de token.</summary>
    public string ClientId { get; }

    /// <summary><c>"sandbox"</c> ou <c>"producao"</c>.</summary>
    public string Ambiente { get; }

    private Chave(string clientId, string ambiente)
    {
        ClientId = clientId;
        Ambiente = ambiente;
    }

    /// <inheritdoc />
    public override string ToString() => $"Chave[ambiente={Ambiente}]";

    private static PpidError Invalida() =>
        new(0, "CHAVE_INVALIDA", "Chave de API inválida",
            "A chave não tem a forma esperada (sbx_key_… ou live_key_…). Confira se foi copiada por inteiro.", false);

    private static uint[] MontarTabelaCrc()
    {
        var tabela = new uint[256];
        for (uint i = 0; i < 256; i++)
        {
            var c = i;
            for (var k = 0; k < 8; k++)
            {
                c = (c & 1) != 0 ? 0xEDB88320u ^ (c >> 1) : c >> 1;
            }
            tabela[i] = c;
        }
        return tabela;
    }

    private static uint Crc32(byte[] dados)
    {
        var c = 0xFFFFFFFFu;
        foreach (var b in dados)
        {
            c = TabelaCrc[(c ^ b) & 0xFF] ^ (c >> 8);
        }
        return c ^ 0xFFFFFFFFu;
    }

    private static string Crockford(long valor, int tamanho)
    {
        var saida = new char[tamanho];
        var resto = valor;
        for (var i = tamanho - 1; i >= 0; i--)
        {
            saida[i] = Alfabeto[(int)(resto % 32)];
            resto /= 32;
        }
        return new string(saida);
    }

    /// <summary>
    /// Confere a forma e o CRC da chave. Chave malformada ⇒ <see cref="PpidError"/> (código <c>CHAVE_INVALIDA</c>);
    /// a mensagem nunca traz o texto da chave.
    /// </summary>
    public static Chave Ler(string? texto)
    {
        if (texto is null || texto.Length > 120)
        {
            throw Invalida();
        }
        var m = Forma.Match(texto);
        if (!m.Success)
        {
            throw Invalida();
        }
        var corpo = Encoding.ASCII.GetBytes(texto.AsSpan(0, texto.Length - 8).ToString());
        if (Crockford(Crc32(corpo), 7) != m.Groups["crc"].Value)
        {
            throw Invalida();
        }
        return new Chave("apk_" + m.Groups["id"].Value, m.Groups["amb"].Value == "sbx" ? "sandbox" : "producao");
    }
}
