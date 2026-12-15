package com.vinicius.tcc.rest.configuracao;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.vinicius.tcc.rest.adaptadores.saida.AdaptadorDeInsercaoDeClientes;
import com.vinicius.tcc.rest.aplicacao.nucleo.casodeusoregradenegocio.InserirClienteCasoDeUsoRegraDeNegocio;

@Configuration
public class InserirClienteConfiguracao {
	
	@Bean
	public InserirClienteCasoDeUsoRegraDeNegocio inserirClienteCasoDeUsoRegraDeNegocio(AdaptadorDeInsercaoDeClientes adaptadorDeInsercaoDeClientes) {
		return new InserirClienteCasoDeUsoRegraDeNegocio(adaptadorDeInsercaoDeClientes);
	}
	
}
