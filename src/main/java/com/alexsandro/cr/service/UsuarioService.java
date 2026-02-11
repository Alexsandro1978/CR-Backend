package com.alexsandro.cr.service;

import com.alexsandro.cr.repository.UsuarioRepository;
import com.alexsandro.cr.DTO.requisicao.LoginDTO;
import com.alexsandro.cr.DTO.requisicao.UsuarioDTO;
import com.alexsandro.cr.DTO.resposta.UsuarioRespostaDTO;
import com.alexsandro.cr.entity.Usuario;
import java.util.ArrayList;
import java.util.List;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, BCryptPasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UsuarioRespostaDTO autenticar(LoginDTO loginDTO) {
        Usuario usuario = usuarioRepository.findByNomeUsuario(loginDTO.getUsuario());

        String senhaCriptografada = passwordEncoder.encode(loginDTO.getSenha());

        if (usuario == null) {
            throw new RuntimeException("Usuário não encontrado");
        }

        if (!usuario.getSenhaUsuario().equals(senhaCriptografada)) {
            throw new RuntimeException("Senha inválida");
        }

        UsuarioRespostaDTO dto = new UsuarioRespostaDTO();

        dto.setId_usuario(usuario.getIdUsuario());
        dto.setNome_usuario(usuario.getNomeUsuario());
        dto.setTipo_usuario(usuario.getTipoUsuario());

        return dto;
    }

    public UsuarioRespostaDTO salvar(UsuarioDTO dto) {
        Usuario usuario = new Usuario();

        usuario.setNomeUsuario(dto.getNome_usuario());

        String senhaCriptografada = passwordEncoder.encode(dto.getSenha_usuario());
        usuario.setSenhaUsuario(senhaCriptografada);
        usuario.setTipoUsuario(dto.getTipo_usuario());

        usuarioRepository.save(usuario);

        UsuarioRespostaDTO dtoResposta = new UsuarioRespostaDTO();

        dtoResposta.setId_usuario(usuario.getIdUsuario());
        dtoResposta.setNome_usuario(usuario.getNomeUsuario());
        dtoResposta.setTipo_usuario(usuario.getTipoUsuario());

        return dtoResposta;
    }

    public UsuarioRespostaDTO editar(Long idUsuario, UsuarioDTO dto) {
        Usuario usuario = usuarioRepository.findById(idUsuario).get();

        if (usuario == null) {
            throw new RuntimeException("Usuário não encontrado");
        }

        String senhaCriptografada = passwordEncoder.encode(dto.getSenha_usuario());

        usuario.setNomeUsuario(dto.getNome_usuario());
        usuario.setSenhaUsuario(senhaCriptografada);
        usuario.setTipoUsuario(dto.getTipo_usuario());

        usuarioRepository.save(usuario);

        UsuarioRespostaDTO dtoResposta = new UsuarioRespostaDTO();

        dtoResposta.setId_usuario(usuario.getIdUsuario());
        dtoResposta.setNome_usuario(usuario.getNomeUsuario());
        dtoResposta.setTipo_usuario(usuario.getTipoUsuario());

        return dtoResposta;
    }

    public List<UsuarioRespostaDTO> listarTodos() {
        List<Usuario> usuarios = usuarioRepository.findAll();

        System.out.println("Usuarios: " + usuarios.size());

        if (usuarios.isEmpty()) {
            throw new RuntimeException("Não foi possível listar: Usuários não encontrados.");
        }

        List<UsuarioRespostaDTO> usuariosResposta = new ArrayList<>();

        for (Usuario usuario : usuarios) {
            UsuarioRespostaDTO dto = new UsuarioRespostaDTO();

            dto.setId_usuario(usuario.getIdUsuario());
            dto.setNome_usuario(usuario.getNomeUsuario());
            dto.setTipo_usuario(usuario.getTipoUsuario());

            usuariosResposta.add(dto);
        }

        return usuariosResposta;
    }

    public UsuarioRespostaDTO buscarPorId(long id) {
        Usuario usuario = usuarioRepository.findById(id).get();

        if (usuario == null) {
            throw new RuntimeException("Usuário não encontrado");
        }

        UsuarioRespostaDTO dto = new UsuarioRespostaDTO();

        dto.setId_usuario(usuario.getIdUsuario());
        dto.setNome_usuario(usuario.getNomeUsuario());
        dto.setTipo_usuario(usuario.getTipoUsuario());

        return dto;
    }

}
