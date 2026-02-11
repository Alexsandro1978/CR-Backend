package com.alexsandro.cr.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.Set;

@Entity
@Table(name = "RatingCredito")
public class RatingCredito {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_rating_credito")
    private Long idRatingCredito;

    @Column(name = "rating_credito")
    private String ratingCredito;

    @OneToMany(mappedBy = "ratingCredito")
    private Set<Empresa> empresa;

    public RatingCredito() {
    }

    public RatingCredito(String ratingCredito) {
        this.ratingCredito = ratingCredito;
    }

    public Long getIdRatingCredito() {
        return idRatingCredito;
    }

    public String getRatingCredito() {
        return ratingCredito;
    }

    public void setRatingCredito(String ratingCredito) {
        this.ratingCredito = ratingCredito;
    }
}
