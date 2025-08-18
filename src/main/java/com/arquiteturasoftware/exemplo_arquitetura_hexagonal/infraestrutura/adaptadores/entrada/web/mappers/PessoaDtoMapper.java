package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.entrada.web.mappers;

import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.entrada.web.dto.PessoaDto;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.negocio.model.PessoaBo;

public class PessoaDtoMapper {

    private PessoaDtoMapper() {
    }

    public static PessoaDto toDto(PessoaBo pessoaBo) {
        if (pessoaBo == null) {
            return null;
        }
        final PessoaDto pessoaDto = new PessoaDto();
        pessoaDto.setAltura(pessoaBo.getAltura());
        pessoaDto.setGenero(pessoaBo.getGenero());
        pessoaDto.setIdade(pessoaBo.getIdade());
        pessoaDto.setNome(pessoaBo.getNome());
        pessoaDto.setCpf(pessoaBo.getCpf());
        pessoaDto.setSituacaoCpf(pessoaBo.getSituacaoCpf());

        return pessoaDto;
    }

    public static PessoaBo toBo(PessoaDto pessoaDto) {
        if (pessoaDto == null) {
            return null;
        }
        final PessoaBo pessoaBo = new PessoaBo();
        pessoaBo.setAltura(pessoaDto.getAltura());
        pessoaBo.setGenero(pessoaDto.getGenero());
        pessoaBo.setIdade(pessoaDto.getIdade());
        pessoaBo.setNome(pessoaDto.getNome());
        pessoaBo.setCpf(pessoaDto.getCpf());
        pessoaBo.setSituacaoCpf(pessoaDto.getSituacaoCpf());

        return pessoaBo;
    }
}
