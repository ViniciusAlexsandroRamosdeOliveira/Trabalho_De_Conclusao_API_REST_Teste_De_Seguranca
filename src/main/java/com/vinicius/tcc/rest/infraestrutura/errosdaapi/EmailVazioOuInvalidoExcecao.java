package com.vinicius.tcc.rest.infraestrutura.errosdaapi;

public class EmailVazioOuInvalidoExcecao extends RuntimeException{
	
	private static final long serialVersionUID = 1L;

	public EmailVazioOuInvalidoExcecao() {
		super("Nenhum Email Digitado Ou Quantidade De Caracteres Invalido");
	}
	
}
