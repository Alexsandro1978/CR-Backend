package com.alexsandro.cr.service;

import com.alexsandro.cr.DTO.requisicao.ProdutoDTO;
import com.alexsandro.cr.entity.ProdutosServicos;
import com.alexsandro.cr.repository.ProdutosServicosRepository;

import java.util.List;

public class ProdutoService {

    private final ProdutosServicosRepository produtosRepository;

    public ProdutoService(ProdutosServicosRepository produtosRepository) {
        this.produtosRepository = produtosRepository;
    }

    public void salvar(ProdutoDTO dto) {

        ProdutosServicos produto = new ProdutosServicos(
                dto.getProduto());
        produtosRepository.save(produto);
    }

    public void editar(Long id, ProdutoDTO dto) {
        ProdutosServicos produtoEditar = buscarPorId(id);
        produtoEditar.setProduto_servico(dto.getProduto());

        produtosRepository.save(produtoEditar);
    }

    public void excluir(long id) {
        ProdutosServicos produto = produtosRepository.findById(id).get();

        if (produto != null) {
            produtosRepository.delete(produto);
        } else {
            System.out.println("Não foi possível excluir: Produto não encontrado.");
        }
    }

    public ProdutosServicos buscarPorId(long id) {
        return produtosRepository.findById(id).get();
    }

    public List<ProdutosServicos> listarTudo() {
        return produtosRepository.findAll();
    }
}
