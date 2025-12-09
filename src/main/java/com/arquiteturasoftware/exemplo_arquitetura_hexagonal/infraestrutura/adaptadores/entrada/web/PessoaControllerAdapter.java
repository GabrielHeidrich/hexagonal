package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.entrada.web;

import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.entrada.web.dto.EnderecoCepRequestDto;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.entrada.web.dto.PessoaDto;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.entrada.web.mappers.PessoaDtoMapper;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.negocio.model.PessoaBo;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.portas.entrada.service.PessoaServicePort;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.portas.entrada.web.PessoaControllerPort;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pessoa")
public class PessoaControllerAdapter implements PessoaControllerPort {

    private final PessoaServicePort pessoaServicePort;

    public PessoaControllerAdapter(PessoaServicePort pessoaServicePort) {
        this.pessoaServicePort = pessoaServicePort;
    }

    @Override
    @PostMapping
    public PessoaDto cadastrarPessoa(@RequestBody PessoaDto pessoaDto) {
        PessoaBo bo = PessoaDtoMapper.toBo(pessoaDto);
        PessoaBo salvo = pessoaServicePort.cadastrarPessoa(bo);
        return PessoaDtoMapper.toDto(salvo);
    }

    @Override
    @PostMapping("/{id}/endereco")
    public PessoaDto adicionarEndereco(@PathVariable("id") Integer idPessoa,
                                       @RequestBody EnderecoCepRequestDto requestDto) {

        PessoaBo pessoaAtualizada = pessoaServicePort.adicionarEndereco(idPessoa, requestDto.getCep());
        return PessoaDtoMapper.toDto(pessoaAtualizada);
    }
}
