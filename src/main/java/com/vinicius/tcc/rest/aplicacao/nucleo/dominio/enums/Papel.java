package com.vinicius.tcc.rest.aplicacao.nucleo.dominio.enums;

public enum Papel {
	
	ADMINISTRADOR("Administrador"),
	USUARIO("Usuario");
	
	private final String papelDoUsuario;
	
	Papel(String papelDoUsuario){
		this.papelDoUsuario = papelDoUsuario;
	}
	
	public String getPapel() {
		return papelDoUsuario;
	}
	
}
