package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptador.saida.repositorio;

import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptador.saida.repositorio.dao.PessoaDao;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.porta.saida.PessoaRepositorioPort;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.negocio.model.PessoaBo;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Component
public class PessoaRepositorioAdapter implements PessoaRepositorioPort {

    private List<PessoaDao> pessoaDaos = new ArrayList<>();

    @Override
    public PessoaBo cadastrarPessoa(PessoaBo pessoa) {
        final PessoaDao pessoaDao = new PessoaDao();
        pessoaDao.setNome(pessoa.getNome());
        pessoaDao.setAltura(pessoa.getAltura());
        pessoaDao.setCpf(pessoa.getCpf());
        pessoaDao.setGenero(pessoa.getGenero());
        pessoaDao.setIdade(pessoa.getIdade());

        this.pessoaDaos.add(pessoaDao);

        final PessoaBo pessoaCadastradaBo = new PessoaBo();
        pessoaCadastradaBo.setNome(pessoaDao.getNome());
        pessoaCadastradaBo.setIdade(pessoaDao.getIdade());
        pessoaCadastradaBo.setAltura(pessoaDao.getAltura());
        pessoaCadastradaBo.setGenero(pessoaDao.getGenero());
        pessoaCadastradaBo.setCpf(pessoaDao.getCpf());

        return pessoaCadastradaBo;
    }

    @Override
    public PessoaBo buscarPeloNome(String nome) {
        for (PessoaDao dao : this.pessoaDaos) {
            if (Objects.equals(dao.getNome(), nome)) {
                final PessoaBo pessoaBo = new PessoaBo();
                pessoaBo.setNome(dao.getNome());
                pessoaBo.setIdade(dao.getIdade());
                pessoaBo.setAltura(dao.getAltura());
                pessoaBo.setGenero(dao.getGenero());
                pessoaBo.setCpf(dao.getCpf());

                return pessoaBo;
            }
        }
        return null;
    }

    @Override
    public PessoaBo buscarPeloCpf(String cpf) {
        for (PessoaDao dao : this.pessoaDaos) {
            if (Objects.equals(dao.getCpf(), cpf)) {
                final PessoaBo pessoaBo = new PessoaBo();
                pessoaBo.setNome(dao.getNome());
                pessoaBo.setIdade(dao.getIdade());
                pessoaBo.setAltura(dao.getAltura());
                pessoaBo.setGenero(dao.getGenero());
                pessoaBo.setCpf(dao.getCpf());

                return pessoaBo;
            }
        }
        return null;
    }
}
