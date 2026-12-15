package com.vinicius.tcc.rest.configuracao;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.vinicius.tcc.rest.aplicacao.nucleo.casodeusoregradenegocio.LoginClienteNaAplicacaoCasoDeUsoRegraDeNegocio;
import com.vinicius.tcc.rest.infraestrutura.seguranca.URLsEHeaders;

@Configuration
public class LoginClienteNaAplicacaoConfiguracao {
	
	@Bean
	public LoginClienteNaAplicacaoCasoDeUsoRegraDeNegocio loginClienteNaAplicacaoCasoDeUsoRegraDeNegocio(URLsEHeaders urlEHeaders) {
		return new LoginClienteNaAplicacaoCasoDeUsoRegraDeNegocio(urlEHeaders);
	}
}
