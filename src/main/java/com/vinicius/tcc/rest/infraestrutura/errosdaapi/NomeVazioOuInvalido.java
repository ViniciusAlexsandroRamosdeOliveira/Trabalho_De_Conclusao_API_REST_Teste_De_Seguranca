package com.vinicius.tcc.rest.infraestrutura.errosdaapi;

public class NomeVazioOuInvalido extends RuntimeException {
	
	private static final long serialVersionUID = 1L;

	public NomeVazioOuInvalido() {
		super("Nenhum Nome Foi Digitado Ou Quantidade De Caracteres Invalido");
	}
	
}
