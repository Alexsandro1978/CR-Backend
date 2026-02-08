package com.alexsandro.cr.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.Set;

@Entity
@Table(name = "Investimento")
public class Investimento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id_investimento;

    private String investimento;

    @OneToMany(mappedBy = "investimento")
    private Set<Empresa> empresa;

    public Investimento() {
    }

    public Investimento(String investimento) {
        this.investimento = investimento;
    }

    public long getId_investimento() {
        return id_investimento;
    }

    public String getInvestimento() {
        return investimento;
    }
}
