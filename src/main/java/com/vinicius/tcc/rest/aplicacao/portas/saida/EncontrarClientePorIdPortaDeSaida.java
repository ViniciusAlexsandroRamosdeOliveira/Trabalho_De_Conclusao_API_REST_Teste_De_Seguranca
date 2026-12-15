package com.vinicius.tcc.rest.aplicacao.portas.saida;

import com.vinicius.tcc.rest.adaptadores.saida.repositorio.entidade.EntidadeCliente;

public interface EncontrarClientePorIdPortaDeSaida {
	
	EntidadeCliente encontrar(String email);
	
}
