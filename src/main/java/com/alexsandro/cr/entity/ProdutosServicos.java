package com.alexsandro.cr.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import java.util.Set;

@Entity
@Table(name = "ProdutosServicos")
public class ProdutosServicos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id_produtos_servicos;

    private String produto_servico;

    @ManyToMany(mappedBy = "produtosServicos")
    private Set<Empresa> empresa;

    public ProdutosServicos() {
    }

    public ProdutosServicos(String produto_servico) {
        this.produto_servico = produto_servico;
    }

    public long getId_produtos_servicos() {
        return id_produtos_servicos;
    }

    public String getProduto_servico() {
        return produto_servico;
    }

    public void setProduto_servico(String produto_servico) {
        this.produto_servico = produto_servico;
    }
}
