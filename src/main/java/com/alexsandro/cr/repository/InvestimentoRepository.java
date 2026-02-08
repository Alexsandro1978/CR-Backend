package com.alexsandro.cr.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.alexsandro.cr.entity.Investimento;

public interface InvestimentoRepository extends JpaRepository<Investimento, Long> {

}
