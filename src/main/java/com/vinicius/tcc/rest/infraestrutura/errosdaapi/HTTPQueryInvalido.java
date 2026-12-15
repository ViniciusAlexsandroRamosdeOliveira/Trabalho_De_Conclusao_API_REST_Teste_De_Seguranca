package com.vinicius.tcc.rest.infraestrutura.errosdaapi;

public class HTTPQueryInvalido extends RuntimeException{
	
	private static final long serialVersionUID = 1L;

	public HTTPQueryInvalido() {
		super("A Query do HTTP possui caracteristicas perigosas, a requisicao nao sera aceita");
	}
	
}
