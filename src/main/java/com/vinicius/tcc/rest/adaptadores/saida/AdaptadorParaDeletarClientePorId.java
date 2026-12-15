package com.vinicius.tcc.rest.adaptadores.saida;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.vinicius.tcc.rest.adaptadores.saida.repositorio.RepositorioDeCliente;
import com.vinicius.tcc.rest.aplicacao.portas.saida.DeletarClientePorIdPortaDeSaida;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

@Component
@Transactional
public class AdaptadorParaDeletarClientePorId implements DeletarClientePorIdPortaDeSaida{
	
	@Autowired
	private RepositorioDeCliente repositorioDeCliente;
	
	@PersistenceContext
	private EntityManager em;

	@Override
	public void deletar(String email) {
		
		repositorioDeCliente.deleteByEmail(email);
	}	
	
}
