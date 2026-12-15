package com.vinicius.tcc.rest.aplicacao.portas.saida;

import org.springframework.security.core.userdetails.UserDetails;

public interface EncontrarClientePorEmailPortaDeSaida {
	
	UserDetails encontrar(String email);
	
}
