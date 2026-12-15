package com.vinicius.tcc.rest.adaptadores.entrada.controlador;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vinicius.tcc.rest.infraestrutura.seguranca.URLsEHeaders;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class PaginaDeBoasVindas {
	
	@Autowired
	private URLsEHeaders urlEHeaders;
	
	@GetMapping(value = "/")
	public String getPaginaDeBoasVindas() {
		return "Seja Bem-Vindo";
	}
	
	@GetMapping(value="sejaBemVindo")
	public String getSejaBemVindo() {
		return "voce conseguiu chegar aqui!";
	}
	
	@GetMapping(value = "robots.txt")
	public String getRobots(HttpServletRequest request) {
		
		urlEHeaders.conferirURLseHeaders(request);
		
		return "Enviar as informacoes";
	}
	
	@GetMapping(value = "sitemap.xml")
	public String postRobots(HttpServletRequest request) {
		
		urlEHeaders.conferirURLseHeaders(request);
		
		return "Enviar as informacoes";
	}
	
}
