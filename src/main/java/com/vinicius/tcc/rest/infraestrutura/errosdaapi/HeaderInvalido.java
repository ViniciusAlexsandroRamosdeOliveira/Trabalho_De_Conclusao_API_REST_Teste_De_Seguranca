package com.vinicius.tcc.rest.infraestrutura.errosdaapi;

public class HeaderInvalido extends RuntimeException{
	
	private static final long serialVersionUID = 1L;

	public HeaderInvalido() {
		super("O Header possui caracteristicas perigosas, a requisicao nao sera aceita");
	}
	
}
