package com.vinicius.tcc.rest.aplicacao.portas.entrada;

import org.springframework.security.core.userdetails.UserDetails;

public interface EncontrarClientePorEmailPortaDeEntrada {
	
	UserDetails loadUserByUsername(String username);
	
}
