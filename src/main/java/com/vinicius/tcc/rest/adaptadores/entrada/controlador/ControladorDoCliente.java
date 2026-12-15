package com.vinicius.tcc.rest.adaptadores.entrada.controlador;

import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vinicius.tcc.rest.adaptadores.entrada.controlador.requisicao.RequisicaoDeCliente;
import com.vinicius.tcc.rest.adaptadores.entrada.controlador.resposta.RespostaCliente;
import com.vinicius.tcc.rest.aplicacao.portas.entrada.AtualizarClientePortaDeEntrada;
import com.vinicius.tcc.rest.aplicacao.portas.entrada.DeletarClientePorIdPortaDeEntrada;
import com.vinicius.tcc.rest.aplicacao.portas.entrada.EncontrarClientePorIdPortaDeEntrada;
import com.vinicius.tcc.rest.infraestrutura.errosdaapi.ModeloParaErrosDaAPI;

import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.Bucket;
import io.github.bucket4j.Refill;
import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping(value = "/usuarios")
public class ControladorDoCliente {
	
	private final Bucket bucket;

    public ControladorDoCliente() {
        Bandwidth limit = Bandwidth.classic(100, Refill.greedy(100, Duration.ofMinutes(1)));
        this.bucket = Bucket.builder()
            .addLimit(limit)
            .build();
    }
	
	@Autowired
	private EncontrarClientePorIdPortaDeEntrada encontrarClientePorIdPortaDeEntrada;
	
	@Autowired
	private AtualizarClientePortaDeEntrada atualizarClientePortaDeEntrada;
	
	@Autowired
	private DeletarClientePorIdPortaDeEntrada deletarClientePorIdPortaDeEntrada;
	
	@GetMapping(value = "/bemvindo")
	public String getPaginaDeBoasVindas() {
		
		ModeloParaErrosDaAPI modelo = ModeloParaErrosDaAPI.builder().horarioDoErro(LocalDateTime.now()).codigo(79).status("Ola").erros(null).build();
		return modelo.toString();
	}
	
	@GetMapping(value = "/meuperfil")
	public ResponseEntity<RespostaCliente> encontrarPorId(HttpServletRequest request) throws IOException{

		return encontrarClientePorIdPortaDeEntrada.encontrarClientePorId("", request);
	}
	
	@PutMapping(value = "/atualizarperfil")
	public ResponseEntity<Void> atualizar(@RequestBody RequisicaoDeCliente requisicaoDeCliente, HttpServletRequest request){

		return atualizarClientePortaDeEntrada.atualizarCliente("", requisicaoDeCliente, request);

	}
	
	@DeleteMapping(value = "/deletarperfil")
	public ResponseEntity<Void> deletar(HttpServletRequest request){
		
		return deletarClientePorIdPortaDeEntrada.deletar("", request);
	}
	
}
