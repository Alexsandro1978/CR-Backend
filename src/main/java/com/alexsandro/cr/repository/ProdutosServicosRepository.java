package com.alexsandro.cr.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.alexsandro.cr.entity.ProdutosServicos;

@Repository
public interface ProdutosServicosRepository extends JpaRepository<ProdutosServicos, Long> {

}
