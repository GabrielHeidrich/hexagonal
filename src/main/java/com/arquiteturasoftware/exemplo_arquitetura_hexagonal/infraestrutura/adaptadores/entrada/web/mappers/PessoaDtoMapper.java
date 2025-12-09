package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.entrada.web.mappers;

import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.entrada.web.dto.EnderecoDto;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.entrada.web.dto.PessoaDto;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.negocio.model.EnderecoBo;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.negocio.model.PessoaBo;

public class PessoaDtoMapper {

    private PessoaDtoMapper() {}

    public static PessoaDto toDto(PessoaBo pessoaBo) {
        if (pessoaBo == null) return null;

        PessoaDto dto = new PessoaDto();
        dto.setId(pessoaBo.getId());
        dto.setNome(pessoaBo.getNome());
        dto.setIdade(pessoaBo.getIdade());
        dto.setAltura(pessoaBo.getAltura());
        dto.setGenero(pessoaBo.getGenero());
        dto.setCpf(pessoaBo.getCpf());
        dto.setSituacaoCpf(pessoaBo.getSituacaoCpf());

        if (pessoaBo.getEndereco() != null) {
            EnderecoDto enderecoDto = new EnderecoDto();
            enderecoDto.setCep(pessoaBo.getEndereco().getCep());
            dto.setEndereco(enderecoDto);
        }

        return dto;
    }

    public static PessoaBo toBo(PessoaDto dto) {
        if (dto == null) return null;

        PessoaBo bo = new PessoaBo();
        bo.setId(dto.getId());
        bo.setNome(dto.getNome());
        bo.setIdade(dto.getIdade());
        bo.setAltura(dto.getAltura());
        bo.setGenero(dto.getGenero());
        bo.setCpf(dto.getCpf());
        bo.setSituacaoCpf(dto.getSituacaoCpf());

        if (dto.getEndereco() != null) {
            EnderecoBo enderecoBo = new EnderecoBo();
            enderecoBo.setCep(dto.getEndereco().getCep());
            bo.setEndereco(enderecoBo);
        }

        return bo;
    }
}
