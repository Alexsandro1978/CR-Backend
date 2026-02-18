package com.alexsandro.cr.service;

import com.alexsandro.cr.DTO.requisicao.cadastroDTO;
import com.alexsandro.cr.DTO.resposta.EmpresaRespostaDTO;
import com.alexsandro.cr.DTO.resposta.SocioDTO;
import com.alexsandro.cr.entity.Empresa;
import com.alexsandro.cr.entity.Investimento;
import com.alexsandro.cr.entity.ProdutosServicos;
import com.alexsandro.cr.entity.RatingCredito;
import com.alexsandro.cr.entity.Socio;
import com.alexsandro.cr.entity.Usuario;
import com.alexsandro.cr.repository.EmpresaRepository;
import com.alexsandro.cr.repository.InvestimentoRepository;
import com.alexsandro.cr.repository.ProdutosServicosRepository;
import com.alexsandro.cr.repository.RatingCreditoRepository;
import com.alexsandro.cr.repository.SocioRepository;
import com.alexsandro.cr.repository.UsuarioRepository;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

@Service
public class RelacionamentoService {

    private EmpresaRepository empresaRepository;
    private UsuarioRepository usuarioRepository;
    private RatingCreditoRepository ratingCreditoRepository;
    private ProdutosServicosRepository produtoServicosRepository;
    private InvestimentoRepository investimentoRepository;
    private SocioRepository socioRepository;

    public RelacionamentoService(EmpresaRepository empresaRepository, UsuarioRepository usuarioRepository,
            RatingCreditoRepository ratingCreditoRepository, ProdutosServicosRepository produtoServicosRepository,
            InvestimentoRepository investimentoRepository, SocioRepository socioRepository) {
        this.empresaRepository = empresaRepository;
        this.usuarioRepository = usuarioRepository;
        this.ratingCreditoRepository = ratingCreditoRepository;
        this.produtoServicosRepository = produtoServicosRepository;
        this.investimentoRepository = investimentoRepository;
        this.socioRepository = socioRepository;
    }

    public EmpresaRespostaDTO cadastrarRelacionamento(cadastroDTO cadastroDTO) {
        List<Investimento> listaInvestimento = investimentoRepository.findAll();
        Usuario usuario = usuarioRepository.findById(cadastroDTO.getUsuario()).get();

        List<RatingCredito> listaRatingCredito = ratingCreditoRepository.findAll();

        Empresa novoCadastro = new Empresa(
                cadastroDTO.getNomeEmpresa(), cadastroDTO.getCnpj(), cadastroDTO.getConta(), cadastroDTO.getTelefone(),
                cadastroDTO.getEmail());

        novoCadastro.setUsuario(usuario);

        // Setando o CROT
        novoCadastro.setCrot(cadastroDTO.isTemChequeEspecial() ? "SIM" : "NÃO");

        // Adicionando os sócios
        novoCadastro.getSocio().add(new Socio(cadastroDTO.getSocio1(), cadastroDTO.getCnpj1()));
        novoCadastro.getSocio().add(new Socio(cadastroDTO.getSocio2(), cadastroDTO.getCnpj2()));

        // Adicionando os investimentos vindo da lista do DTO, filtrando pelo nome
        cadastroDTO.getInvestimentosSelecionados().forEach(nomeInvestimento -> {
            listaInvestimento.stream()
                    .filter(i -> i.getInvestimento().equals(nomeInvestimento))
                    .findFirst()
                    .ifPresent(novoCadastro.getInvestimento()::add);
        });

        // Adicionando o rating de crédito vindo do DTO, filtrando pelo nome
        listaRatingCredito.stream()
                .filter(rc -> rc.getRatingCredito().equals(cadastroDTO.getRatingCredito()))
                .findFirst()
                .ifPresent(novoCadastro::setRatingCredito);

        // Adicionando os produtos e serviços vindo da lista do DTO, filtrando pelo nome
        List<ProdutosServicos> listaProdutoServicos = produtoServicosRepository.findAll();
        cadastroDTO.getProdutosServicosSelecionados().forEach(nomeProdutoServico -> {
            listaProdutoServicos.stream()
                    .filter(ps -> ps.getProdutoServico().equals(nomeProdutoServico))
                    .findFirst()
                    .ifPresent(novoCadastro.getProdutosServicos()::add);
        });

        Empresa relacionamentoCadastrado = empresaRepository.save(novoCadastro);

        EmpresaRespostaDTO dtoResposta = new EmpresaRespostaDTO();

        List<SocioDTO> socios = new ArrayList<>();
        List<String> nomesProdutosServicos = new ArrayList<>();
        List<String> nomesInvestimentos = new ArrayList<>();

        for (Socio socio : relacionamentoCadastrado.getSocio()) {
            socios.add(new SocioDTO(socio.getNomeSocio(), socio.getCpfcnpjSocio()));
        }

        for (ProdutosServicos produtoServico : relacionamentoCadastrado.getProdutosServicos()) {
            nomesProdutosServicos.add(produtoServico.getProdutoServico());
        }

        for (Investimento investimento : relacionamentoCadastrado.getInvestimento()) {
            nomesInvestimentos.add(investimento.getInvestimento());
        }

        dtoResposta.setId(relacionamentoCadastrado.getIdEmpresa());
        dtoResposta.setNomeEmpresa(relacionamentoCadastrado.getNomeEmpresa());
        dtoResposta.setCnpj(relacionamentoCadastrado.getCnpjEmpresa());
        dtoResposta.setConta(relacionamentoCadastrado.getConta());
        dtoResposta.setTelefone(relacionamentoCadastrado.getTelefone());
        dtoResposta.setEmail(relacionamentoCadastrado.getEmail());
        dtoResposta.setTemChequeEspecial(relacionamentoCadastrado.getCrot());
        dtoResposta.setNomeUsuarioResponsavel(relacionamentoCadastrado.getUsuario().getNomeUsuario());
        dtoResposta.setSocios(socios);
        dtoResposta.setNomesInvestimentos(nomesInvestimentos);
        dtoResposta.setRatingDescricao(relacionamentoCadastrado.getRatingCredito().getRatingCredito());
        dtoResposta.setNomesProdutosServicos(nomesProdutosServicos);

        return dtoResposta;
    }

