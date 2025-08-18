package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.saida.persistencia.listabd;

import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.saida.persistencia.listabd.dao.PessoaDao;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.portas.saida.persistencia.listabd.PessoaRepositorioPort;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.portas.saida.persistencia.listabd.mapper.PessoaMapper;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.negocio.model.PessoaBo;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Component
public class PessoaRepositorioAdapter implements PessoaRepositorioPort {

    private final List<PessoaDao> pessoaRepositorio = new ArrayList<>();

    @Override
    public PessoaBo cadastrarPessoa(PessoaBo pessoaBo) {
        final PessoaDao pessoaDao = PessoaMapper.toDao(pessoaBo);

        pessoaDao.setId(pessoaRepositorio.size() + 1);
        this.pessoaRepositorio.add(pessoaDao);

        return PessoaMapper.toBo(pessoaDao);
    }

    @Override
    public PessoaBo buscarPeloNome(String nome) {
        for (PessoaDao dao : this.pessoaRepositorio) {
            if (Objects.equals(dao.getNome(), nome)) {
                return PessoaMapper.toBo(dao);
            }
        }
        return null;
    }

    @Override
    public PessoaBo buscarPeloCpf(String cpf) {
        for (PessoaDao dao : this.pessoaRepositorio) {
            if (Objects.equals(dao.getCpf(), cpf)) {
                return PessoaMapper.toBo(dao);
            }
        }
        return null;
    }
}
