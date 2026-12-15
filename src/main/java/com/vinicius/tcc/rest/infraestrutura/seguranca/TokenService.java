package com.vinicius.tcc.rest.infraestrutura.seguranca;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.vinicius.tcc.rest.adaptadores.saida.repositorio.entidade.EntidadeCliente;

@Service
public class TokenService {
	
	@Value("${api.security.token.secret}")
	private String secret;
	
	public String gerarToken(EntidadeCliente entidadeCliente) {
		try {
			Algorithm algorithm = Algorithm.HMAC256(secret);
			String token = JWT.create()
					.withIssuer("restful-api-security")
					.withSubject(entidadeCliente.getEmail())
					.withExpiresAt(gerarDataDeExpiracao())
					.sign(algorithm);
			return token;
		} catch (JWTCreationException exception) {
			throw new RuntimeException("Erro ao gerar Token JWT", exception);
		}
	}
	
	public String validarToken(String token) {
		try {
			Algorithm algorithm = Algorithm.HMAC256(secret);
			return JWT.require(algorithm)
					.withIssuer("restful-api-security")
					.build()
					.verify(token)
					.getSubject();
					
		} catch (JWTVerificationException exception) {
			return "";
		}
	}
	
	private Instant gerarDataDeExpiracao() {
		return LocalDateTime.now().plusMinutes(30).toInstant(ZoneOffset.of("-03:00"));
	}
	
}
