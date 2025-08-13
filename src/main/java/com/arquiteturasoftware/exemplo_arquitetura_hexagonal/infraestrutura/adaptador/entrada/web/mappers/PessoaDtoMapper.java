package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptador.entrada.web.mappers;

import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptador.entrada.web.dto.PessoaDto;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.negocio.model.PessoaBo;

public class PessoaDtoMapper {

    public static PessoaDto toDto(PessoaBo pessoaBo) {
        PessoaDto pessoaDtoCadastrada = new PessoaDto();
        pessoaDtoCadastrada.setAltura(pessoaBo.getAltura());
        pessoaDtoCadastrada.setGenero(pessoaBo.getGenero());
        pessoaDtoCadastrada.setIdade(pessoaBo.getIdade());
        pessoaDtoCadastrada.setNome(pessoaBo.getNome());

        return pessoaDtoCadastrada;
    }

    public static PessoaBo toBo(PessoaDto pessoaDto) {
        PessoaBo pessoaBo = new PessoaBo();
        pessoaBo.setAltura(pessoaDto.getAltura());
        pessoaBo.setGenero(pessoaDto.getGenero());
        pessoaBo.setIdade(pessoaDto.getIdade());
        pessoaBo.setNome(pessoaDto.getNome());

        return pessoaBo;
    }
}
