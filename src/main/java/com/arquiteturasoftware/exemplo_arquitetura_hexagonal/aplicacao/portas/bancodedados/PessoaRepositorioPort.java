package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.aplicacao.portas.bancodedados;

import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.negocio.model.PessoaBo;

public interface PessoaRepositorioPort {

    PessoaBo cadastrarPessoa(PessoaBo pessoa);

    PessoaBo buscarPeloNome(String nome);

    PessoaBo buscarPeloCpf(String cpf);
}
