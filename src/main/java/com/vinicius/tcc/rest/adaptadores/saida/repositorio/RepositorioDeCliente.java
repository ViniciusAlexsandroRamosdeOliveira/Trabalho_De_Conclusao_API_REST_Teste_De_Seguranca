package com.vinicius.tcc.rest.adaptadores.saida.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vinicius.tcc.rest.adaptadores.saida.repositorio.entidade.EntidadeCliente;

@Repository
public interface RepositorioDeCliente extends JpaRepository<EntidadeCliente, Long>{
	
	EntidadeCliente findByEmail(String email);

	void deleteByEmail(String email);
	
}