package com.vinicius.tcc.rest.configuracao;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.vinicius.tcc.rest.adaptadores.saida.AdaptadorParaEncontrarClientePorEmail;
import com.vinicius.tcc.rest.aplicacao.nucleo.casodeusoregradenegocio.AutorizacaoEncontrarClientePorEmailCasoDeUsoRegraDeNegocio;

@Configuration
public class AutorizacaoEncontrarClientePorEmailConfiguracao {
	
	@Bean
	public AutorizacaoEncontrarClientePorEmailCasoDeUsoRegraDeNegocio autorizacaoEncontrarClientePorEmailCasoDeUsoRegraDeNegocio(AdaptadorParaEncontrarClientePorEmail adaptadorParaEncontrarClientePorEmail) {
		return new AutorizacaoEncontrarClientePorEmailCasoDeUsoRegraDeNegocio(adaptadorParaEncontrarClientePorEmail);
	}
	
}
