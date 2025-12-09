package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.portas.saida.persistencia.listabd;

import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.negocio.model.PessoaBo;

import java.util.List;

public interface PessoaRepositorioPort {

    PessoaBo cadastrarPessoa(PessoaBo pessoaBo);

    PessoaBo buscarPeloNome(String nome);

    PessoaBo buscarPeloCpf(String cpf);

    PessoaBo buscarPorId(Integer id);

    List<PessoaBo> listar();
}
