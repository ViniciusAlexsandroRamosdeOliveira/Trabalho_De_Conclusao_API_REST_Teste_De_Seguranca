package com.vinicius.tcc.rest.aplicacao.portas.entrada;

import org.springframework.http.ResponseEntity;

import com.vinicius.tcc.rest.adaptadores.entrada.controlador.requisicao.NovoUsuarioSemRole;

import jakarta.servlet.http.HttpServletRequest;

public interface RegistrarClienteNaAplicacaoPortaDeEntrada {
	
	public ResponseEntity<Void> registrarClienteNaAplicacao(NovoUsuarioSemRole novoUsuarioSemRole, HttpServletRequest request);
	
}
