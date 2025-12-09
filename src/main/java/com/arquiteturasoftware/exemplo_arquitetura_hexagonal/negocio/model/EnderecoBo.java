package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.negocio.model;

public class EnderecoBo {

    private String cep;
    private String logradouro;
    private String bairro;
    private String cidade;      // já usamos no mapper
    private String estado;      // já usamos no mapper
    private String complemento; // usado pelo ViaCepEnderecoAdapter

    // --- getters/setters padrão ---

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getLogradouro() {
        return logradouro;
    }

    public void setLogradouro(String logradouro) {
        this.logradouro = logradouro;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getComplemento() {
        return complemento;
    }

    public void setComplemento(String complemento) {
        this.complemento = complemento;
    }

    // --- métodos "alias" para compatibilizar com ViaCEP ---

    // localidade <-> cidade
    public String getLocalidade() {
        return this.cidade;
    }

    public void setLocalidade(String localidade) {
        this.cidade = localidade;
    }

    // uf <-> estado
    public String getUf() {
        return this.estado;
    }

    public void setUf(String uf) {
        this.estado = uf;
    }
}
