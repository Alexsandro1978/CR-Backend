package com.alexsandro.cr.service;

import com.alexsandro.cr.DTO.requisicao.RatingCreditoDTO;
import com.alexsandro.cr.entity.RatingCredito;
import com.alexsandro.cr.repository.RatingCreditoRepository;
import java.util.List;

public class RatingCreditoService {

    private final RatingCreditoRepository ratingRepository;

    public RatingCreditoService(RatingCreditoRepository ratingRepository) {
        this.ratingRepository = ratingRepository;
    }

    public void salvar(RatingCreditoDTO dto) {
        RatingCredito ratingCredito = new RatingCredito(dto.getRatingCredito());
        ratingRepository.save(ratingCredito);
    }

    public void editar(Long id, RatingCreditoDTO dto) {
        RatingCredito ratingCredito = ratingRepository.findById(id).get();

        if (ratingCredito != null) {
            ratingCredito.setRatingCredito(dto.getRatingCredito());
            ratingRepository.save(ratingCredito);
        }
    }

    public void excluir(long id) {
        RatingCredito rating = ratingRepository.findById(id).get();
        if (rating != null) {
            ratingRepository.delete(rating);
        }
    }

    public List<RatingCredito> listarTodos() {
        return ratingRepository.findAll();
    }

    public RatingCredito buscarPorId(long id) {
        return ratingRepository.findById(id).get();
    }
}
