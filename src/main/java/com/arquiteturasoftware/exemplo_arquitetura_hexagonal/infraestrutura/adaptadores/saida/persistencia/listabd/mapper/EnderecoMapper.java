package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.saida.persistencia.listabd.mapper;

import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.saida.persistencia.listabd.dao.EnderecoDao;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.negocio.model.EnderecoBo;

public class EnderecoMapper {

    public static EnderecoDao toDao(EnderecoBo bo) {
        if (bo == null) return null;

        EnderecoDao dao = new EnderecoDao();
        dao.setCep(bo.getCep());
        dao.setLogradouro(bo.getLogradouro());
        dao.setBairro(bo.getBairro());
        dao.setCidade(bo.getCidade());
        dao.setEstado(bo.getEstado());
        return dao;
    }

    public static EnderecoBo toBo(EnderecoDao dao) {
        if (dao == null) return null;

        EnderecoBo bo = new EnderecoBo();
        bo.setCep(dao.getCep());
        bo.setLogradouro(dao.getLogradouro());
        bo.setBairro(dao.getBairro());
        bo.setCidade(dao.getCidade());
        bo.setEstado(dao.getEstado());
        return bo;
    }
}
