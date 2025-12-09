package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.negocio.model;

public class PessoaBo {

    private int id;

    private String nome;

    private int idade;

    private float altura;

    private String genero;

    private String cpf;

    private String situacaoCpf;
    private EnderecoBo endereco;

    public void validate() {
        if (nome == null || nome.isEmpty() || nome.length() < 3) {
            throw new IllegalArgumentException("Nome deve ter pelo menos 3 caracteres.");
        }
        if (idade < 18) {
            throw new IllegalArgumentException("Idade deve ser maior ou igual a 18 anos.");
        }
        if (cpf == null) {
            throw new IllegalArgumentException("Cpf nao pode ser nulo.");

        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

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

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getSituacaoCpf() {
        return situacaoCpf;
    }

    public void setSituacaoCpf(String situacaoCpf) {
        this.situacaoCpf = situacaoCpf;
    }

    public EnderecoBo getEndereco() {
        return endereco;
    }

    public void setEndereco(EnderecoBo endereco) {
        this.endereco = endereco;
    }

}
