package com.alexsandro.cr.controller;

import java.util.List;

import org.springframework.data.repository.query.Param;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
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
    public ResponseEntity<EmpresaRespostaDTO> cadastrarRelacionamento(@RequestBody cadastroDTO cadastroDTO) {
        return ResponseEntity.ok(relacionamentoService.cadastrarRelacionamento(cadastroDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmpresaRespostaDTO> editarRelacionamento(@PathVariable Long id,
            @RequestBody cadastroDTO cadastroDTO) {
        return ResponseEntity.ok(relacionamentoService.editarRelacionamento(id, cadastroDTO));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmpresaRespostaDTO> buscarPorIdFormatado(@PathVariable Long id) {
        return ResponseEntity.ok(relacionamentoService.buscarPorIdFormatado(id));
    }

    @GetMapping
    public ResponseEntity<List<EmpresaRespostaDTO>> listarTodosFormatado(@RequestParam Long usuarioId,
            @RequestParam String filtro, @RequestParam String valor) {

        return ResponseEntity.ok(relacionamentoService.listarFiltrando(usuarioId, filtro, valor));
    }

}
