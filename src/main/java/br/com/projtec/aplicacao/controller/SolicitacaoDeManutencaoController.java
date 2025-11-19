package br.com.projtec.aplicacao.controller;

import java.net.URI;
import java.security.Principal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import br.com.projtec.aplicacao.DTO.UsuarioDTO;
import br.com.projtec.aplicacao.entity.HistoricoDeSolicitacao;
import br.com.projtec.aplicacao.entity.SolicitacaoDeManutencao;
import br.com.projtec.aplicacao.entity.Usuario;
import br.com.projtec.aplicacao.service.HistoricoSolicitacaoService;
import br.com.projtec.aplicacao.service.SolicitacaoDeManutencaoService;
import br.com.projtec.aplicacao.service.UsuarioService;
import br.com.projtec.enums.CargoEnum;

@RestController
@RequestMapping(value = "/solicitacaodemanutencao")
public class SolicitacaoDeManutencaoController {

	@Autowired
	private SolicitacaoDeManutencaoService solicitacaoDeManutencaoService;

	@Autowired
	private UsuarioService usuarioService;

	@Autowired
	private HistoricoSolicitacaoService historicoSolicitacaoService;

	@CrossOrigin(origins = "*")
	@GetMapping(value = "/usuario")
	public ResponseEntity<List<SolicitacaoDeManutencao>> listaSolicitacoesPorGrupos(Principal principal) {
		Usuario user = buscaUsuario(principal);
		List<SolicitacaoDeManutencao> list = solicitacaoDeManutencaoService.listaSolicitacoesPorGrupo(user.getGrupos(),
				user);
		return ResponseEntity.ok().body(list);
	}

	@CrossOrigin(origins = "*")
	@GetMapping(path = { "/{id}" })
	public ResponseEntity<?> findById(@PathVariable Long id) {
		SolicitacaoDeManutencao list = solicitacaoDeManutencaoService.findById(id);
		return ResponseEntity.ok().body(list);
	}

	@CrossOrigin(origins = "*")
	@PostMapping
	public ResponseEntity<SolicitacaoDeManutencao> novo(@RequestBody SolicitacaoDeManutencao solicitacaoDeManutencao,
			Principal principal) {
		Usuario usuario = buscaUsuario(principal);
		solicitacaoDeManutencao = solicitacaoDeManutencaoService.novo(usuario, solicitacaoDeManutencao);
		URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{nroIntPedido}")
				.buildAndExpand(solicitacaoDeManutencao.getNroIntSolicitacao()).toUri();
		salvaHistorico(solicitacaoDeManutencao, usuario);
		return ResponseEntity.created(uri).body(solicitacaoDeManutencao);
	}

	@CrossOrigin(origins = "*")
	@RequestMapping(value = "/{id}", method = RequestMethod.PUT)
	public ResponseEntity<SolicitacaoDeManutencao> update(@RequestBody SolicitacaoDeManutencao solicitacaoDeManutencao,@PathVariable Long id, Principal principal) {
		Usuario usuario = buscaUsuario(principal);
		SolicitacaoDeManutencao pedidoAux = solicitacaoDeManutencaoService.findById(solicitacaoDeManutencao.getNroIntSolicitacao());
		if (pedidoAux.getEtapa() != solicitacaoDeManutencao.getEtapa()) {
			salvaHistorico(solicitacaoDeManutencao, usuario);
		}
		if (usuario.getCargo() == CargoEnum.LIDER_MECANICO && usuario.getCargo() == CargoEnum.LIDER_ELETRICA
				&& usuario.getCargo() == CargoEnum.LIDER_ELETRONICA && usuario.getCargo() == CargoEnum.LIDER_HIDRAULICA
				&& usuario.getCargo() == CargoEnum.LIDER_SERRALHERIA) {
			solicitacaoDeManutencao = solicitacaoDeManutencaoService.update(solicitacaoDeManutencao, id);
		} else {
			solicitacaoDeManutencao = solicitacaoDeManutencaoService.update(solicitacaoDeManutencao, id);
			solicitacaoDeManutencao.setUsuarioAtual(usuario);
		}
		return ResponseEntity.noContent().build();
	}

	@CrossOrigin(origins = "*")
	@DeleteMapping(value = { "/{id}" })
	public ResponseEntity<?> delete(@PathVariable Long id) {
		solicitacaoDeManutencaoService.delete(id);
		return ResponseEntity.noContent().build();
	}

	private HistoricoDeSolicitacao salvaHistorico(SolicitacaoDeManutencao solicitacaoDeManutencao, Usuario usuario) {
		LocalDateTime agora = LocalDateTime.now();
		HistoricoDeSolicitacao historicoDeSolicitacao = new HistoricoDeSolicitacao();
		historicoDeSolicitacao.setDthInclusao(agora);
		historicoDeSolicitacao.setEtapa(solicitacaoDeManutencao.getEtapa());
		historicoDeSolicitacao.setMaquina(solicitacaoDeManutencao.getMaquina());
		historicoDeSolicitacao.setNroSolicitacao(solicitacaoDeManutencao);
		historicoDeSolicitacao.setObservacao(solicitacaoDeManutencao.getObservacao());
		historicoDeSolicitacao.setSetor(solicitacaoDeManutencao.getSetor());
		historicoDeSolicitacao.setUsuario(usuario);
		historicoSolicitacaoService.novo(historicoDeSolicitacao);
		return historicoDeSolicitacao;
	}

	private Usuario buscaUsuario(Principal principal) {
		usuarioService.findAll().stream().map(usuario -> new UsuarioDTO(usuario)).collect(Collectors.toList());
		Usuario user = usuarioService.findByUsuario(principal.getName());
		return user;
	}

}
