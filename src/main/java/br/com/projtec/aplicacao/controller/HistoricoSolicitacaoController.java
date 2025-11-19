package br.com.projtec.aplicacao.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.projtec.aplicacao.DTO.HistoricoDeSolicitacaoDTO;
import br.com.projtec.aplicacao.entity.HistoricoDeSolicitacao;
import br.com.projtec.aplicacao.service.HistoricoSolicitacaoService;

@RestController
@RequestMapping(value = "/historico")
public class HistoricoSolicitacaoController {

	@Autowired
	private HistoricoSolicitacaoService historicoSolicitacaoService;

	@CrossOrigin(origins = "*")
	@GetMapping
	public List<HistoricoDeSolicitacaoDTO> findAll() {
		return historicoSolicitacaoService.findAll().stream().map(historicoDeSolicitacao -> new HistoricoDeSolicitacaoDTO(historicoDeSolicitacao)).collect(Collectors.toList());
	}
	
	@CrossOrigin(origins = "*")
	@GetMapping(path = { "/{id}" })
	public ResponseEntity<?> findById(@PathVariable Long id) {
		List<HistoricoDeSolicitacao> list = historicoSolicitacaoService.findById(id);
		return ResponseEntity.ok().body(list.stream().map(historicoDeSolicitacao -> new HistoricoDeSolicitacaoDTO(historicoDeSolicitacao)).collect(Collectors.toList()));
	}
	
	@CrossOrigin(origins = "*")
	@GetMapping(path = { "/maquina/{id}" })
	public ResponseEntity<?> findMaquina(@PathVariable Long id) {
		System.out.println("ENTREISDSD");
		List<HistoricoDeSolicitacao> list = historicoSolicitacaoService.findByMaquina(id);
		return ResponseEntity.ok().body(list.stream().map(historicoDeSolicitacao -> new HistoricoDeSolicitacaoDTO(historicoDeSolicitacao)).collect(Collectors.toList()));
	}

}
