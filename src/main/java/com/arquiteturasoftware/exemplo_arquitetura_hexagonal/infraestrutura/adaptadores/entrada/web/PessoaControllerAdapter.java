package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.entrada.web;

import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.entrada.web.dto.PessoaDto;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.entrada.web.mappers.PessoaDtoMapper;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.portas.entrada.service.PessoaServicePort;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.portas.entrada.web.PessoaControllerPort;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.negocio.model.PessoaBo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
        final PessoaBo pessoaBo = PessoaDtoMapper.toBo(pessoaDto);

        PessoaBo pessoaBoCadastrada = pessoaServicePort.cadastrarPessoa(pessoaBo);

        return PessoaDtoMapper.toDto(pessoaBoCadastrada);

    }

}
