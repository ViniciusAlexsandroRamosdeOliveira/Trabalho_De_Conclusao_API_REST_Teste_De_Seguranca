package com.vinicius.tcc.rest.aplicacao.nucleo.casodeusoregradenegocio;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.vinicius.tcc.rest.adaptadores.entrada.controlador.mapear.MapearNovoUsuarioNaAplicacao;
import com.vinicius.tcc.rest.adaptadores.entrada.controlador.requisicao.NovoUsuarioSemRole;
import com.vinicius.tcc.rest.adaptadores.entrada.controlador.requisicao.enums.PapelDoUsuarioCriandoNovoUsuarioNaAplicacao;
import com.vinicius.tcc.rest.aplicacao.portas.entrada.EncontrarClientePorEmailPortaDeEntrada;
import com.vinicius.tcc.rest.aplicacao.portas.entrada.InserirClientePortaDeEntrada;
import com.vinicius.tcc.rest.aplicacao.portas.entrada.RegistrarClienteNaAplicacaoPortaDeEntrada;
import com.vinicius.tcc.rest.infraestrutura.errosdaapi.ExcecaoGenerica;
import com.vinicius.tcc.rest.infraestrutura.seguranca.URLsEHeaders;

import jakarta.servlet.http.HttpServletRequest;

public class RegistrarClienteNaAplicacaoCasoDeUsoRegraDeNegocio implements RegistrarClienteNaAplicacaoPortaDeEntrada{
	
	@Autowired
	private EncontrarClientePorEmailPortaDeEntrada encontrarClientePorEmailPortaDeEntrada;	
	
	@Autowired
	private MapearNovoUsuarioNaAplicacao mapearNovoUsuarioNaAplicacao;
	
	@Autowired
	private InserirClientePortaDeEntrada inserirClientePortaDeEntrada;
	
	private final URLsEHeaders urlEHeaders;

	public RegistrarClienteNaAplicacaoCasoDeUsoRegraDeNegocio(URLsEHeaders urlEHeaders) {
		this.urlEHeaders = urlEHeaders;
	}
	
	@Override
	public ResponseEntity<Void> registrarClienteNaAplicacao(NovoUsuarioSemRole novoUsuarioSemRole, HttpServletRequest request){
		
		urlEHeaders.conferirURLseHeaders(request);
		
		
		if(novoUsuarioSemRole.getNome() == null || novoUsuarioSemRole.getNome().length() < 1 || novoUsuarioSemRole.getNome().length() > 100) throw new ExcecaoGenerica();;
		if(novoUsuarioSemRole.getEmail() == null || novoUsuarioSemRole.getEmail().length() <= 10 || novoUsuarioSemRole.getEmail().length() > 50) throw new ExcecaoGenerica();;
		if(novoUsuarioSemRole.getCelular() == null || novoUsuarioSemRole.getCelular().length() < 9 || novoUsuarioSemRole.getCelular().length() > 20) throw new ExcecaoGenerica();;
		if(novoUsuarioSemRole.getSenha() == null || novoUsuarioSemRole.getSenha().length() < 10 || novoUsuarioSemRole.getSenha().length() > 50) throw new ExcecaoGenerica(); 
		
		var clienteJaExiste = encontrarClientePorEmailPortaDeEntrada.loadUserByUsername(novoUsuarioSemRole.getEmail());
		
		if(clienteJaExiste != null || StringUtils.isBlank(novoUsuarioSemRole.getEmail())) {
			throw new ExcecaoGenerica();
		}
		
		String encryptedPassword = new BCryptPasswordEncoder().encode(novoUsuarioSemRole.getSenha());
		
		novoUsuarioSemRole.setSenha(encryptedPassword);
		
		var cliente = mapearNovoUsuarioNaAplicacao.transformarNovoUsuarioSemRoleNaRolePadraoUsuario(novoUsuarioSemRole);
		
		cliente.setPapelDoUsuario(PapelDoUsuarioCriandoNovoUsuarioNaAplicacao.USUARIO);
		
		var clienteASerSalvo = mapearNovoUsuarioNaAplicacao.transformarNovoUsuarioESalvarSuasInformacoes(cliente);
		
		inserirClientePortaDeEntrada.inserir(clienteASerSalvo);
		
		return ResponseEntity.ok().build();
		
	}
	
}
