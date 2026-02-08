package com.alexsandro.cr.DTO.resposta;

public class UsuarioRespostaDTO {
    private long id_usuario;
    private String nome_usuario;
    private String tipo_usuario;

    public UsuarioRespostaDTO() {
    }

    public UsuarioRespostaDTO(long id_usuario, String nome_usuario, String tipo_usuario) {
        this.id_usuario = id_usuario;
        this.nome_usuario = nome_usuario;
        this.tipo_usuario = tipo_usuario;
    }

    public long getId_usuario() {
        return id_usuario;
    }

    public String getNome_usuario() {
        return nome_usuario;
    }

    public String getTipo_usuario() {
        return tipo_usuario;
    }

    public void setId_usuario(long id_usuario) {
        this.id_usuario = id_usuario;
    }

    public void setNome_usuario(String nome_usuario) {
        this.nome_usuario = nome_usuario;
    }

    public void setTipo_usuario(String tipo_usuario) {
        this.tipo_usuario = tipo_usuario;
    }
}
