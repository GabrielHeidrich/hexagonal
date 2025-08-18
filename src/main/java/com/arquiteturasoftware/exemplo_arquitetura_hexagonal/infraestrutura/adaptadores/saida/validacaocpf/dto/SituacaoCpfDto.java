package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.saida.validacaocpf.dto;


public class SituacaoCpfDto {

    private String cpf;

    private String situacao;

    public SituacaoCpfDto(String cpf, String situacao) {
        this.cpf = cpf;
        this.situacao = situacao;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getSituacao() {
        return situacao;
    }

    public void setSituacao(String situacao) {
        this.situacao = situacao;
    }
}
