package com.vinicius.tcc.rest.aplicacao.nucleo.casodeusoregradenegocio;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.vinicius.tcc.rest.aplicacao.portas.entrada.DeletarClientePorIdPortaDeEntrada;
import com.vinicius.tcc.rest.aplicacao.portas.entrada.EncontrarClientePorIdPortaDeEntrada;
import com.vinicius.tcc.rest.aplicacao.portas.saida.DeletarClientePorIdPortaDeSaida;
import com.vinicius.tcc.rest.infraestrutura.errosdaapi.ExcecaoGenerica;
import com.vinicius.tcc.rest.infraestrutura.seguranca.URLsEHeaders;

import jakarta.servlet.http.HttpServletRequest;

public class DeletarClientePorIdCasoDeUsoRegreDeNegocio implements DeletarClientePorIdPortaDeEntrada{
	
	@Value("${api.security.token.secret}")
	private String secret;
	
	private final EncontrarClientePorIdPortaDeEntrada encontrarClientePorIdPortaDeEntrada;
	
	private final DeletarClientePorIdPortaDeSaida deletarClientePorIdPortaDeSaida;
	
	private final URLsEHeaders urlEHeaders;
	
	public DeletarClientePorIdCasoDeUsoRegreDeNegocio(EncontrarClientePorIdPortaDeEntrada encontrarClientePorIdPortaDeEntrada, DeletarClientePorIdPortaDeSaida deletarClientePorIdPortaDeSaida, URLsEHeaders urlEHeaders) {
		this.encontrarClientePorIdPortaDeEntrada = encontrarClientePorIdPortaDeEntrada;
		this.deletarClientePorIdPortaDeSaida = deletarClientePorIdPortaDeSaida;
		this.urlEHeaders = urlEHeaders;
	}
	
	@Override
	public ResponseEntity<Void> deletar(String email, HttpServletRequest request) {
		
		urlEHeaders.conferirURLseHeaders(request);
		
		var authHeader = request.getHeader("Authorization");
		
		if(authHeader == null) throw new ExcecaoGenerica();
		
		var token = authHeader.replace("Bearer ", "");
		Algorithm algorithm = Algorithm.HMAC256(secret);
		var userEmail= JWT.require(algorithm)
				.withIssuer("restful-api-security")
				.build()
				.verify(token)
				.getSubject();
		
		
		var response = encontrarClientePorIdPortaDeEntrada.encontrarClientePorId(userEmail, request);
		
		if(response.getBody().getEmail().equals(request.getUserPrincipal().getName())) {
			deletarClientePorIdPortaDeSaida.deletar(userEmail);
			return ResponseEntity.noContent().build();
		}
		throw new ExcecaoGenerica();
	}
	
}
