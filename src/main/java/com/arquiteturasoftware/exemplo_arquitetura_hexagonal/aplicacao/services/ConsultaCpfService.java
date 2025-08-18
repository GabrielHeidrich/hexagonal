package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.aplicacao.services;

import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.saida.validacaocpf.cliente.CpfApiClient;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.saida.validacaocpf.dto.SituacaoCpfDto;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.portas.entrada.service.ConsultaCpfServicePort;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.portas.saida.cache.redis.CachePort;
import org.springframework.stereotype.Service;

@Service
public class ConsultaCpfService implements ConsultaCpfServicePort {

    private final CachePort cachePort;

    private final CpfApiClient cpfApiClient;

    private static final String CHAVE_CACHE = "cpf_situacao::";

    public ConsultaCpfService(CachePort cachePort, CpfApiClient cpfApiClient) {
        this.cachePort = cachePort;
        this.cpfApiClient = cpfApiClient;
    }

    @Override
    public String consultarSituacaoCpf(String cpf) {
        final String cacheKey = CHAVE_CACHE + cpf;
        final String situacaoCpf = cachePort.buscar(cacheKey);

        if (situacaoCpf == null) {
            final SituacaoCpfDto situacaoCpfDto = cpfApiClient.consultarSitacaoCpf(cpf);

            cachePort.salvar(cacheKey, situacaoCpfDto.getSituacao(), 1440);
            return situacaoCpfDto.getSituacao();
        }
        return situacaoCpf;
    }
}
