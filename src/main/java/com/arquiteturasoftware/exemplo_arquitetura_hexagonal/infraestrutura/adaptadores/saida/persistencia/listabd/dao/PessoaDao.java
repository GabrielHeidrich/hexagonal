package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.saida.persistencia.listabd.dao;

public class PessoaDao {

    private Integer id;
    private String nome;
    private Integer idade;
    private Float altura;
    private String genero;
    private String cpf;
    private String situacaoCpf;

    private EnderecoDao endereco; // agora o tipo existe e está no mesmo pacote

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public Integer getIdade() { return idade; }
    public void setIdade(Integer idade) { this.idade = idade; }

    public Float getAltura() { return altura; }
    public void setAltura(Float altura) { this.altura = altura; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getSituacaoCpf() { return situacaoCpf; }
    public void setSituacaoCpf(String situacaoCpf) { this.situacaoCpf = situacaoCpf; }

    public EnderecoDao getEndereco() { return endereco; }
    public void setEndereco(EnderecoDao endereco) { this.endereco = endereco; }
}
