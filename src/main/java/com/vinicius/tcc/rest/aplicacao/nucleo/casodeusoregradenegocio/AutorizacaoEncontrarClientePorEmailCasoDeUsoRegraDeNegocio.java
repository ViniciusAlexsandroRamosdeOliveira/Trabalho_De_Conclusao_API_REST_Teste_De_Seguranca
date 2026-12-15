package com.vinicius.tcc.rest.aplicacao.nucleo.casodeusoregradenegocio;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import com.vinicius.tcc.rest.aplicacao.portas.entrada.EncontrarClientePorEmailPortaDeEntrada;
import com.vinicius.tcc.rest.aplicacao.portas.saida.EncontrarClientePorEmailPortaDeSaida;

public class AutorizacaoEncontrarClientePorEmailCasoDeUsoRegraDeNegocio implements UserDetailsService, EncontrarClientePorEmailPortaDeEntrada{
	
	private final EncontrarClientePorEmailPortaDeSaida encontrarClientePorEmailPortaDeSaida;
	
	public AutorizacaoEncontrarClientePorEmailCasoDeUsoRegraDeNegocio(EncontrarClientePorEmailPortaDeSaida encontrarClientePorEmailPortaDeSaida) {
		this.encontrarClientePorEmailPortaDeSaida = encontrarClientePorEmailPortaDeSaida;
	}
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		return encontrarClientePorEmailPortaDeSaida.encontrar(username);
	}

}
