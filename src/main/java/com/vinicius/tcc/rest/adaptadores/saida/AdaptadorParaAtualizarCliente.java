package com.vinicius.tcc.rest.adaptadores.saida;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.vinicius.tcc.rest.adaptadores.saida.repositorio.RepositorioDeCliente;
import com.vinicius.tcc.rest.adaptadores.saida.repositorio.mapear.EntidadeClienteMapear;
import com.vinicius.tcc.rest.aplicacao.nucleo.dominio.Cliente;
import com.vinicius.tcc.rest.aplicacao.portas.saida.AtualizarClientePortaDeSaida;

@Component
public class AdaptadorParaAtualizarCliente implements AtualizarClientePortaDeSaida{
	
	@Autowired
	private RepositorioDeCliente repositorioDeCliente;
	
	@Autowired
	private EntidadeClienteMapear entidadeClienteMapear;
	
	@Override
	public void atualizar(Cliente cliente) {
		var entidadeCliente = entidadeClienteMapear.paraEntidadeCliente(cliente);
		repositorioDeCliente.save(entidadeCliente);
		
	}
	
}
