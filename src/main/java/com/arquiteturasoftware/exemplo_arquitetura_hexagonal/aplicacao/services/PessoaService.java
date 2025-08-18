package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.aplicacao.services;

import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.negocio.model.PessoaBo;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.portas.entrada.service.ConsultaCpfServicePort;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.portas.entrada.service.PessoaServicePort;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.portas.saida.persistencia.listabd.PessoaRepositorioPort;
import org.springframework.stereotype.Service;

@Service
public class PessoaService implements PessoaServicePort {

    private final PessoaRepositorioPort pessoaRepositorioPort;

    private final ConsultaCpfServicePort consultaCpfServicePort;

    public PessoaService(PessoaRepositorioPort pessoaRepositorioPort, ConsultaCpfServicePort consultaCpfServicePort) {
        this.pessoaRepositorioPort = pessoaRepositorioPort;
        this.consultaCpfServicePort = consultaCpfServicePort;
    }

    @Override
    public PessoaBo cadastrarPessoa(PessoaBo pessoaBo) {
        pessoaBo.validate();
        validarPessoaComNomeDuplicado(pessoaBo);
        validarPessoaComCpfDuplicado(pessoaBo);

        final String situacao = consultaCpfServicePort.consultarSituacaoCpf(pessoaBo.getCpf());
        pessoaBo.setSituacaoCpf(situacao);

        return pessoaRepositorioPort.cadastrarPessoa(pessoaBo);
    }

    private void validarPessoaComCpfDuplicado(PessoaBo pessoaBo) {
        final PessoaBo pessoaComCpfDuplicado = pessoaRepositorioPort.buscarPeloCpf(pessoaBo.getCpf());
        if (pessoaComCpfDuplicado != null) {
            throw new RuntimeException("Já existe uma pessoa cadastrada com o nome: " + pessoaBo.getNome());
        }
    }

    private void validarPessoaComNomeDuplicado(PessoaBo pessoaBo) {
        final PessoaBo pessoaComNomeDuplicado = pessoaRepositorioPort.buscarPeloNome(pessoaBo.getNome());
        if (pessoaComNomeDuplicado != null) {
            throw new RuntimeException("Já existe uma pessoa cadastrada com o nome: " + pessoaBo.getNome());
        }
    }

}
