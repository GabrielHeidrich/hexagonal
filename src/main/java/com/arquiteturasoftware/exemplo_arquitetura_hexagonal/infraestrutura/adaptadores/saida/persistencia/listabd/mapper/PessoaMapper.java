package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.saida.persistencia.listabd.mapper;

import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.saida.persistencia.listabd.dao.PessoaDao;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.negocio.model.PessoaBo;

public class PessoaMapper {

    public static PessoaDao toDao(PessoaBo bo) {
        PessoaDao dao = new PessoaDao();

        dao.setId(bo.getId());
        dao.setNome(bo.getNome());
        dao.setIdade(bo.getIdade());
        dao.setAltura(bo.getAltura());
        dao.setGenero(bo.getGenero());
        dao.setCpf(bo.getCpf());
        dao.setSituacaoCpf(bo.getSituacaoCpf());

        // Endereço
        dao.setEndereco(EnderecoMapper.toDao(bo.getEndereco()));

        return dao;
    }

    public static PessoaBo toBo(PessoaDao dao) {
        PessoaBo bo = new PessoaBo();

        bo.setId(dao.getId());
        bo.setNome(dao.getNome());
        bo.setIdade(dao.getIdade());
        bo.setAltura(dao.getAltura());
        bo.setGenero(dao.getGenero());
        bo.setCpf(dao.getCpf());
        bo.setSituacaoCpf(dao.getSituacaoCpf());

        // Endereço
        bo.setEndereco(EnderecoMapper.toBo(dao.getEndereco()));

        return bo;
    }
}
