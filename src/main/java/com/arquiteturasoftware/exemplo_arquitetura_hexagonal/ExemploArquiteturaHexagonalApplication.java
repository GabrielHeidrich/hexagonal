package com.arquiteturasoftware.exemplo_arquitetura_hexagonal;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class ExemploArquiteturaHexagonalApplication {

	public static void main(String[] args) {
		SpringApplication.run(ExemploArquiteturaHexagonalApplication.class, args);
	}

}
