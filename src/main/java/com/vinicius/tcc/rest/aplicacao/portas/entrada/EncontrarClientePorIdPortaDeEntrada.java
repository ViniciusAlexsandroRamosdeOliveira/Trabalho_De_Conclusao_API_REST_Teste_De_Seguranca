package com.vinicius.tcc.rest.aplicacao.portas.entrada;

import org.springframework.http.ResponseEntity;

import com.vinicius.tcc.rest.adaptadores.entrada.controlador.resposta.RespostaCliente;
import com.vinicius.tcc.rest.aplicacao.nucleo.dominio.Cliente;

import jakarta.servlet.http.HttpServletRequest;

public interface EncontrarClientePorIdPortaDeEntrada {
	
	ResponseEntity<RespostaCliente> encontrarClientePorId(String email, HttpServletRequest request);
	
	Cliente encontrarClientePorIdRetornandoCliente(String email, HttpServletRequest request);
	
}
