package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.aplicacao.portas.entrada.web;

import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptador.entrada.web.dto.PessoaDto;

public interface PessoaControllerPort {

    PessoaDto cadastrarPessoa(PessoaDto pessoaDto);
}
