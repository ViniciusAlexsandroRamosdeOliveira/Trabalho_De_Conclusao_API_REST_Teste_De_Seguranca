package com.vinicius.tcc.rest.adaptadores.entrada.controlador.mapear;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.vinicius.tcc.rest.adaptadores.entrada.controlador.requisicao.RequisicaoDeCliente;
import com.vinicius.tcc.rest.adaptadores.entrada.controlador.resposta.RespostaCliente;
import com.vinicius.tcc.rest.aplicacao.nucleo.dominio.Cliente;

@Mapper(componentModel = "spring")
public interface MapearCliente {
	
	@Mapping(target = "id", ignore = true)
	@Mapping(target = "papel", ignore = true)
	Cliente paraCliente(RequisicaoDeCliente requisicaoDeCliente);
	
	RespostaCliente paraRespostaCliente(Cliente cliente);
}
