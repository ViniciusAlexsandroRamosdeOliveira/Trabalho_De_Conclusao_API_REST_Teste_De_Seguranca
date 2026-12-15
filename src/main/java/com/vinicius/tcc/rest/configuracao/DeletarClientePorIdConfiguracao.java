package com.vinicius.tcc.rest.configuracao;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.vinicius.tcc.rest.adaptadores.saida.AdaptadorParaDeletarClientePorId;
import com.vinicius.tcc.rest.aplicacao.nucleo.casodeusoregradenegocio.DeletarClientePorIdCasoDeUsoRegreDeNegocio;
import com.vinicius.tcc.rest.aplicacao.nucleo.casodeusoregradenegocio.EncontrarClientePorIdCasoDeUsoRegraDeNegocio;
import com.vinicius.tcc.rest.infraestrutura.seguranca.URLsEHeaders;

@Configuration
public class DeletarClientePorIdConfiguracao {
	
	@Bean
	public DeletarClientePorIdCasoDeUsoRegreDeNegocio deletarClientePorIdCasoDeUsoRegreDeNegocio(EncontrarClientePorIdCasoDeUsoRegraDeNegocio encontrarClientePorIdCasoDeUsoRegraDeNegocio, AdaptadorParaDeletarClientePorId adaptadorParaDeletarClientePorId, URLsEHeaders urlEHeaders) {
		return new DeletarClientePorIdCasoDeUsoRegreDeNegocio(encontrarClientePorIdCasoDeUsoRegraDeNegocio, adaptadorParaDeletarClientePorId, urlEHeaders);
	}
	
}
