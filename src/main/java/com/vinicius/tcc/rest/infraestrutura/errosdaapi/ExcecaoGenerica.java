package com.vinicius.tcc.rest.infraestrutura.errosdaapi;

public class ExcecaoGenerica extends RuntimeException{
	
	private static final long serialVersionUID = 1L;

	public ExcecaoGenerica() {
		super("Excecao Generica: ", null, true, false);
	}
	
}
