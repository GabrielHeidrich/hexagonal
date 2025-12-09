package com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.saida.viacep;

import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.infraestrutura.adaptadores.saida.viacep.dto.EnderecoViaCepDto;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.negocio.model.EnderecoBo;
import com.arquiteturasoftware.exemplo_arquitetura_hexagonal.portas.saida.endereco.BuscarEnderecoPorCepPort;
import feign.FeignException;
import org.springframework.stereotype.Component;

@Component
public class ViaCepEnderecoAdapter implements BuscarEnderecoPorCepPort {

    private final ViaCepClient viaCepClient;

    public ViaCepEnderecoAdapter(ViaCepClient viaCepClient) {
        this.viaCepClient = viaCepClient;
    }

    @Override
    public EnderecoBo buscarPorCep(String cep) {
        try {
            EnderecoViaCepDto dto = viaCepClient.buscarEnderecoPorCep(cep);

            if (dto == null || dto.getCep() == null) {
                throw new RuntimeException("CEP não encontrado: " + cep);
            }

            EnderecoBo endereco = new EnderecoBo();
            endereco.setCep(dto.getCep());
            endereco.setLogradouro(dto.getLogradouro());
            endereco.setComplemento(dto.getComplemento());
            endereco.setBairro(dto.getBairro());
            endereco.setLocalidade(dto.getLocalidade());
            endereco.setUf(dto.getUf());

            return endereco;

        } catch (FeignException e) {
            throw new RuntimeException("Erro ao consultar o ViaCEP: " + e.getMessage(), e);
        }
    }
}
