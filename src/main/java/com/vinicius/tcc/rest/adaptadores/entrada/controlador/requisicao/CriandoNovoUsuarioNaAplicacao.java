package com.vinicius.tcc.rest.adaptadores.entrada.controlador.requisicao;

import com.vinicius.tcc.rest.adaptadores.entrada.controlador.requisicao.enums.PapelDoUsuarioCriandoNovoUsuarioNaAplicacao;

public class CriandoNovoUsuarioNaAplicacao {
	
	private String nome;
	private String email;
	private String celular;
	private String senha;
	private PapelDoUsuarioCriandoNovoUsuarioNaAplicacao papelDoUsuario;

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getCelular() {
		return celular;
	}

	public void setCelular(String celular) {
		this.celular = celular;
	}

	public String getSenha() {
		return senha;
	}

	public void setSenha(String senha) {
		this.senha = senha;
	}

	public PapelDoUsuarioCriandoNovoUsuarioNaAplicacao getPapelDoUsuario() {
		return papelDoUsuario;
	}

	public void setPapelDoUsuario(PapelDoUsuarioCriandoNovoUsuarioNaAplicacao papelDoUsuario) {
		this.papelDoUsuario = papelDoUsuario;
	}
	
}
