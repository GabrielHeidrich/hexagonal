package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.saida.validacaocpf.cliente;

import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.saida.validacaocpf.dto.SituacaoCpfDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;

@Component
@FeignClient(name = "cpfApi", url = "${client.cpf-api.url}")
public interface CpfApiClient {

    @GetMapping("/validacao-cpf/{cpf}")
    SituacaoCpfDto consultarSitacaoCpf(String cpf);
}
