package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.porta.saida;

import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.negocio.model.PessoaBo;

public interface PessoaRepositorioPort {

    PessoaBo cadastrarPessoa(PessoaBo pessoa);

    PessoaBo buscarPeloNome(String nome);

    PessoaBo buscarPeloCpf(String cpf);
}