    public EmpresaRespostaDTO editarRelacionamento(Long idCadastro, cadastroDTO cadastroDTO) {

        Empresa empresaExistente = empresaRepository.findById(idCadastro).get();

        if (empresaExistente == null) {
            return null;
        }

        empresaExistente.setNomeEmpresa(cadastroDTO.getNomeEmpresa());
        empresaExistente.setCnpjEmpresa(cadastroDTO.getCnpj());
        empresaExistente.setConta(cadastroDTO.getConta());
        empresaExistente.setTelefone(cadastroDTO.getTelefone());
        empresaExistente.setEmail(cadastroDTO.getEmail());
        empresaExistente.setCrot(cadastroDTO.isTemChequeEspecial() ? "SIM" : "NÃO");

        empresaExistente.getSocio().clear();

        Socio s1 = socioRepository.findByCpfcnpjSocio(cadastroDTO.getCnpj1())
                .orElse(new Socio(cadastroDTO.getSocio1(), cadastroDTO.getCnpj1()));
        s1.setNomeSocio(cadastroDTO.getSocio1());

        Socio s2 = socioRepository.findByCpfcnpjSocio(cadastroDTO.getCnpj2())
                .orElse(new Socio(cadastroDTO.getSocio2(), cadastroDTO.getCnpj2()));
        s2.setNomeSocio(cadastroDTO.getSocio2());

        empresaExistente.getSocio().add(s1);
        empresaExistente.getSocio().add(s2);

        List<Investimento> listaInvestimento = investimentoRepository.findAll();
        empresaExistente.getInvestimento().clear();
        cadastroDTO.getInvestimentosSelecionados().forEach(nomeInvestimento -> {
            listaInvestimento.stream()
                    .filter(i -> i.getInvestimento().equals(nomeInvestimento))
                    .findFirst()
                    .ifPresent(empresaExistente.getInvestimento()::add);
        });

        List<RatingCredito> listaRatingCredito = ratingCreditoRepository.findAll();
        listaRatingCredito.stream()
                .filter(rc -> rc.getRatingCredito().equals(cadastroDTO.getRatingCredito()))
                .findFirst()
                .ifPresent(empresaExistente::setRatingCredito);

        Empresa relacionamentoEditado = empresaRepository.save(empresaExistente);

        EmpresaRespostaDTO dtoResposta = new EmpresaRespostaDTO();

        List<SocioDTO> socios = new ArrayList<>();
        List<String> nomesProdutosServicos = new ArrayList<>();
        List<String> nomesInvestimentos = new ArrayList<>();

        for (Socio socio : relacionamentoEditado.getSocio()) {
            socios.add(new SocioDTO(socio.getNomeSocio(), socio.getCpfcnpjSocio()));
        }

        for (ProdutosServicos produtoServico : relacionamentoEditado.getProdutosServicos()) {
            nomesProdutosServicos.add(produtoServico.getProdutoServico());
        }

        for (Investimento investimento : relacionamentoEditado.getInvestimento()) {
            nomesInvestimentos.add(investimento.getInvestimento());
        }

        dtoResposta.setId(relacionamentoEditado.getIdEmpresa());
        dtoResposta.setNomeEmpresa(relacionamentoEditado.getNomeEmpresa());
        dtoResposta.setCnpj(relacionamentoEditado.getCnpjEmpresa());
        dtoResposta.setConta(relacionamentoEditado.getConta());
        dtoResposta.setTelefone(relacionamentoEditado.getTelefone());
        dtoResposta.setEmail(relacionamentoEditado.getEmail());
        dtoResposta.setTemChequeEspecial(relacionamentoEditado.getCrot());
        dtoResposta.setNomeUsuarioResponsavel(relacionamentoEditado.getUsuario().getNomeUsuario());
        dtoResposta.setSocios(socios);
        dtoResposta.setNomesInvestimentos(nomesInvestimentos);
        dtoResposta.setRatingDescricao(relacionamentoEditado.getRatingCredito().getRatingCredito());
        dtoResposta.setNomesProdutosServicos(nomesProdutosServicos);

        return dtoResposta;
    }

