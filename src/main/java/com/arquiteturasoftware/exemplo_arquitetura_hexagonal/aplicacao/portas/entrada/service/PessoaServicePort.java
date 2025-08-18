package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.aplicacao.portas.entrada.service;

import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.negocio.model.PessoaBo;

public interface PessoaServicePort {

    PessoaBo cadastrarPessoa(PessoaBo pessoaBo);
}
