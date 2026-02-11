package com.alexsandro.cr.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "Empresa")
public class Empresa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "id_empresa")
    private Long idEmpresa;

    @Column(name = "nome_empresa")
    private String nomeEmpresa;

    @Column(name = "cnpj_empresa")
    private String cnpjEmpresa;
    private String conta;
    private String telefone;
    private String email;
    private String crot;

    @ManyToMany
    @JoinTable(name = "ProdutosServicosEmpresa", joinColumns = @JoinColumn(name = "id_empresa"), inverseJoinColumns = @JoinColumn(name = "id_produtos_servicos"))
    private Set<ProdutosServicos> produtosServicos = new HashSet<>();

    @ManyToMany
    @JoinTable(name = "EmpresaInvestimento", joinColumns = @JoinColumn(name = "id_empresa"), inverseJoinColumns = @JoinColumn(name = "id_investimento"))
    private Set<Investimento> investimento = new HashSet<>();

    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(name = "EmpresaSocio", joinColumns = @JoinColumn(name = "id_empresa"), inverseJoinColumns = @JoinColumn(name = "id_socio"))
    private Set<Socio> socio = new HashSet<>();

    @ManyToOne
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "id_rating_credito")
    private RatingCredito ratingCredito;

    public Empresa() {
    }

    public Empresa(String nomeEmpresa, String cnpjEmpresa, String conta, String telefone, String email) {
        this.nomeEmpresa = nomeEmpresa;
        this.cnpjEmpresa = cnpjEmpresa;
        this.conta = conta;
        this.telefone = telefone;
        this.email = email;
    }

    public Long getIdEmpresa() {
        return idEmpresa;
    }

    public void setIdEmpresa(Long idEmpresa) {
        this.idEmpresa = idEmpresa;
    }

    public String getNomeEmpresa() {
        return nomeEmpresa;
    }

    public void setNomeEmpresa(String nomeEmpresa) {
        this.nomeEmpresa = nomeEmpresa;
    }

    public String getCnpjEmpresa() {
        return cnpjEmpresa;
    }

    public void setCnpjEmpresa(String cnpjEmpresa) {
        this.cnpjEmpresa = cnpjEmpresa;
    }

    public String getConta() {
        return conta;
    }

    public void setConta(String conta) {
        this.conta = conta;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCrot() {
        return crot;
    }

    public void setCrot(String crot) {
        this.crot = crot;
    }

    public RatingCredito getRatingCredito() {
        return ratingCredito;
    }

    public void setRatingCredito(RatingCredito ratingCredito) {
        this.ratingCredito = ratingCredito;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Set<ProdutosServicos> getProdutosServicos() {
        return produtosServicos;
    }

    public void setProdutosServicos(Set<ProdutosServicos> produtosServicos) {
        this.produtosServicos = produtosServicos;
    }

    public Set<Investimento> getInvestimento() {
        return investimento;
    }

    public void setInvestimento(Set<Investimento> investimento) {
        this.investimento = investimento;
    }

    public Set<Socio> getSocio() {
        return socio;
    }

    public void setSocio(Set<Socio> socio) {
        this.socio = socio;
    }
}
