package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.aplicacao.services;

import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.portas.entrada.service.ConsultaCpfServicePort;
import org.springframework.stereotype.Service;

@Service
public class ConsultaCpfService implements ConsultaCpfServicePort {

    @Override
    public String consultarSituacaoCpf(String cpf) {
        // Mock / valor fixo para não depender da API externa em localhost:8081
        return "REGULAR";
    }
}
