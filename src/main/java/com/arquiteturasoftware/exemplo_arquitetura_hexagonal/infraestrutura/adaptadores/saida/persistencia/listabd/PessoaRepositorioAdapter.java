package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.saida.persistencia.listabd;

import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.saida.persistencia.listabd.dao.PessoaDao;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.saida.persistencia.listabd.mapper.PessoaMapper;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.negocio.model.PessoaBo;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.portas.saida.persistencia.listabd.PessoaRepositorioPort;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Component
public class PessoaRepositorioAdapter implements PessoaRepositorioPort {

    private final List<PessoaDao> pessoaRepositorio = new ArrayList<>();

    @Override
    public PessoaBo cadastrarPessoa(PessoaBo pessoaBo) {
        PessoaDao dao = PessoaMapper.toDao(pessoaBo);

        dao.setId(pessoaRepositorio.size() + 1);

        pessoaRepositorio.add(dao);
        return PessoaMapper.toBo(dao);
    }

    @Override
    public PessoaBo buscarPeloNome(String nome) {
        return pessoaRepositorio.stream()
                .filter(p -> Objects.equals(p.getNome(), nome))
                .findFirst()
                .map(PessoaMapper::toBo)
                .orElse(null);
    }

    @Override
    public PessoaBo buscarPeloCpf(String cpf) {
        return pessoaRepositorio.stream()
                .filter(p -> Objects.equals(p.getCpf(), cpf))
                .findFirst()
                .map(PessoaMapper::toBo)
                .orElse(null);
    }

    @Override
    public PessoaBo buscarPorId(Integer id) {
        return pessoaRepositorio.stream()
                .filter(p -> Objects.equals(p.getId(), id))
                .findFirst()
                .map(PessoaMapper::toBo)
                .orElse(null);
    }

    @Override
    public List<PessoaBo> listar() {
        return pessoaRepositorio.stream()
                .map(PessoaMapper::toBo)
                .toList();
    }
}
