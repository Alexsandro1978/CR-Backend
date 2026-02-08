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
import com.alexsandro.cr.repository.UsuarioRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

@Service
public class RelacionamentoService {

    private EmpresaRepository empresaRepository;
    private UsuarioRepository usuarioRepository;
    private RatingCreditoRepository ratingCreditoRepository;
    private ProdutosServicosRepository produtoServicosRepository;
    private InvestimentoRepository investimentoRepository;

    public RelacionamentoService(EmpresaRepository empresaRepository, UsuarioRepository usuarioRepository,
            RatingCreditoRepository ratingCreditoRepository, ProdutosServicosRepository produtoServicosRepository,
            InvestimentoRepository investimentoRepository) {
        this.empresaRepository = empresaRepository;
        this.usuarioRepository = usuarioRepository;
        this.ratingCreditoRepository = ratingCreditoRepository;
        this.produtoServicosRepository = produtoServicosRepository;
        this.investimentoRepository = investimentoRepository;
    }

    public void cadastrarRelacionamento(cadastroDTO cadastroDTO) {
        List<Investimento> listaInvestimento = investimentoRepository.findAll();
        Usuario usuario = usuarioRepository.findById(cadastroDTO.getUsuario()).get();

        List<RatingCredito> listaRatingCredito = ratingCreditoRepository.findAll();

        Empresa novoCadastro = new Empresa(
                cadastroDTO.getNomeEmpresa(), cadastroDTO.getCnpj(), cadastroDTO.getConta(), cadastroDTO.getTelefone(),
                cadastroDTO.getEmail());

        novoCadastro.setUsuario(usuario);

        novoCadastro.setCrot(cadastroDTO.isTemChequeEspecial() ? "SIM" : "NÃO");

        novoCadastro.getSocio().add(new Socio(cadastroDTO.getSocio1(), cadastroDTO.getCnpj1()));
        novoCadastro.getSocio().add(new Socio(cadastroDTO.getSocio2(), cadastroDTO.getCnpj2()));

        cadastroDTO.getInvestimentosSelecionados().forEach(nomeInvestimento -> {
            listaInvestimento.stream()
                    .filter(i -> i.getInvestimento().equals(nomeInvestimento))
                    .findFirst()
                    .ifPresent(novoCadastro.getInvestimento()::add);
        });

        listaRatingCredito.stream()
                .filter(rc -> rc.getRatingCredito().equals(cadastroDTO.getRatingCredito()))
                .findFirst()
                .ifPresent(novoCadastro::setRatingCredito);

        List<ProdutosServicos> listaProdutoServicos = produtoServicosRepository.findAll();
        cadastroDTO.getProdutosServicosSelecionados().forEach(nomeProdutoServico -> {
            listaProdutoServicos.stream()
                    .filter(ps -> ps.getProduto_servico().equals(nomeProdutoServico))
                    .findFirst()
                    .ifPresent(novoCadastro.getProdutosServicos()::add);
        });

        empresaRepository.save(novoCadastro);
    }

    public void editarRelacionamento(Long idCadastro, cadastroDTO cadastroDTO) {

        Empresa empresaExistente = empresaRepository.findById(idCadastro).get();

        if (empresaExistente != null) {

            empresaExistente.setNome_empresa(cadastroDTO.getNomeEmpresa());
            empresaExistente.setCnpj_empresa(cadastroDTO.getCnpj());
            empresaExistente.setConta(cadastroDTO.getConta());
            empresaExistente.setTelefone(cadastroDTO.getTelefone());
            empresaExistente.setEmail(cadastroDTO.getEmail());
            empresaExistente.setCrot(cadastroDTO.isTemChequeEspecial() ? "SIM" : "NÃO");

            Usuario usuario = usuarioRepository.findById(cadastroDTO.getUsuario()).get();
            empresaExistente.setUsuario(usuario);

            empresaExistente.getSocio().clear();
            empresaExistente.getSocio().add(new Socio(cadastroDTO.getSocio1(), cadastroDTO.getCnpj1()));
            empresaExistente.getSocio().add(new Socio(cadastroDTO.getSocio2(), cadastroDTO.getCnpj2()));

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

            empresaRepository.save(empresaExistente);
        }
    }

    public EmpresaRespostaDTO buscarPorIdFormatado(long id) {
        Empresa empresa = empresaRepository.findById(id).get();

        if (empresa == null || empresa.getId_empresa() == 0) {
            return null;
        }

        EmpresaRespostaDTO dto = new EmpresaRespostaDTO();

        dto.setId(empresa.getId_empresa());
        dto.setNomeEmpresa(empresa.getNome_empresa());
        dto.setCnpj(empresa.getCnpj_empresa());
        dto.setConta(empresa.getConta());
        dto.setEmail(empresa.getEmail());

        if (empresa.getUsuario() != null) {
            dto.setNomeUsuarioResponsavel(empresa.getUsuario().getNome_usuario());
        }

        if (empresa.getRatingCredito() != null) {
            dto.setRatingDescricao(empresa.getRatingCredito().getRatingCredito());
        }

        List<String> nomesInvestimentos = empresa.getInvestimento().stream()
                .map(Investimento::getInvestimento)
                .collect(Collectors.toList());
        dto.setNomesInvestimentos(nomesInvestimentos);

        if (empresa.getSocio() != null) {
            List<SocioDTO> listaSociosDTO = empresa.getSocio().stream()
                    .map(s -> {
                        SocioDTO socioDto = new SocioDTO();
                        socioDto.setNome_socio(s.getNome_socio());
                        socioDto.setCpfcnpj_socio(s.getCpfcnpj_socio());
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

            default:
                throw new IllegalArgumentException("Selecione um filtro válido");
        }
        List<EmpresaRespostaDTO> listaCadastros = new ArrayList<>();

        EmpresaRespostaDTO dto = new EmpresaRespostaDTO();

        for (Empresa empresa : empresas) {
            dto.setId(empresa.getId_empresa());
            dto.setNomeEmpresa(empresa.getNome_empresa());
            dto.setCnpj(empresa.getCnpj_empresa());
            dto.setConta(empresa.getConta());
            dto.setEmail(empresa.getEmail());

            if (empresa.getUsuario() != null) {
                dto.setNomeUsuarioResponsavel(empresa.getUsuario().getNome_usuario());
            }

            if (empresa.getRatingCredito() != null) {
                dto.setRatingDescricao(empresa.getRatingCredito().getRatingCredito());
            }

            List<String> nomesInvestimentos = empresa.getInvestimento().stream()
                    .map(Investimento::getInvestimento)
                    .collect(Collectors.toList());
            dto.setNomesInvestimentos(nomesInvestimentos);

            if (empresa.getSocio() != null) {
                List<SocioDTO> listaSociosDTO = empresa.getSocio().stream()
                        .map(s -> {
                            SocioDTO socioDto = new SocioDTO();
                            socioDto.setNome_socio(s.getNome_socio());
                            socioDto.setCpfcnpj_socio(s.getCpfcnpj_socio());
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
