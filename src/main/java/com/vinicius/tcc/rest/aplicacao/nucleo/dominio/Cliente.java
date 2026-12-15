package com.vinicius.tcc.rest.aplicacao.nucleo.dominio;

import com.vinicius.tcc.rest.aplicacao.nucleo.dominio.enums.Papel;

public class Cliente {
		
		private Long id;
		private String nome;
		private String email;
		private String celular;
		private String senha;
		private Papel papel;
		
		public Cliente() {
		}

		public Cliente(Long id, String nome, String email, String celular, String senha, Papel papel) {
			super();
			this.id = id;
			this.nome = nome;
			this.email = email;
			this.celular = celular;
			this.senha = senha;
			this.papel = papel;
		}
		
		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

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

		public Papel getPapel() {
			return papel;
		}

		public void setPapel(Papel papel) {
			this.papel = papel;
		}
			
}