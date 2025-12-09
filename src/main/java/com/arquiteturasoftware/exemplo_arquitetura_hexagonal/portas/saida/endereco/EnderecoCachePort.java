package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.portas.saida.endereco;

import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.negocio.model.EnderecoBo;

public interface EnderecoCachePort {

    void salvar(String cep, EnderecoBo endereco);

    EnderecoBo buscar(String cep);
}
