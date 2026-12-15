package com.vinicius.tcc.rest.configuracao;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.vinicius.tcc.rest.aplicacao.nucleo.casodeusoregradenegocio.RegistrarClienteNaAplicacaoCasoDeUsoRegraDeNegocio;
import com.vinicius.tcc.rest.infraestrutura.seguranca.URLsEHeaders;

@Configuration
public class RegistrarClienteNaAplicacaoConfiguracao {
	
	@Bean
	public RegistrarClienteNaAplicacaoCasoDeUsoRegraDeNegocio registrarClienteNaAplicacaoCasoDeUsoRegraDeNegocio(URLsEHeaders urlEHeaders) {
		return new RegistrarClienteNaAplicacaoCasoDeUsoRegraDeNegocio(urlEHeaders);
	}
	
}
