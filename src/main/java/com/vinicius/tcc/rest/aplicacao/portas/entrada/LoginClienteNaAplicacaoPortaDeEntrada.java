package com.vinicius.tcc.rest.aplicacao.portas.entrada;

import org.springframework.http.ResponseEntity;

import com.vinicius.tcc.rest.adaptadores.entrada.controlador.requisicao.AutenticacaoDTO;
import com.vinicius.tcc.rest.adaptadores.entrada.controlador.requisicao.RespostaLoginDTO;

import jakarta.servlet.http.HttpServletRequest;

public interface LoginClienteNaAplicacaoPortaDeEntrada {
	
	public ResponseEntity<RespostaLoginDTO> loginClienteNaAplicacao(AutenticacaoDTO autenticacaoDTO, HttpServletRequest request);
	
}
