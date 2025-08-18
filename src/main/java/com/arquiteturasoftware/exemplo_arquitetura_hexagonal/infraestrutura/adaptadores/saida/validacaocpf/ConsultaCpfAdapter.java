package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.saida.validacaocpf;

import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.saida.validacaocpf.cliente.CpfApiClient;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.saida.validacaocpf.dto.SituacaoCpfDto;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.portas.saida.validacaocpf.ConsultaCpfPort;
import feign.FeignException;
import org.springframework.stereotype.Component;

@Component
public class ConsultaCpfAdapter implements ConsultaCpfPort {

    private final CpfApiClient cpfApiClient;

    public ConsultaCpfAdapter(CpfApiClient cpfApiClient) {
        this.cpfApiClient = cpfApiClient;
    }

    @Override
    public String consultarSituacaoCpf(String cpf) {
        try {
            final SituacaoCpfDto situacaoCpfDto = cpfApiClient.consultarSitacaoCpf(cpf);

            return situacaoCpfDto.getSituacao();
        } catch (FeignException.NotFound e) {
            return "CPF não encontrado: " + e;
        } catch (FeignException e) {
            return "Erro ao consultar CPF: " + e;
        }
    }
}
