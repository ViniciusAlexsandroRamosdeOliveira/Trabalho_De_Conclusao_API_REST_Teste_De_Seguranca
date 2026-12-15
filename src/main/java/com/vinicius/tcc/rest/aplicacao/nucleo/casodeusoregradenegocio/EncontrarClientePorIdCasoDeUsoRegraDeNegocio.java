package com.vinicius.tcc.rest.aplicacao.nucleo.casodeusoregradenegocio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.vinicius.tcc.rest.adaptadores.entrada.controlador.mapear.MapearCliente;
import com.vinicius.tcc.rest.adaptadores.entrada.controlador.resposta.RespostaCliente;
import com.vinicius.tcc.rest.adaptadores.saida.repositorio.mapear.EntidadeClienteMapear;
import com.vinicius.tcc.rest.aplicacao.nucleo.dominio.Cliente;
import com.vinicius.tcc.rest.aplicacao.portas.entrada.EncontrarClientePorIdPortaDeEntrada;
import com.vinicius.tcc.rest.aplicacao.portas.saida.EncontrarClientePorIdPortaDeSaida;
import com.vinicius.tcc.rest.infraestrutura.errosdaapi.ExcecaoGenerica;
import com.vinicius.tcc.rest.infraestrutura.seguranca.URLsEHeaders;

import jakarta.servlet.http.HttpServletRequest;

public class EncontrarClientePorIdCasoDeUsoRegraDeNegocio implements EncontrarClientePorIdPortaDeEntrada{
	
	@Value("${api.security.token.secret}")
	private String secret;
	
	private final EncontrarClientePorIdPortaDeSaida encontrarClientePorIdPortaDeSaida;
	
	@Autowired
	private MapearCliente mapearCliente;
	
	@Autowired
	private EntidadeClienteMapear mapear;
	
	private final URLsEHeaders urlsEHeaders;
	
	public EncontrarClientePorIdCasoDeUsoRegraDeNegocio(EncontrarClientePorIdPortaDeSaida encontrarClientePorIdPortaDeSaida, URLsEHeaders urlsEHeaders) {
		this.encontrarClientePorIdPortaDeSaida = encontrarClientePorIdPortaDeSaida;
		this.urlsEHeaders = urlsEHeaders;
	}
	
	@Override
	public ResponseEntity<RespostaCliente> encontrarClientePorId(String email, HttpServletRequest request) {
		
		urlsEHeaders.conferirURLseHeaders(request);
		
		var authHeader = request.getHeader("Authorization");
		
		if(authHeader == null) throw new ExcecaoGenerica();
		
		var token = authHeader.replace("Bearer ", "");
		Algorithm algorithm = Algorithm.HMAC256(secret);
		var userEmail= JWT.require(algorithm)
				.withIssuer("restful-api-security")
				.build()
				.verify(token)
				.getSubject();
		
		var entidadeCliente = encontrarClientePorIdPortaDeSaida.encontrar(userEmail);
		
		if (entidadeCliente == null) {
			throw new ExcecaoGenerica();
		}
		var cliente = mapear.paraCliente(entidadeCliente);
		
		if(cliente.getEmail().equals(userEmail)) {
			var respostaDoCliente = mapearCliente.paraRespostaCliente(cliente);
			respostaDoCliente.setSenha("");
			return ResponseEntity.ok().body(respostaDoCliente);
		}
		throw new ExcecaoGenerica();
	}

	@Override
	public Cliente encontrarClientePorIdRetornandoCliente(String email, HttpServletRequest request) {
		var entidadeCliente = encontrarClientePorIdPortaDeSaida.encontrar(email);
		
		if(entidadeCliente == null) {
			throw new ExcecaoGenerica();
		}
		var cliente = mapear.paraCliente(entidadeCliente);
		
		var authHeader = request.getHeader("Authorization");
		var token = authHeader.replace("Bearer ", "");
		Algorithm algorithm = Algorithm.HMAC256(secret);
		var userEmail= JWT.require(algorithm)
				.withIssuer("restful-api-security")
				.build()
				.verify(token)
				.getSubject();
		
		if(cliente.getEmail().equals(userEmail)) {
			return cliente;
		}
		throw new ExcecaoGenerica();
	}
	
}
