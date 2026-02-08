package com.alexsandro.cr.entity;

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
    private long id_rating_credito;

    private String rating_credito;

    @OneToMany(mappedBy = "ratingCredito")
    private Set<Empresa> empresa;

    public RatingCredito() {
    }

    public RatingCredito(String rating_credito) {
        this.rating_credito = rating_credito;
    }

    public long getId_rating_credito() {
        return id_rating_credito;
    }

    public String getRatingCredito() {
        return rating_credito;
    }

    public void setRatingCredito(String ratingCredito) {
        this.rating_credito = ratingCredito;
    }
}
