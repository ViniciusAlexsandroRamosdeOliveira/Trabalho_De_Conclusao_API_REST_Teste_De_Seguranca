package com.vinicius.tcc.rest.configuracao;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.vinicius.tcc.rest.adaptadores.saida.AdaptadorParaAtualizarCliente;
import com.vinicius.tcc.rest.aplicacao.nucleo.casodeusoregradenegocio.AtualizarClienteCasoDeUsoRegraDeNegocio;
import com.vinicius.tcc.rest.aplicacao.nucleo.casodeusoregradenegocio.EncontrarClientePorIdCasoDeUsoRegraDeNegocio;
import com.vinicius.tcc.rest.infraestrutura.seguranca.URLsEHeaders;

@Configuration
public class AtualizarClienteConfiguracao {
	
	@Bean
	public AtualizarClienteCasoDeUsoRegraDeNegocio atualizarClienteCasoDeUsoRegraDeNegocio(EncontrarClientePorIdCasoDeUsoRegraDeNegocio encontrarClientePorIdCasoDeUsoRegraDeNegocio, AdaptadorParaAtualizarCliente adaptadorParaAtualizarCliente, URLsEHeaders urlEHeaders) {
		return new AtualizarClienteCasoDeUsoRegraDeNegocio(encontrarClientePorIdCasoDeUsoRegraDeNegocio, adaptadorParaAtualizarCliente, urlEHeaders);
	}
	
}
