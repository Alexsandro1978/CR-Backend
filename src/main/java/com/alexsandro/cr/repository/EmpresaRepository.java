package com.alexsandro.cr.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.alexsandro.cr.entity.Empresa;
import com.alexsandro.cr.entity.Usuario;

@Repository
public interface EmpresaRepository extends JpaRepository<Empresa, Long> {

    @Query("SELECT e FROM Empresa e JOIN e.socio s JOIN FETCH e.usuario WHERE 1=1 AND s.cpfcnpjSocio = :valor AND e.usuario = :usuario")
    List<Empresa> listarPorSocio(String valor, Usuario usuario);

    @Query("SELECT e FROM Empresa e JOIN e.socio s JOIN FETCH e.usuario WHERE 1=1 AND e.cnpjEmpresa = :valor AND e.usuario = :usuario")
    List<Empresa> listarPorCnpj(String valor, Usuario usuario);

    @Query("SELECT e FROM Empresa e JOIN e.socio s JOIN FETCH e.usuario WHERE 1=1 AND e.conta = :valor AND e.usuario = :usuario")
    List<Empresa> listarPorConta(String valor, Usuario usuario);

    @Query("SELECT e FROM Empresa e JOIN e.socio s JOIN FETCH e.usuario WHERE 1=1 AND e.usuario = :usuario")
    List<Empresa> findAllByUsuario(Usuario usuario);
}
