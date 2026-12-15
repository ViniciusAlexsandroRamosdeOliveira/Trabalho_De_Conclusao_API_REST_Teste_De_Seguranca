package com.vinicius.tcc.rest.aplicacao.nucleo.casodeusoregradenegocio;

import com.vinicius.tcc.rest.aplicacao.nucleo.dominio.Cliente;
import com.vinicius.tcc.rest.aplicacao.portas.entrada.InserirClientePortaDeEntrada;
import com.vinicius.tcc.rest.aplicacao.portas.saida.InserirClientePortaDeSaida;

public class InserirClienteCasoDeUsoRegraDeNegocio implements InserirClientePortaDeEntrada{
	
	private final InserirClientePortaDeSaida inserirClientePortaDeSaida;
	
	public InserirClienteCasoDeUsoRegraDeNegocio(InserirClientePortaDeSaida inserirClientePortaDeSaida) {
		this.inserirClientePortaDeSaida = inserirClientePortaDeSaida;
	}
	
	@Override
	public void inserir(Cliente cliente) {
		inserirClientePortaDeSaida.inserir(cliente);
	}
	
}
