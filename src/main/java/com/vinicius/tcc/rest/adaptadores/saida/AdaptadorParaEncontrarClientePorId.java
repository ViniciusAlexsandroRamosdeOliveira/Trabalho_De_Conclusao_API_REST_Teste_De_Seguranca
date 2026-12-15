package com.vinicius.tcc.rest.adaptadores.saida;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.vinicius.tcc.rest.adaptadores.saida.repositorio.RepositorioDeCliente;
import com.vinicius.tcc.rest.adaptadores.saida.repositorio.entidade.EntidadeCliente;
import com.vinicius.tcc.rest.aplicacao.portas.saida.EncontrarClientePorIdPortaDeSaida;

@Component
public class AdaptadorParaEncontrarClientePorId implements EncontrarClientePorIdPortaDeSaida{
	
	@Autowired
	private RepositorioDeCliente repositorioDeCliente;
	
	@Override
	public EntidadeCliente encontrar(String email) {
		var entidadeCliente = repositorioDeCliente.findByEmail(email);
		return entidadeCliente;
	}

}