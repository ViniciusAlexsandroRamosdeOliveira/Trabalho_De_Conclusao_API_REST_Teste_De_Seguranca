package com.vinicius.tcc.rest.infraestrutura.errosdaapi;

public class SenhaVaziaOuInvalida extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public SenhaVaziaOuInvalida() {
		super("Nenhuma Senha Foi Digitada Ou Quantidade De Caracteres Invalido");
	}
	
}
