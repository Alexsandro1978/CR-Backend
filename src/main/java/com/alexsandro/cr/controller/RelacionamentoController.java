package com.alexsandro.cr.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alexsandro.cr.DTO.requisicao.cadastroDTO;
import com.alexsandro.cr.DTO.requisicao.pesquisaDTO;
import com.alexsandro.cr.DTO.resposta.EmpresaRespostaDTO;
import com.alexsandro.cr.service.RelacionamentoService;

@RestController
@RequestMapping("/relacionamento")
public class RelacionamentoController {

    private final RelacionamentoService relacionamentoService;

    public RelacionamentoController(RelacionamentoService relacionamentoService) {
        this.relacionamentoService = relacionamentoService;
    }

    @PostMapping
    public void cadastrarRelacionamento(@RequestBody cadastroDTO cadastroDTO) {
        relacionamentoService.cadastrarRelacionamento(cadastroDTO);
    }

    @PutMapping("/{id}")
    public void editarRelacionamento(@PathVariable Long id, @RequestBody cadastroDTO cadastroDTO) {
        relacionamentoService.editarRelacionamento(id, cadastroDTO);
    }

    @GetMapping("/{id}")
    public EmpresaRespostaDTO buscarPorIdFormatado(@PathVariable Long id) {
        return relacionamentoService.buscarPorIdFormatado(id);
    }

    @GetMapping
    public List<EmpresaRespostaDTO> listarTodosFormatado(@RequestBody pesquisaDTO pesquisaDTO) {
        return relacionamentoService.listarFiltrando(pesquisaDTO.getUsuarioId(), pesquisaDTO.getFiltro(),
                pesquisaDTO.getValor());
    }

}
