package com.vinicius.tcc.rest.infraestrutura.errosdaapi;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ManipuladorDeExcecoesRest {
	
	@ExceptionHandler({ExcecaoGenerica.class})
	public ResponseEntity<ModeloParaErrosDaAPI> excecaoGenerica(RuntimeException exception){
		exception.getCause();
		ModeloParaErrosDaAPI modeloParaErrosDaAPI = ModeloParaErrosDaAPI
				.builder()
				.horarioDoErro(LocalDateTime.now())
				.codigo(1)
				.status("Excecao Generica")
				.erros(null)
				.build();
		
		return new ResponseEntity<>(modeloParaErrosDaAPI, HttpStatus.BAD_REQUEST);
		
	}
	
}
