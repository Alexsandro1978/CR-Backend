package com.alexsandro.cr.DTO.resposta;

public class RatingCreditoRespostaDTO {
    private Long id;
    private String ratingCredito;

    public RatingCreditoRespostaDTO() {
    }

    public RatingCreditoRespostaDTO(Long id, String ratingCredito) {
        this.id = id;
        this.ratingCredito = ratingCredito;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRatingCredito() {
        return ratingCredito;
    }

    public void setRatingCredito(String ratingCredito) {
        this.ratingCredito = ratingCredito;
    }

}
