package com.vinicius.tcc.rest.aplicacao.portas.entrada;

import org.springframework.http.ResponseEntity;

import jakarta.servlet.http.HttpServletRequest;

public interface DeletarClientePorIdPortaDeEntrada {
	
	ResponseEntity<Void> deletar(String email, HttpServletRequest request);
	
}
