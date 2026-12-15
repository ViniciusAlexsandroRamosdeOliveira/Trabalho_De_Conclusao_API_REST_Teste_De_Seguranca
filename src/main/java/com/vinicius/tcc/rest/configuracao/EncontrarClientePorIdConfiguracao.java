
package com.vinicius.tcc.rest.configuracao;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.vinicius.tcc.rest.adaptadores.saida.AdaptadorParaEncontrarClientePorId;
import com.vinicius.tcc.rest.aplicacao.nucleo.casodeusoregradenegocio.EncontrarClientePorIdCasoDeUsoRegraDeNegocio;
import com.vinicius.tcc.rest.infraestrutura.seguranca.URLsEHeaders;

@Configuration
public class EncontrarClientePorIdConfiguracao {
	
	@Bean
	public EncontrarClientePorIdCasoDeUsoRegraDeNegocio encontrarClientePorIdCasoDeUsoRegraDeNegocio(AdaptadorParaEncontrarClientePorId adaptadorParaEncontrarClientePorId, URLsEHeaders urlEHeaders) {
		return new EncontrarClientePorIdCasoDeUsoRegraDeNegocio(adaptadorParaEncontrarClientePorId, urlEHeaders);
	}
	
}
