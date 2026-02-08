package com.alexsandro.cr.DTO.requisicao;

public class pesquisaDTO {
    private String filtro;
    private String valor;
    private Long usuarioId;

    public pesquisaDTO(String filtro, String valor, Long usuarioId) {
        this.filtro = filtro;
        this.valor = valor;
        this.usuarioId = usuarioId;
    }

    public pesquisaDTO() {
    }

    public String getFiltro() {
        return filtro;
    }

    public void setFiltro(String filtro) {
        this.filtro = filtro;
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) {
        this.valor = valor;
    }

    public Long getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(Long usuarioId) {
        this.usuarioId = usuarioId;
    }

}
