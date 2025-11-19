package br.com.projtec.aplicacao.controller;

import java.security.Principal;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.projtec.aplicacao.DTO.DadosDTO;
import br.com.projtec.aplicacao.DTO.SolicitacaoDTO;
import br.com.projtec.aplicacao.entity.SolicitacaoDeManutencao;
import br.com.projtec.aplicacao.service.DadosService;
import br.com.projtec.aplicacao.service.GeradorManutencaoPreventiva;

@RestController
@RequestMapping(value = "/dados")
public class DadosController {

	@Autowired
	private DadosService dadosService;

	@Autowired
	private GeradorManutencaoPreventiva geradorManutencaoPreventiva;

	@CrossOrigin(origins = "*")
	@GetMapping(value = "/atrasado")
	public ResponseEntity<?> atrasado() {
		List<SolicitacaoDeManutencao> list = dadosService.solicitacaoAtrasada();
		return ResponseEntity.ok()
				.body(list.stream().map(solicitacaoDeManutencao -> new SolicitacaoDTO(solicitacaoDeManutencao))
						.collect(Collectors.toList()));
	}

	@CrossOrigin(origins = "*")
	@GetMapping(value = "/atendimento")
	public ResponseEntity<?> usuario() {
		List<SolicitacaoDeManutencao> list = dadosService.solicitacaoEmAtendimento();
		return ResponseEntity.ok()
				.body(list.stream().map(solicitacaoDeManutencao -> new SolicitacaoDTO(solicitacaoDeManutencao))
						.collect(Collectors.toList()));
	}

	@CrossOrigin(origins = "*")
	@GetMapping
	public ResponseEntity<DadosDTO> listaSolicitacao(Principal principal) {
		geradorManutencaoPreventiva.run();
		return ResponseEntity.ok().body(dadosService.listaSolicitacao());
	}
}
