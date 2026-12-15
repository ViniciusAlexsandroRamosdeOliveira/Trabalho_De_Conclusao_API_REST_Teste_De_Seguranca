package com.vinicius.tcc.rest.adaptadores.saida.repositorio.mapear;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.vinicius.tcc.rest.adaptadores.saida.repositorio.entidade.EntidadeCliente;
import com.vinicius.tcc.rest.aplicacao.nucleo.dominio.Cliente;

@Mapper(componentModel = "spring")
public interface EntidadeClienteMapear {
	
	@Mapping(source = "papel", target = "entidadePapel")
	EntidadeCliente paraEntidadeCliente(Cliente cliente);
	
	@Mapping(source = "entidadePapel", target = "papel")
	Cliente paraCliente(EntidadeCliente entidadeCliente);
	
}
