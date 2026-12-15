package com.vinicius.tcc.rest.aplicacao.nucleo.casodeusoregradenegocio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.vinicius.tcc.rest.adaptadores.entrada.controlador.requisicao.RequisicaoDeCliente;
import com.vinicius.tcc.rest.aplicacao.portas.entrada.AtualizarClientePortaDeEntrada;
import com.vinicius.tcc.rest.aplicacao.portas.entrada.EncontrarClientePorEmailPortaDeEntrada;
import com.vinicius.tcc.rest.aplicacao.portas.entrada.EncontrarClientePorIdPortaDeEntrada;
import com.vinicius.tcc.rest.aplicacao.portas.saida.AtualizarClientePortaDeSaida;
import com.vinicius.tcc.rest.infraestrutura.errosdaapi.ExcecaoGenerica;
import com.vinicius.tcc.rest.infraestrutura.seguranca.URLsEHeaders;

import jakarta.servlet.http.HttpServletRequest;

public class AtualizarClienteCasoDeUsoRegraDeNegocio implements AtualizarClientePortaDeEntrada{
	
	private final EncontrarClientePorIdPortaDeEntrada encontrarClientePorIdPortaDeEntrada;
	
	private final AtualizarClientePortaDeSaida atualizarClientePortaDeSaida;
	
	@Autowired
	private EncontrarClientePorEmailPortaDeEntrada encontrarClientePorEmailPortaDeEntrada;
	
	@Value("${api.security.token.secret}")
	private String secret;
	
	private final URLsEHeaders urlEHeaders;
	
	public AtualizarClienteCasoDeUsoRegraDeNegocio(EncontrarClientePorIdPortaDeEntrada encontrarClientePorIdPortaDeEntrada, AtualizarClientePortaDeSaida atualizarClientePortaDeSaida, URLsEHeaders urlEHeaders) {
		this.encontrarClientePorIdPortaDeEntrada = encontrarClientePorIdPortaDeEntrada;
		this.atualizarClientePortaDeSaida = atualizarClientePortaDeSaida;
		this.urlEHeaders = urlEHeaders;
	}
	
	@Override
	public ResponseEntity<Void> atualizarCliente(String email, RequisicaoDeCliente requisicaoDeCliente, HttpServletRequest request) {
		
		urlEHeaders.conferirURLseHeaders(request);
		
		var authHeader = request.getHeader("Authorization");
		var token = authHeader.replace("Bearer ", "");
		Algorithm algorithm = Algorithm.HMAC256(secret);
		var userEmail= JWT.require(algorithm)
				.withIssuer("restful-api-security")
				.build()
				.verify(token)
				.getSubject();
		
		var response = encontrarClientePorIdPortaDeEntrada.encontrarClientePorIdRetornandoCliente(userEmail, request);
		if(response == null) {
			throw new ExcecaoGenerica();
		}
		
		if(userEmail.equals(response.getEmail())) {
			
			if(requisicaoDeCliente.getEmail() != null) {
				var clienteJaExiste = encontrarClientePorEmailPortaDeEntrada.loadUserByUsername(requisicaoDeCliente.getEmail());
				
				if(clienteJaExiste != null) {
					throw new ExcecaoGenerica();
				}
				response.setEmail(requisicaoDeCliente.getEmail());
			}
			
			if(requisicaoDeCliente.getNome()!=null) {
				response.setNome(requisicaoDeCliente.getNome());
			}
			if(requisicaoDeCliente.getSenha()!=null) {
				String encryptedPassword = new BCryptPasswordEncoder().encode(requisicaoDeCliente.getSenha());
				response.setSenha(encryptedPassword);
			}
			if(requisicaoDeCliente.getCelular()!=null) {
				response.setCelular(requisicaoDeCliente.getCelular());
			}
			atualizarClientePortaDeSaida.atualizar(response);
			return ResponseEntity.noContent().build();
		}
		throw new ExcecaoGenerica();
	}
	
}
