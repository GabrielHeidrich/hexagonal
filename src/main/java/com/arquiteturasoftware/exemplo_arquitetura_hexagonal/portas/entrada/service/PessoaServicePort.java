package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.portas.entrada.service;

import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.negocio.model.PessoaBo;

public interface PessoaServicePort {

    PessoaBo cadastrarPessoa(PessoaBo pessoaBo);
    PessoaBo adicionarEndereco(Integer idPessoa, String cep);

}
