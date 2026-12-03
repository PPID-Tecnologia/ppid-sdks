// Exemplo: criar um dossiê, aguardar o desfecho e ler o resultado.
// Em um projeto console (.NET 8+) com `dotnet add package Ppid.Sdk`, use este arquivo como Program.cs:
//   PPID_CHAVE=sbx_key_... PPID_PRODUTO=prd_... dotnet run
using Ppid.Sdk;
using Ppid.Sdk.Nucleo;
using Ppid.Sdk.Produtos;

var chave = Environment.GetEnvironmentVariable("PPID_CHAVE") ?? "";
var produto = Environment.GetEnvironmentVariable("PPID_PRODUTO") ?? "";
using var cliente = new PpidClient(new PpidClientOptions { Chave = chave });

try
{
    var r = await cliente.Dossies.CriarEAguardarResultadoAsync(new CriarDossieParametros
    {
        ProdutoId = produto,
        Entradas = new Dictionary<string, object?> { ["cpf"] = "00000000191" }, // entradas do seu produto
        // CenarioSandbox = "completo", // só na sandbox
    });
    Console.WriteLine($"ambiente={cliente.Ambiente} dossiê={r.Dossie.Id} desfecho={r.Dossie.Outcome}");
    Console.WriteLine(r.Resultado);
}
catch (PpidTempoEsgotado e)
{
    Console.Error.WriteLine($"o dossiê {e.OperacaoId} ainda não assentou; consulte depois com Dossies.ObterAsync");
    return 1;
}
catch (PpidError e)
{
    Console.Error.WriteLine($"erro {e.Status} {e.Code}: {e.Detail ?? e.Title} (correlação {e.CorrelationId})");
    return 1;
}
return 0;
