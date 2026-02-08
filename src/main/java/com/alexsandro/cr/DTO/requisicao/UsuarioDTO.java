package com.alexsandro.cr.DTO.requisicao;

public class UsuarioDTO {

    private String nome_usuario;
    private String senha_usuario;
    private String tipo_usuario;

    public UsuarioDTO() {
    }

    public UsuarioDTO(String nome_usuario, String senha_usuario, String tipo_usuario) {
        this.nome_usuario = nome_usuario;
        this.senha_usuario = senha_usuario;
        this.tipo_usuario = tipo_usuario;
    }

    public String getNome_usuario() {
        return nome_usuario;
    }

    public String getSenha_usuario() {
        return senha_usuario;
    }

    public String getTipo_usuario() {
        return tipo_usuario;
    }

    public void setNome_usuario(String nome_usuario) {
        this.nome_usuario = nome_usuario;
    }

    public void setSenha_usuario(String senha_usuario) {
        this.senha_usuario = senha_usuario;
    }

    public void setTipo_usuario(String tipo_usuario) {
        this.tipo_usuario = tipo_usuario;
    }
}
