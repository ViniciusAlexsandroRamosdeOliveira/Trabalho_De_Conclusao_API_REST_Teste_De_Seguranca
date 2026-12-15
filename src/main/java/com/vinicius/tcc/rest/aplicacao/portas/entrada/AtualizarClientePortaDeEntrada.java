package com.vinicius.tcc.rest.aplicacao.portas.entrada;

import org.springframework.http.ResponseEntity;

import com.vinicius.tcc.rest.adaptadores.entrada.controlador.requisicao.RequisicaoDeCliente;

import jakarta.servlet.http.HttpServletRequest;

public interface AtualizarClientePortaDeEntrada {
	
	ResponseEntity<Void> atualizarCliente(String email, RequisicaoDeCliente requisicaoDeCliente, HttpServletRequest request);
	
}
