package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.entrada.web.dto;

public class PessoaDto {

    private String nome;

    private int idade;

    private float altura;

    private String genero;

    private String cpf;

    private String situacaoCpf;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public float getAltura() {
        return altura;
    }

    public void setAltura(float altura) {
        this.altura = altura;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getSituacaoCpf() {
        return situacaoCpf;
    }

    public void setSituacaoCpf(String situacaoCpf) {
        this.situacaoCpf = situacaoCpf;
    }
}
