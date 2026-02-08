package com.alexsandro.cr.service;

import java.util.List;

import com.alexsandro.cr.entity.Investimento;
import com.alexsandro.cr.repository.InvestimentoRepository;

public class InvestimentoService {

    private final InvestimentoRepository investimentoRepository;

    public InvestimentoService(InvestimentoRepository investimentoRepository) {
        this.investimentoRepository = investimentoRepository;
    }

    public List<Investimento> listarTodos() {
        return investimentoRepository.findAll();
    }
}
