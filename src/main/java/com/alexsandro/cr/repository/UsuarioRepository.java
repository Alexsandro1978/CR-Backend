package com.alexsandro.cr.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.alexsandro.cr.entity.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Usuario findByNome_usuario(String nome_usuario);
}
