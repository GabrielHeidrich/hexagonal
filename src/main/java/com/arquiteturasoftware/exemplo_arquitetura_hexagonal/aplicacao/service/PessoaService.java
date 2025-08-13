package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.aplicacao.service;

import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.porta.entrada.service.PessoaServicePort;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.porta.saida.PessoaRepositorioPort;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.negocio.model.PessoaBo;
import org.springframework.stereotype.Service;

@Service
public class PessoaService implements PessoaServicePort {

    private final PessoaRepositorioPort pessoaRepositorioPort;

    public PessoaService(PessoaRepositorioPort pessoaRepositorioPort) {
        this.pessoaRepositorioPort = pessoaRepositorioPort;
    }

    @Override
    public PessoaBo cadastrarPessoa(PessoaBo pessoaBo) {
        pessoaBo.validate();

        final PessoaBo pessoaComNomeDuplicado = pessoaRepositorioPort.buscarPeloNome(pessoaBo.getNome());
        if (pessoaComNomeDuplicado != null) {
            throw new RuntimeException("Já existe uma pessoa cadastrada com o nome: " + pessoaBo.getNome());
        }
        final PessoaBo pessoaComCpfDuplicado = pessoaRepositorioPort.buscarPeloCpf(pessoaBo.getCpf());
        if (pessoaComCpfDuplicado != null) {
            throw new RuntimeException("Já existe uma pessoa cadastrada com o nome: " + pessoaBo.getNome());
        }
        return pessoaRepositorioPort.cadastrarPessoa(pessoaBo);
    }

}
