package com.vinicius.tcc.rest.infraestrutura.seguranca;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Component;

import com.vinicius.tcc.rest.infraestrutura.errosdaapi.ExcecaoGenerica;

import jakarta.servlet.http.HttpServletRequest;

@Component
public class URLsEHeaders {
	
	private static final Set<String> ENTRADAS_NAO_VALIDAS = new HashSet<String>(Arrays.asList("system-property", "AND '1'='1", "OR '1'='1", "%20AND%20", "%20OR%20", "+AND+", "+OR+", " AND ", " OR ", ".."));
	
	List<String> classesList = new ArrayList<String>();
	
	public void conferirURLseHeaders(HttpServletRequest request){
		
		conferirURLs(request);
		
		conferirHeaders(request);
		
	}
	
	private void conferirURLs(HttpServletRequest request){
		
		if (request.getQueryString() == null) return;
		
		for (String entradaNaoValida : ENTRADAS_NAO_VALIDAS) {
			if (request.getQueryString().contains(entradaNaoValida)) {
				throw new ExcecaoGenerica();
			}
		}
		return;
	}
	
	private void conferirHeaders(HttpServletRequest request){
	
		Enumeration<String> headerNames = request.getHeaderNames();

		if (headerNames != null) {
			while (headerNames.hasMoreElements()) {
				String header = request.getHeader(headerNames.nextElement());
				for (String entradaNaoValidada : ENTRADAS_NAO_VALIDAS) {
					if(header.contains(entradaNaoValidada)) {
						throw new ExcecaoGenerica();
					}
				}
			}
		}		
		return;
	}
	
}
