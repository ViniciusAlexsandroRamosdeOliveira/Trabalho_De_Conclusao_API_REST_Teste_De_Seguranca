package com.vinicius.tcc.rest.infraestrutura.errosdaapi;

public class CelularVazioOuInvalido extends RuntimeException{

	private static final long serialVersionUID = 1L;
	
	public CelularVazioOuInvalido() {
		super("Nenhum Celular Digitado Ou Quantidade De Caracteres Invalido");
	}
	
}
