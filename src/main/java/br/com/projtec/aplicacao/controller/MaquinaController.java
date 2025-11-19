package br.com.projtec.aplicacao.controller;

import java.net.URI;
import java.security.Principal;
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
import br.com.projtec.aplicacao.entity.Maquina;
import br.com.projtec.aplicacao.entity.Usuario;
import br.com.projtec.aplicacao.service.MaquinaService;
import br.com.projtec.aplicacao.service.UsuarioService;

@RestController
@RequestMapping(value = "/maquina")
public class MaquinaController {

	@Autowired
	private MaquinaService maquinaService;
	
	@Autowired
	private UsuarioService usuarioService;

	@CrossOrigin(origins = "*")
	@GetMapping
	public ResponseEntity<List<Maquina>> listaSolicitacoesPorGrupos() {
		List<Maquina> list = maquinaService.maquinaPorSetor();
		return ResponseEntity.ok().body(list);
	}
	
	@CrossOrigin(origins = "*")
	@GetMapping(value = "/setor")
	public ResponseEntity<List<Maquina>> listaSolicitacoesPorSetor(Principal principal) {
		Usuario user = buscaUsuario(principal);
		List<Maquina> list = maquinaService.maquinaPorSetor(user, user.getSetor());
		return ResponseEntity.ok().body(list);
	}

	@CrossOrigin(origins = "*")
	@GetMapping(path = { "/{id}" })
	public ResponseEntity<?> findById(@PathVariable Long id) {
		Maquina list = maquinaService.findById(id);
		return ResponseEntity.ok().body(list);
	}

	@CrossOrigin(origins = "*")
	@PostMapping
	public ResponseEntity<Maquina> novo(@RequestBody Maquina maquina) {
		maquina = maquinaService.novo(maquina);
		URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(maquina.getId())
				.toUri();
		return ResponseEntity.created(uri).body(maquina);
	}

	@CrossOrigin
	@RequestMapping(value = "/{id}", method = RequestMethod.PUT)
	public ResponseEntity<Maquina> update(@RequestBody Maquina maquina, @PathVariable Long id) {
		maquina = maquinaService.update(maquina, id);
		return ResponseEntity.noContent().build();
	}

	@CrossOrigin
	@DeleteMapping(value = { "/{id}" })
	public ResponseEntity<?> delete(@PathVariable Long id) {
		maquinaService.delete(id);
		return ResponseEntity.noContent().build();
	}

	private Usuario buscaUsuario(Principal principal) {
		usuarioService.findAll().stream().map(usuario -> new UsuarioDTO(usuario)).collect(Collectors.toList());
		Usuario user = usuarioService.findByUsuario(principal.getName());
		return user;
	}
}
