package com.alexsandro.cr.service;

import com.alexsandro.cr.DTO.requisicao.ProdutoDTO;
import com.alexsandro.cr.DTO.resposta.ProdutoRespostaDTO;
import com.alexsandro.cr.entity.ProdutosServicos;
import com.alexsandro.cr.repository.ProdutosServicosRepository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class ProdutoService {

    private final ProdutosServicosRepository produtosRepository;

    public ProdutoService(ProdutosServicosRepository produtosRepository) {
        this.produtosRepository = produtosRepository;
    }

    public ProdutoRespostaDTO salvar(ProdutoDTO dto) {

        ProdutosServicos produto = new ProdutosServicos(
                dto.getProduto());
        produtosRepository.save(produto);

        ProdutoRespostaDTO dtoResposta = new ProdutoRespostaDTO();

        dtoResposta.setId(produto.getId_produtos_servicos());
        dtoResposta.setProduto(produto.getProduto_servico());

        return dtoResposta;
    }

    public ProdutoRespostaDTO editar(Long id, ProdutoDTO dto) {
        ProdutosServicos produtoEditar = buscarPorId(id);

        if (produtoEditar == null) {
            throw new RuntimeException("Não foi possível editar: Produto não encontrado.");
        }

        produtoEditar.setProduto_servico(dto.getProduto());
        produtosRepository.save(produtoEditar);

        ProdutoRespostaDTO dtoResposta = new ProdutoRespostaDTO();

        dtoResposta.setId(produtoEditar.getId_produtos_servicos());
        dtoResposta.setProduto(produtoEditar.getProduto_servico());

        return dtoResposta;
    }

    public void excluir(long id) {
        ProdutosServicos produto = produtosRepository.findById(id).get();

        if (produto != null) {
            produtosRepository.delete(produto);
        } else {
            throw new RuntimeException("Não foi possível excluir: Produto não encontrado.");
        }
    }

    public ProdutosServicos buscarPorId(long id) {
        return produtosRepository.findById(id).get();
    }

    public List<ProdutoRespostaDTO> listarTodos() {
        List<ProdutosServicos> produtos = produtosRepository.findAll();

        List<ProdutoRespostaDTO> produtosResposta = new ArrayList<>();

        for (ProdutosServicos produto : produtos) {
            ProdutoRespostaDTO dto = new ProdutoRespostaDTO();

            dto.setId(produto.getId_produtos_servicos());
            dto.setProduto(produto.getProduto_servico());

            produtosResposta.add(dto);
        }

        return produtosResposta;
    }
}
