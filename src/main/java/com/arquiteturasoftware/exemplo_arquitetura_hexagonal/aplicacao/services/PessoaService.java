package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.aplicacao.services;

import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.negocio.model.EnderecoBo;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.negocio.model.PessoaBo;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.portas.entrada.service.ConsultaCpfServicePort;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.portas.entrada.service.PessoaServicePort;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.portas.saida.endereco.BuscarEnderecoPorCepPort;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.portas.saida.endereco.EnderecoCachePort;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.portas.saida.persistencia.listabd.PessoaRepositorioPort;
import org.springframework.stereotype.Service;

@Service
public class PessoaService implements PessoaServicePort {

    private final PessoaRepositorioPort pessoaRepositorioPort;
    private final ConsultaCpfServicePort consultaCpfServicePort;

    private final BuscarEnderecoPorCepPort buscarEnderecoPorCepPort;
    private final EnderecoCachePort enderecoCachePort;

    public PessoaService(PessoaRepositorioPort pessoaRepositorioPort,
                         ConsultaCpfServicePort consultaCpfServicePort,
                         BuscarEnderecoPorCepPort buscarEnderecoPorCepPort,
                         EnderecoCachePort enderecoCachePort) {

        this.pessoaRepositorioPort = pessoaRepositorioPort;
        this.consultaCpfServicePort = consultaCpfServicePort;
        this.buscarEnderecoPorCepPort = buscarEnderecoPorCepPort;
        this.enderecoCachePort = enderecoCachePort;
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
            throw new RuntimeException("Já existe uma pessoa cadastrada com o CPF: " + pessoaBo.getCpf());
        }
    }

    private void validarPessoaComNomeDuplicado(PessoaBo pessoaBo) {
        final PessoaBo pessoaComNomeDuplicado = pessoaRepositorioPort.buscarPeloNome(pessoaBo.getNome());
        if (pessoaComNomeDuplicado != null) {
            throw new RuntimeException("Já existe uma pessoa cadastrada com o nome: " + pessoaBo.getNome());
        }
    }

    @Override
    public PessoaBo adicionarEndereco(Integer idPessoa, String cep) {

        PessoaBo pessoa = pessoaRepositorioPort.buscarPorId(idPessoa);
        if (pessoa == null) {
            throw new RuntimeException("Pessoa não encontrada para o ID: " + idPessoa);
        }

        EnderecoBo endereco = enderecoCachePort.buscar(cep);

        if (endereco == null) {
            endereco = buscarEnderecoPorCepPort.buscarPorCep(cep);
            enderecoCachePort.salvar(cep, endereco);
        }

        pessoa.setEndereco(endereco);

        return pessoaRepositorioPort.cadastrarPessoa(pessoa);
    }
}
