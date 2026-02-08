package com.alexsandro.cr.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.alexsandro.cr.entity.Investimento;
import com.alexsandro.cr.repository.InvestimentoRepository;

@Service
public class InvestimentoService {

    private final InvestimentoRepository investimentoRepository;

    public InvestimentoService(InvestimentoRepository investimentoRepository) {
        this.investimentoRepository = investimentoRepository;
    }

    public List<Investimento> listarTodos() {
        List<Investimento> investimentos = investimentoRepository.findAll();

        if (investimentos.isEmpty()) {
            throw new RuntimeException("Não foi possível listar: Investimentos não encontrados.");
        }

        return investimentos;
    }
}