    public EmpresaRespostaDTO buscarPorIdFormatado(long id) {
        Empresa empresa = empresaRepository.findById(id).get();

        if (empresa == null || empresa.getIdEmpresa() == 0) {
            return null;
        }

        EmpresaRespostaDTO dto = new EmpresaRespostaDTO();

        dto.setId(empresa.getIdEmpresa());
        dto.setNomeEmpresa(empresa.getNomeEmpresa());
        dto.setCnpj(empresa.getCnpjEmpresa());
        dto.setConta(empresa.getConta());
        dto.setEmail(empresa.getEmail());

        if (empresa.getUsuario() != null) {
            dto.setNomeUsuarioResponsavel(empresa.getUsuario().getNomeUsuario());
        }

        if (empresa.getRatingCredito() != null) {
            dto.setRatingDescricao(empresa.getRatingCredito().getRatingCredito());
        }

        List<String> nomesInvestimentos = empresa.getInvestimento().stream()
                .map(Investimento::getInvestimento)
                .collect(Collectors.toList());
        dto.setNomesInvestimentos(nomesInvestimentos);

        dto.setTemChequeEspecial(empresa.getCrot());

        List<String> nomesProdutosServicos = empresa.getProdutosServicos().stream()
                .map(ProdutosServicos::getProdutoServico)
                .collect(Collectors.toList());
        dto.setNomesProdutosServicos(nomesProdutosServicos);

        if (empresa.getSocio() != null) {
            List<SocioDTO> listaSociosDTO = empresa.getSocio().stream()
                    .map(s -> {
                        SocioDTO socioDto = new SocioDTO();
                        socioDto.setNome_socio(s.getNomeSocio());
                        socioDto.setCpfcnpj_socio(s.getCpfcnpjSocio());
                        return socioDto;
                    })
                    .collect(Collectors.toList());

            dto.setSocios(listaSociosDTO);
        }

        return dto;
    }

    public List<EmpresaRespostaDTO> listarFiltrando(Long usuarioId, String filtro, String valor) {
        Usuario usuario = usuarioRepository.findById(usuarioId).get();

        List<Empresa> empresas = new ArrayList<>();

        switch (filtro) {
            case "CNPJ do Sócio":
                empresas = empresaRepository.listarPorSocio(valor, usuario);
                break;

            case "CNPJ da Empresa":
                empresas = empresaRepository.listarPorCnpj(valor, usuario);
                break;

            case "Conta":
                empresas = empresaRepository.listarPorConta(valor, usuario);
                break;

            case "Todos":
                empresas = empresaRepository.findAllByUsuario(usuario);
                break;

            default:
                throw new IllegalArgumentException("Selecione um filtro válido");
        }
        List<EmpresaRespostaDTO> listaCadastros = new ArrayList<>();

        EmpresaRespostaDTO dto = new EmpresaRespostaDTO();

        for (Empresa empresa : empresas) {
            dto.setId(empresa.getIdEmpresa());
            dto.setNomeEmpresa(empresa.getNomeEmpresa());
            dto.setCnpj(empresa.getCnpjEmpresa());
            dto.setConta(empresa.getConta());
            dto.setEmail(empresa.getEmail());
            dto.setTelefone(empresa.getTelefone());

            if (empresa.getUsuario() != null) {
                dto.setNomeUsuarioResponsavel(empresa.getUsuario().getNomeUsuario());
            }

            if (empresa.getRatingCredito() != null) {
                dto.setRatingDescricao(empresa.getRatingCredito().getRatingCredito());
            }

            List<String> nomesInvestimentos = empresa.getInvestimento().stream()
                    .map(Investimento::getInvestimento)
                    .collect(Collectors.toList());
            dto.setNomesInvestimentos(nomesInvestimentos);

            dto.setTemChequeEspecial(empresa.getCrot());

            List<String> nomesProdutosServicos = empresa.getProdutosServicos().stream()
                    .map(ProdutosServicos::getProdutoServico)
                    .collect(Collectors.toList());
            dto.setNomesProdutosServicos(nomesProdutosServicos);

            if (empresa.getSocio() != null) {
                List<SocioDTO> listaSociosDTO = empresa.getSocio().stream()
                        .map(s -> {
                            SocioDTO socioDto = new SocioDTO();
                            socioDto.setNome_socio(s.getNomeSocio());
                            socioDto.setCpfcnpj_socio(s.getCpfcnpjSocio());
                            return socioDto;
                        })
                        .collect(Collectors.toList());

                dto.setSocios(listaSociosDTO);
            }

            listaCadastros.add(dto);
        }
        return listaCadastros;
    }

}
