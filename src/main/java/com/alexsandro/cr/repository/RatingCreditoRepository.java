package com.alexsandro.cr.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.alexsandro.cr.entity.RatingCredito;

@Repository
public interface RatingCreditoRepository extends JpaRepository<RatingCredito, Long> {

}
