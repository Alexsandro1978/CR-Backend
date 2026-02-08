package com.alexsandro.cr.DTO.requisicao;

public class RatingCreditoDTO {
    private String ratingCredito;

    public RatingCreditoDTO() {
    }

    public RatingCreditoDTO(String ratingCredito) {
        this.ratingCredito = ratingCredito;
    }

    public String getRatingCredito() {
        return ratingCredito;
    }

    public void setRatingCredito(String ratingCredito) {
        this.ratingCredito = ratingCredito;
    }
}
