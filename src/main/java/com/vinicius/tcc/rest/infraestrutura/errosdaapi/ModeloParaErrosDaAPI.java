package com.vinicius.tcc.rest.infraestrutura.errosdaapi;

import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;

public record ModeloParaErrosDaAPI<T> (
		
		@JsonFormat(pattern = "dd-MM-yyyy HH:mm:ss")
		LocalDateTime horarioDoErro,
		
		Integer codigo,
		
		String status,
		
		List<String> erros
		
		) {
	
	public static <T> ModeloParaErrosDaAPIBuilder<T> builder() {
 		return new ModeloParaErrosDaAPIBuilder<T>();
 	}
	
	public static class ModeloParaErrosDaAPIBuilder<T> {
		
		@JsonFormat(pattern = "dd-MM-yyyy HH:mm:ss")
		LocalDateTime horarioDoErro;
	
		Integer codigo;
	
		String status;
	
		List<String> erros;
		
		private ModeloParaErrosDaAPIBuilder() {}
	
		public ModeloParaErrosDaAPIBuilder<T> horarioDoErro(LocalDateTime horarioDoErro) {
			this.horarioDoErro = horarioDoErro;
			return this;
		}
			
		public ModeloParaErrosDaAPIBuilder<T> codigo(Integer codigo) {
			this.codigo = codigo;
			return this;
		}
		
		public ModeloParaErrosDaAPIBuilder<T> status(String status) {
			this.status = status;
			return this;
		}
			
		public ModeloParaErrosDaAPIBuilder<T> erros(List<String> erros) {
			this.erros = erros;
			return this;
		}
		
		@java.lang.Override public String toString() {
			return "ModeloParaErrosDaAPI (horarioDoErro = " + horarioDoErro + ", codigo = " + codigo + ", status = " + status + ", erros = " + erros + ")";
		}	
		
		public ModeloParaErrosDaAPI<?> build() {
			return new ModeloParaErrosDaAPI(horarioDoErro, codigo, status, erros);
		}
	}
}

