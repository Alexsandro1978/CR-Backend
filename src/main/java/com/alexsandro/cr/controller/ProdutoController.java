package com.alexsandro.cr.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alexsandro.cr.DTO.requisicao.ProdutoDTO;
import com.alexsandro.cr.DTO.resposta.ProdutoRespostaDTO;
import com.alexsandro.cr.service.ProdutoService;

@RestController
@RequestMapping("/produto")
public class ProdutoController {

    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @PostMapping
    public ResponseEntity<ProdutoRespostaDTO> criarProduto(@RequestBody ProdutoDTO produto) {
        return ResponseEntity.ok(produtoService.salvar(produto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProdutoRespostaDTO> editarProduto(@PathVariable Long id, @RequestBody ProdutoDTO produto) {
        return ResponseEntity.ok(produtoService.editar(id, produto));
    }

    @GetMapping
    public ResponseEntity<List<ProdutoRespostaDTO>> buscarProdutos() {
        return ResponseEntity.ok(produtoService.listarTodos());
    }

}
