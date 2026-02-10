package com.alexsandro.cr.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alexsandro.cr.DTO.requisicao.RatingCreditoDTO;
import com.alexsandro.cr.DTO.resposta.RatingCreditoRespostaDTO;
import com.alexsandro.cr.service.RatingCreditoService;

@RestController
@RequestMapping("/ratingcredito")
public class RatingCreditoController {

    private final RatingCreditoService ratingCreditoService;

    public RatingCreditoController(RatingCreditoService ratingCreditoService) {
        this.ratingCreditoService = ratingCreditoService;
    }

    @PostMapping
    public ResponseEntity<RatingCreditoRespostaDTO> criarRatingCredito(@RequestBody RatingCreditoDTO ratingCredito) {
        return ResponseEntity.ok(ratingCreditoService.salvar(ratingCredito));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RatingCreditoRespostaDTO> editarRatingCredito(@PathVariable Long id,
            @RequestBody RatingCreditoDTO ratingCredito) {
        return ResponseEntity.ok(ratingCreditoService.editar(id, ratingCredito));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> excluirRatingCredito(@PathVariable Long id) {
        ratingCreditoService.excluir(id);
        return ResponseEntity.ok("Rating de Crédito excluído com sucesso");
    }

    @GetMapping
    public ResponseEntity<List<RatingCreditoRespostaDTO>> buscarRatingCredito() {
        return ResponseEntity.ok(ratingCreditoService.listarTodos());
    }

}
