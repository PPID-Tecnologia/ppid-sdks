using System.Text.RegularExpressions;
using Ppid.Sdk.Nucleo;

namespace Ppid.Sdk.Produtos;

/// <summary>
/// Imagem de entrada (JPEG, PNG ou WebP): bytes ou texto já em base64 (aceita o prefixo <c>data:...;base64,</c>).
/// O contrato descreve as imagens como base64 (<c>format: byte</c>); o Kiota serializa <c>byte[]</c> nesse formato.
/// Texto que não é base64 falha na criação, antes de qualquer chamada de rede (<see cref="PpidError"/>
/// <c>IMAGEM_INVALIDA</c>). Não guarda segredo; o <c>ToString</c> mostra só o tamanho.
/// </summary>
public sealed class Imagem
{
    private static readonly Regex PrefixoDataUrl = new(@"^data:[^,]*;base64,", RegexOptions.IgnoreCase | RegexOptions.CultureInvariant);
    private static readonly Regex Base64 = new(@"^[A-Za-z0-9+/_-]+={0,2}\z", RegexOptions.CultureInvariant);
    private static readonly Regex Espacos = new(@"\s+", RegexOptions.CultureInvariant);

    private readonly byte[] _bytes;

    private Imagem(byte[] bytes)
    {
        _bytes = bytes;
    }

    /// <summary>Imagem a partir dos bytes (o vetor é copiado). <paramref name="campo"/> só aparece na mensagem de erro.</summary>
    public static Imagem DeBytes(byte[]? bytes, string campo = "imagem")
    {
        if (bytes is null || bytes.Length == 0)
        {
            throw Invalida(campo, "está vazio");
        }
        return new Imagem((byte[])bytes.Clone());
    }

    /// <summary>Imagem a partir de texto base64 (comum ou URL-safe, com ou sem preenchimento).</summary>
    public static Imagem DeBase64(string? texto, string campo = "imagem")
    {
        if (texto is null)
        {
            throw Invalida(campo, "não foi informado");
        }
        var limpo = Espacos.Replace(PrefixoDataUrl.Replace(texto, "", 1), "");
        if (limpo.Length == 0 || !Base64.IsMatch(limpo))
        {
            throw Invalida(campo, "não é uma imagem em bytes nem texto base64");
        }
        var padrao = limpo.Replace('-', '+').Replace('_', '/');
        var sobra = padrao.Length % 4;
        if (sobra == 1)
        {
            throw Invalida(campo, "não é uma imagem em bytes nem texto base64");
        }
        if (sobra != 0 && !padrao.EndsWith('='))
        {
            padrao += new string('=', 4 - sobra);
        }
        try
        {
            return new Imagem(Convert.FromBase64String(padrao));
        }
        catch (FormatException)
        {
            throw Invalida(campo, "não é uma imagem em bytes nem texto base64");
        }
    }

    /// <summary>Bytes ⇒ imagem (valida; vazio lança <see cref="PpidError"/>).</summary>
    public static implicit operator Imagem(byte[] bytes) => DeBytes(bytes);

    /// <summary>Texto base64 ⇒ imagem (valida; inválido lança <see cref="PpidError"/>).</summary>
    public static implicit operator Imagem(string base64) => DeBase64(base64);

    /// <summary>Cópia dos bytes da imagem.</summary>
    public byte[] Bytes() => (byte[])_bytes.Clone();

    internal byte[] BytesInternos => _bytes;

    private static PpidError Invalida(string campo, string motivo) =>
        new(0, "IMAGEM_INVALIDA", "Imagem inválida", $"O campo {campo} {motivo}.", false);

    /// <inheritdoc />
    public override string ToString() => $"Imagem[{_bytes.Length} bytes]";
}
