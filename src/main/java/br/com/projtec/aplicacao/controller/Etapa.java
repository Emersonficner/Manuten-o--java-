package br.com.projtec.aplicacao.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.projtec.aplicacao.entity.SolicitacaoDeManutencao;
import br.com.projtec.aplicacao.service.DadosService;

@RestController
@RequestMapping(value = "/etapa")
public class Etapa {
	
	@Autowired
	private DadosService dadosService;
	@CrossOrigin(origins = "*")
	@GetMapping(value = "/atrasado")
	public ResponseEntity<?> atrasado() {
		List<SolicitacaoDeManutencao> list = dadosService.solicitacaoAtrasada();
		return (ResponseEntity<?>) list;
	}

}
