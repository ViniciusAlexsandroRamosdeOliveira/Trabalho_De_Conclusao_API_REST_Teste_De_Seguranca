package com.vinicius.tcc.rest.adaptadores.saida;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import com.vinicius.tcc.rest.adaptadores.saida.repositorio.RepositorioDeCliente;
import com.vinicius.tcc.rest.aplicacao.portas.saida.EncontrarClientePorEmailPortaDeSaida;

@Component
public class AdaptadorParaEncontrarClientePorEmail implements EncontrarClientePorEmailPortaDeSaida{
	
	@Autowired
	private RepositorioDeCliente repositorioDeCliente;
	
	public UserDetails encontrar(String email) {
		var entidadeCliente = repositorioDeCliente.findByEmail(email);
		return entidadeCliente;
	}
	
}