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
@Table(name = "ProdutosServicos")
public class ProdutosServicos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_produtos_servicos")
    private Long idProdutosServicos;

    @Column(name = "produto_servico")
    private String produtoServico;

    @ManyToMany(mappedBy = "produtosServicos")
    private Set<Empresa> empresa;

    public ProdutosServicos() {
    }

    public ProdutosServicos(String produtoServico) {
        this.produtoServico = produtoServico;
    }

    public Long getIdProdutosServicos() {
        return idProdutosServicos;
    }

    public String getProdutoServico() {
        return produtoServico;
    }

    public void setProdutoServico(String produtoServico) {
        this.produtoServico = produtoServico;
    }
}
