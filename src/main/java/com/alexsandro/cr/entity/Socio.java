package com.alexsandro.cr.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import java.util.Set;

@Entity
@Table(name = "Socio")
public class Socio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_socio")
    private Long idSocio;

    @Column(name = "nome_socio")
    private String nomeSocio;

    @Column(name = "cpfcnpj_socio")
    private String cpfcnpjSocio;

    @ManyToMany(mappedBy = "socio")
    private Set<Empresa> empresa;

    public Socio() {
    }

    public Socio(String nomeSocio, String cpfcnpjSocio) {
        this.nomeSocio = nomeSocio;
        this.cpfcnpjSocio = cpfcnpjSocio;
    }

    public Long getIdSocio() {
        return idSocio;
    }

    public void setIdSocio(Long idSocio) {
        this.idSocio = idSocio;
    }

    public String getNomeSocio() {
        return nomeSocio;
    }

    public void setNomeSocio(String nomeSocio) {
        this.nomeSocio = nomeSocio;
    }

    public String getCpfcnpjSocio() {
        return cpfcnpjSocio;
    }

    public void setCpfcnpjSocio(String cpfcnpjSocio) {
        this.cpfcnpjSocio = cpfcnpjSocio;
    }

    public Set<Empresa> getEmpresa() {
        return empresa;
    }

    public void setEmpresa(Set<Empresa> empresa) {
        this.empresa = empresa;
    }
}
