package com.alexsandro.cr.entity;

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
    private long id_socio;

    private String nome_socio;
    private String cpfcnpj_socio;

    @ManyToMany(mappedBy = "socio")
    private Set<Empresa> empresa;

    public Socio() {
    }

    public Socio(String nome_socio, String cpfcnpj_socio) {
        this.nome_socio = nome_socio;
        this.cpfcnpj_socio = cpfcnpj_socio;
    }

    public long getId_socio() {
        return id_socio;
    }

    public void setId_socio(long id_socio) {
        this.id_socio = id_socio;
    }

    public String getNome_socio() {
        return nome_socio;
    }

    public void setNome_socio(String nome_socio) {
        this.nome_socio = nome_socio;
    }

    public String getCpfcnpj_socio() {
        return cpfcnpj_socio;
    }

    public void setCpfcnpj_socio(String cpfcnpj_socio) {
        this.cpfcnpj_socio = cpfcnpj_socio;
    }
}
