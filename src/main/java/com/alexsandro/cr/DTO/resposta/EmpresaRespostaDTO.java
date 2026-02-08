package com.alexsandro.cr.DTO.resposta;

import java.util.List;

public class EmpresaRespostaDTO {

    private long id;
    private String nomeEmpresa;
    private String cnpj;
    private String conta;
    private String telefone;
    private String email;
    private String temChequeEspecial;

    private String nomeUsuarioResponsavel;
    private String ratingDescricao;

    private List<String> nomesProdutosServicos;
    private List<String> nomesInvestimentos;
    private List<SocioDTO> socios;

    public EmpresaRespostaDTO() {
    }

    public EmpresaRespostaDTO(long id, String nomeEmpresa, String cnpj, String conta, String telefone, String email,
            String temChequeEspecial, String nomeUsuarioResponsavel, String ratingDescricao,
            List<String> nomesProdutosServicos, List<String> nomesInvestimentos, List<SocioDTO> socios) {
        this.id = id;
        this.nomeEmpresa = nomeEmpresa;
        this.cnpj = cnpj;
        this.conta = conta;
        this.telefone = telefone;
        this.email = email;
        this.temChequeEspecial = temChequeEspecial;
        this.nomeUsuarioResponsavel = nomeUsuarioResponsavel;
        this.ratingDescricao = ratingDescricao;
        this.nomesProdutosServicos = nomesProdutosServicos;
        this.nomesInvestimentos = nomesInvestimentos;
        this.socios = socios;
    }

    public String getCnpj() {
        return cnpj;
    }

    public String getConta() {
        return conta;
    }

    public String getEmail() {
        return email;
    }

    public long getId() {
        return id;
    }

    public String getNomeEmpresa() {
        return nomeEmpresa;
    }

    public String getNomeUsuarioResponsavel() {
        return nomeUsuarioResponsavel;
    }

    public List<String> getNomesInvestimentos() {
        return nomesInvestimentos;
    }

    public List<String> getNomesProdutosServicos() {
        return nomesProdutosServicos;
    }

    public String getRatingDescricao() {
        return ratingDescricao;
    }

    public List<SocioDTO> getSocios() {
        return socios;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getTemChequeEspecial() {
        return temChequeEspecial;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public void setConta(String conta) {
        this.conta = conta;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setNomeEmpresa(String nomeEmpresa) {
        this.nomeEmpresa = nomeEmpresa;
    }

    public void setNomeUsuarioResponsavel(String nomeUsuarioResponsavel) {
        this.nomeUsuarioResponsavel = nomeUsuarioResponsavel;
    }

    public void setNomesInvestimentos(List<String> nomesInvestimentos) {
        this.nomesInvestimentos = nomesInvestimentos;
    }

    public void setNomesProdutosServicos(List<String> nomesProdutosServicos) {
        this.nomesProdutosServicos = nomesProdutosServicos;
    }

    public void setRatingDescricao(String ratingDescricao) {
        this.ratingDescricao = ratingDescricao;
    }

    public void setSocios(List<SocioDTO> socios) {
        this.socios = socios;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public void setTemChequeEspecial(String temChequeEspecial) {
        this.temChequeEspecial = temChequeEspecial;
    }
}
