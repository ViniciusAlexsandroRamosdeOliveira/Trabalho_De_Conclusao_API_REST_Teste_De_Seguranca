package com.vinicius.tcc.rest.adaptadores.saida.repositorio.entidade.enums;

public enum EntidadePapel {
	
	ADMINISTRADOR("Administrador"),
	USUARIO("Usuario");
	
	private final String papelDoUsuario;
	
	EntidadePapel(String papelDoUsuario){
		this.papelDoUsuario = papelDoUsuario;
	}
	
	public String getPapel() {
		return papelDoUsuario;
	}
	
}
