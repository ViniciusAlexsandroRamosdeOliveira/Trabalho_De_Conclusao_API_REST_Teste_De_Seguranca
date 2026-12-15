package com.vinicius.tcc.rest.adaptadores.entrada.controlador.requisicao.enums;

public enum PapelDoUsuarioCriandoNovoUsuarioNaAplicacao {
	
	ADMINISTRADOR("Administrador"),
	USUARIO("Usuario");
	
	private final String papelDoUsuario;
	
	PapelDoUsuarioCriandoNovoUsuarioNaAplicacao(String papelDoUsuario){
		this.papelDoUsuario = papelDoUsuario;
	}
	
	public String getPapel() {
		return papelDoUsuario;
	}
	
}
