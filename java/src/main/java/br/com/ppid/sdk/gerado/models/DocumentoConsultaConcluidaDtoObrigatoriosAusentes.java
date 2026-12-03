package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum DocumentoConsultaConcluidaDtoObrigatoriosAusentes implements ValuedEnum {
    Nome("nome"),
    NomeSocial("nomeSocial"),
    DataNascimento("dataNascimento"),
    Sexo("sexo"),
    Nacionalidade("nacionalidade"),
    Cpf("cpf"),
    Cin("cin"),
    PisPasepNit("pisPasepNit"),
    Cns("cns"),
    NaturalidadeMunicipio("naturalidade.municipio"),
    NaturalidadeUf("naturalidade.uf"),
    FiliacaoMae("filiacao.mae"),
    FiliacaoPai("filiacao.pai"),
    FiliacaoAvosMaternos("filiacao.avosMaternos"),
    FiliacaoAvosPaternos("filiacao.avosPaternos"),
    RgNumero("rg.numero"),
    RgOrgaoEmissor("rg.orgaoEmissor"),
    RgUf("rg.uf"),
    RgDataExpedicao("rg.dataExpedicao"),
    TituloEleitorNumero("tituloEleitor.numero"),
    TituloEleitorZona("tituloEleitor.zona"),
    TituloEleitorSecao("tituloEleitor.secao"),
    CtpsNumero("ctps.numero"),
    CtpsSerie("ctps.serie"),
    CtpsUf("ctps.uf"),
    CnhNumeroRegistro("cnh.numeroRegistro"),
    CnhCategoria("cnh.categoria"),
    CnhPrimeiraHabilitacao("cnh.primeiraHabilitacao"),
    CnhRenach("cnh.renach"),
    CnhEspelho("cnh.espelho"),
    CnhObservacoes("cnh.observacoes"),
    CertidaoMatricula("certidao.matricula"),
    CertidaoCartorio("certidao.cartorio"),
    CertidaoLivro("certidao.livro"),
    CertidaoFolha("certidao.folha"),
    CertidaoTermo("certidao.termo"),
    CertidaoDataRegistro("certidao.dataRegistro"),
    CertidaoHoraNascimento("certidao.horaNascimento"),
    CertidaoGemeo("certidao.gemeo"),
    EstrangeiroRnm("estrangeiro.rnm"),
    EstrangeiroClassificacao("estrangeiro.classificacao"),
    EstrangeiroPassaporte("estrangeiro.passaporte"),
    EmissaoDataEmissao("emissao.dataEmissao"),
    EmissaoValidade("emissao.validade"),
    EmissaoVia("emissao.via"),
    EmissaoLocal("emissao.local");
    public final String value;
    DocumentoConsultaConcluidaDtoObrigatoriosAusentes(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static DocumentoConsultaConcluidaDtoObrigatoriosAusentes forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "nome": return Nome;
            case "nomeSocial": return NomeSocial;
            case "dataNascimento": return DataNascimento;
            case "sexo": return Sexo;
            case "nacionalidade": return Nacionalidade;
            case "cpf": return Cpf;
            case "cin": return Cin;
            case "pisPasepNit": return PisPasepNit;
            case "cns": return Cns;
            case "naturalidade.municipio": return NaturalidadeMunicipio;
            case "naturalidade.uf": return NaturalidadeUf;
            case "filiacao.mae": return FiliacaoMae;
            case "filiacao.pai": return FiliacaoPai;
            case "filiacao.avosMaternos": return FiliacaoAvosMaternos;
            case "filiacao.avosPaternos": return FiliacaoAvosPaternos;
            case "rg.numero": return RgNumero;
            case "rg.orgaoEmissor": return RgOrgaoEmissor;
            case "rg.uf": return RgUf;
            case "rg.dataExpedicao": return RgDataExpedicao;
            case "tituloEleitor.numero": return TituloEleitorNumero;
            case "tituloEleitor.zona": return TituloEleitorZona;
            case "tituloEleitor.secao": return TituloEleitorSecao;
            case "ctps.numero": return CtpsNumero;
            case "ctps.serie": return CtpsSerie;
            case "ctps.uf": return CtpsUf;
            case "cnh.numeroRegistro": return CnhNumeroRegistro;
            case "cnh.categoria": return CnhCategoria;
            case "cnh.primeiraHabilitacao": return CnhPrimeiraHabilitacao;
            case "cnh.renach": return CnhRenach;
            case "cnh.espelho": return CnhEspelho;
            case "cnh.observacoes": return CnhObservacoes;
            case "certidao.matricula": return CertidaoMatricula;
            case "certidao.cartorio": return CertidaoCartorio;
            case "certidao.livro": return CertidaoLivro;
            case "certidao.folha": return CertidaoFolha;
            case "certidao.termo": return CertidaoTermo;
            case "certidao.dataRegistro": return CertidaoDataRegistro;
            case "certidao.horaNascimento": return CertidaoHoraNascimento;
            case "certidao.gemeo": return CertidaoGemeo;
            case "estrangeiro.rnm": return EstrangeiroRnm;
            case "estrangeiro.classificacao": return EstrangeiroClassificacao;
            case "estrangeiro.passaporte": return EstrangeiroPassaporte;
            case "emissao.dataEmissao": return EmissaoDataEmissao;
            case "emissao.validade": return EmissaoValidade;
            case "emissao.via": return EmissaoVia;
            case "emissao.local": return EmissaoLocal;
            default: return null;
        }
    }
}
