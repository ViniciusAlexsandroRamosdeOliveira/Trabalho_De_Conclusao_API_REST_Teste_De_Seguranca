package com.vinicius.tcc.rest.infraestrutura.seguranca;

import java.io.IOException;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.vinicius.tcc.rest.aplicacao.portas.saida.EncontrarClientePorEmailPortaDeSaida;
import com.vinicius.tcc.rest.infraestrutura.errosdaapi.ExcecaoGenerica;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class SecurityFilter extends OncePerRequestFilter{
	
	@Autowired
	TokenService tokenService;
	
	@Autowired
	EncontrarClientePorEmailPortaDeSaida encontrarClientePorEmailPortaDeSaida;
	
	@Autowired
	private URLsEHeaders urlsEHeaders;
	
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
		
		urlsEHeaders.conferirURLseHeaders(request);
		
		var token = this.recuperarToken(request);
		
		if(token != null) {
			var login = tokenService.validarToken(token);
			
			if(StringUtils.isBlank(login)) throw new ExcecaoGenerica(); 
			
			UserDetails userDetails = encontrarClientePorEmailPortaDeSaida.encontrar(login);
			
			if(StringUtils.isBlank(userDetails.getUsername())) throw new ExcecaoGenerica(); 
			if(StringUtils.isBlank(userDetails.getPassword())) throw new ExcecaoGenerica(); 
			
			var authentication = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
			SecurityContextHolder.getContext().setAuthentication(authentication);
		}
		filterChain.doFilter(request, response);
	}
	
	private String recuperarToken(HttpServletRequest request) {
		var authHeader = request.getHeader("Authorization");
		if(authHeader == null) {
			return null;
		}
		return authHeader.replace("Bearer ", "");
	}
	
}
