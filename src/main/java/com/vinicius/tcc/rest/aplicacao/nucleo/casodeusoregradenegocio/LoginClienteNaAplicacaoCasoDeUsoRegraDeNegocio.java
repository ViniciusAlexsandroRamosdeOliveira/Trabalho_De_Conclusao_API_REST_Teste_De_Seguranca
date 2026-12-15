package com.vinicius.tcc.rest.aplicacao.nucleo.casodeusoregradenegocio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

import com.vinicius.tcc.rest.adaptadores.entrada.controlador.requisicao.AutenticacaoDTO;
import com.vinicius.tcc.rest.adaptadores.entrada.controlador.requisicao.RespostaLoginDTO;
import com.vinicius.tcc.rest.adaptadores.saida.repositorio.entidade.EntidadeCliente;
import com.vinicius.tcc.rest.aplicacao.portas.entrada.LoginClienteNaAplicacaoPortaDeEntrada;
import com.vinicius.tcc.rest.infraestrutura.errosdaapi.ExcecaoGenerica;
import com.vinicius.tcc.rest.infraestrutura.seguranca.TokenService;
import com.vinicius.tcc.rest.infraestrutura.seguranca.URLsEHeaders;

import jakarta.servlet.http.HttpServletRequest;

public class LoginClienteNaAplicacaoCasoDeUsoRegraDeNegocio implements LoginClienteNaAplicacaoPortaDeEntrada{

	@Autowired
	private AuthenticationManager authenticationManager;

	@Autowired
	private TokenService tokenService;
	
	private final URLsEHeaders urlEHeaders;

	public LoginClienteNaAplicacaoCasoDeUsoRegraDeNegocio(URLsEHeaders urlEHeaders) {
		this.urlEHeaders = urlEHeaders;
	}

	@Override
	public ResponseEntity<RespostaLoginDTO> loginClienteNaAplicacao(AutenticacaoDTO autenticacaoDTO, HttpServletRequest request) {
		
		urlEHeaders.conferirURLseHeaders(request);
		
		if(autenticacaoDTO.email() == null || autenticacaoDTO.email().length() <= 10 || autenticacaoDTO.email().length() > 50) throw new ExcecaoGenerica();
		if(autenticacaoDTO.senha() == null || autenticacaoDTO.senha().length() < 10 || autenticacaoDTO.senha().length() > 50) throw new ExcecaoGenerica(); 
		
		var usernamePasswordAuthenticationToken = new UsernamePasswordAuthenticationToken(autenticacaoDTO.email(), autenticacaoDTO.senha());

		var autenticacao = this.authenticationManager.authenticate(usernamePasswordAuthenticationToken);

		var token = tokenService.gerarToken((EntidadeCliente)autenticacao.getPrincipal());

		return ResponseEntity.ok(new RespostaLoginDTO(token));
	}

}
