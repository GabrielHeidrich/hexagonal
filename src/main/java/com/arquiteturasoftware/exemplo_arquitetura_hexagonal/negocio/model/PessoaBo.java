package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.negocio.model;

public class PessoaBo {

    private int id;

    private String nome;

    private int idade;

    private int altura;

    private String genero;

    private String cpf;

    public void validate() {
        if (nome == null || nome.isEmpty() || nome.length() < 3) {
            throw new IllegalArgumentException("Nome deve ter pelo menos 3 caracteres.");
        }
        if (idade < 18) {
            throw new IllegalArgumentException("Idade deve ser maior ou igual a 18 anos.");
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

    public int getAltura() {
        return altura;
    }

    public void setAltura(int altura) {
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
}
