package com.alexsandro.cr.DTO.resposta;

public class SocioDTO {
    private String nome_socio;
    private String cpfcnpj_socio;

    public SocioDTO() {
    }

    public SocioDTO(String nome_socio, String cpfcnpj_socio) {
        this.nome_socio = nome_socio;
        this.cpfcnpj_socio = cpfcnpj_socio;
    }

    public String getCpfcnpj_socio() {
        return cpfcnpj_socio;
    }

    public String getNome_socio() {
        return nome_socio;
    }

    public void setCpfcnpj_socio(String cpfcnpj_socio) {
        this.cpfcnpj_socio = cpfcnpj_socio;
    }

    public void setNome_socio(String nome_socio) {
        this.nome_socio = nome_socio;
    }
}
