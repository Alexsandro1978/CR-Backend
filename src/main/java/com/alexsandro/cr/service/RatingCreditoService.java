package com.alexsandro.cr.service;

import com.alexsandro.cr.DTO.requisicao.RatingCreditoDTO;
import com.alexsandro.cr.DTO.resposta.RatingCreditoRespostaDTO;
import com.alexsandro.cr.entity.RatingCredito;
import com.alexsandro.cr.repository.RatingCreditoRepository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class RatingCreditoService {

    private final RatingCreditoRepository ratingRepository;

    public RatingCreditoService(RatingCreditoRepository ratingRepository) {
        this.ratingRepository = ratingRepository;
    }

    public RatingCreditoRespostaDTO salvar(RatingCreditoDTO dto) {
        RatingCredito ratingCredito = new RatingCredito(dto.getRatingCredito());
        RatingCredito rating = ratingRepository.save(ratingCredito);

        RatingCreditoRespostaDTO dtoResposta = new RatingCreditoRespostaDTO();

        dtoResposta.setId(rating.getId_rating_credito());
        dtoResposta.setRatingCredito(rating.getRatingCredito());

        return dtoResposta;
    }

    public RatingCreditoRespostaDTO editar(Long id, RatingCreditoDTO dto) {
        RatingCredito ratingCredito = ratingRepository.findById(id).get();

        if (ratingCredito == null) {
            throw new RuntimeException("Não foi possível editar: Rating de Crédito não encontrado.");
        }

        ratingCredito.setRatingCredito(dto.getRatingCredito());
        RatingCredito rating = ratingRepository.save(ratingCredito);

        RatingCreditoRespostaDTO dtoResposta = new RatingCreditoRespostaDTO();

        dtoResposta.setId(rating.getId_rating_credito());
        dtoResposta.setRatingCredito(rating.getRatingCredito());

        return dtoResposta;
    }

    public void excluir(long id) {
        RatingCredito rating = ratingRepository.findById(id).get();
        if (rating != null) {
            ratingRepository.delete(rating);
        } else {
            throw new RuntimeException("Não foi possível excluir: Rating de Crédito não encontrado.");
        }
    }

    public List<RatingCreditoRespostaDTO> listarTodos() {
        List<RatingCredito> ratings = ratingRepository.findAll();

        if (ratings.isEmpty()) {
            throw new RuntimeException("Não foi possível listar: Ratings de Crédito não encontrados.");
        }

        List<RatingCreditoRespostaDTO> ratingsResposta = new ArrayList<>();

        for (RatingCredito rating : ratings) {
            RatingCreditoRespostaDTO dto = new RatingCreditoRespostaDTO();

            dto.setId(rating.getId_rating_credito());
            dto.setRatingCredito(rating.getRatingCredito());

            ratingsResposta.add(dto);
        }

        return ratingsResposta;
    }

    public RatingCredito buscarPorId(long id) {
        return ratingRepository.findById(id).get();
    }
}
