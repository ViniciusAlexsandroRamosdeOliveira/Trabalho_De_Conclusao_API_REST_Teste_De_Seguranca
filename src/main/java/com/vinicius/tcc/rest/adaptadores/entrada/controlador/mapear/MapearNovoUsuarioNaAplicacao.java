package com.vinicius.tcc.rest.adaptadores.entrada.controlador.mapear;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.vinicius.tcc.rest.adaptadores.entrada.controlador.requisicao.CriandoNovoUsuarioNaAplicacao;
import com.vinicius.tcc.rest.adaptadores.entrada.controlador.requisicao.NovoUsuarioSemRole;
import com.vinicius.tcc.rest.aplicacao.nucleo.dominio.Cliente;

@Mapper(componentModel = "spring")
public interface MapearNovoUsuarioNaAplicacao {
	
	@Mapping(target = "id", ignore = true)
	@Mapping(source = "papelDoUsuario", target = "papel")
	Cliente transformarNovoUsuarioESalvarSuasInformacoes(CriandoNovoUsuarioNaAplicacao criandoNovoUsuarioNaAplicacao);
	
	@Mapping(target = "papelDoUsuario", ignore = true)
	CriandoNovoUsuarioNaAplicacao transformarNovoUsuarioSemRoleNaRolePadraoUsuario(NovoUsuarioSemRole novoUsuarioSemRole);
	
}
