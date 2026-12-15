package com.vinicius.tcc.rest.adaptadores.entrada.controlador;

import java.time.Duration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vinicius.tcc.rest.adaptadores.entrada.controlador.requisicao.AutenticacaoDTO;
import com.vinicius.tcc.rest.adaptadores.entrada.controlador.requisicao.NovoUsuarioSemRole;
import com.vinicius.tcc.rest.adaptadores.entrada.controlador.requisicao.RespostaLoginDTO;
import com.vinicius.tcc.rest.aplicacao.portas.entrada.LoginClienteNaAplicacaoPortaDeEntrada;
import com.vinicius.tcc.rest.aplicacao.portas.entrada.RegistrarClienteNaAplicacaoPortaDeEntrada;

import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.Bucket;
import io.github.bucket4j.Refill;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

@RestController
@RequestMapping("autenticacao")
public class ControladorDeAutenticacoes {
	
	private final Bucket bucket;
		
    public ControladorDeAutenticacoes() {
        Bandwidth limit = Bandwidth.classic(100, Refill.greedy(100, Duration.ofMinutes(1)));
        this.bucket = Bucket.builder()
            .addLimit(limit)
            .build();
    }
	
	@Autowired
	private  RegistrarClienteNaAplicacaoPortaDeEntrada registrarClienteNaAplicacaoPortaDeEntrada;

	@Autowired
	private LoginClienteNaAplicacaoPortaDeEntrada loginClienteNaAplicacaoPortaDeEntrada;

	@GetMapping(value = "/bemvindo")
	public String getPaginaDeBoasVindas() {
			return "Seja Bem-Vindo";
	}

	@PostMapping("/login")
	public ResponseEntity<RespostaLoginDTO> login(@RequestBody @Valid AutenticacaoDTO autenticacaoDTO, HttpServletRequest request) {
			return loginClienteNaAplicacaoPortaDeEntrada.loginClienteNaAplicacao(autenticacaoDTO, request);
	}

	@PostMapping("/registrar")
	public ResponseEntity<Void> registra(@RequestBody @Valid NovoUsuarioSemRole novoUsuarioSemRole, HttpServletRequest request) {
			return registrarClienteNaAplicacaoPortaDeEntrada.registrarClienteNaAplicacao(novoUsuarioSemRole, request);
	}

}
