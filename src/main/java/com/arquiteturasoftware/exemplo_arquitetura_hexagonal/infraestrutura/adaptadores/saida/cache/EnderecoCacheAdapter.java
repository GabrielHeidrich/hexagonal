package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.saida.cache;

import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.negocio.model.EnderecoBo;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.portas.saida.cache.redis.CachePort;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.portas.saida.endereco.EnderecoCachePort;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

@Component
public class EnderecoCacheAdapter implements EnderecoCachePort {

    private final CachePort cachePort;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public EnderecoCacheAdapter(CachePort cachePort) {
        this.cachePort = cachePort;
    }

    @Override
    public void salvar(String cep, EnderecoBo endereco) {
        try {
            String json = objectMapper.writeValueAsString(endereco);
            cachePort.salvar(cep, json, 60L); // TTL 60 minutos
        } catch (Exception e) {
            throw new RuntimeException("Erro ao salvar endereço no cache", e);
        }
    }

    @Override
    public EnderecoBo buscar(String cep) {
        try {
            String json = cachePort.buscar(cep);
            if (json == null) return null;
            return objectMapper.readValue(json, EnderecoBo.class);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao buscar endereço no cache", e);
        }
    }
}
