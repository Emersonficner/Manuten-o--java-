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
import br.com.projtec.aplicacao.entity.Usuario;
import br.com.projtec.aplicacao.service.UsuarioService;

@RestController
@RequestMapping(value = "/usuario")
public class UsuarioController {

	@Autowired
	private UsuarioService usuarioService;

	@CrossOrigin(origins = "*")
	@GetMapping
	public List<UsuarioDTO> findAll() {
		return usuarioService.findAll().stream().map(usuario -> new UsuarioDTO(usuario)).collect(Collectors.toList());
	}

	@CrossOrigin(origins = "*")
	@GetMapping(value = "/atribuicao")
	public List<UsuarioDTO> listaSolicitacoesPorGrupos(Principal principal) {
		Usuario user = buscaUsuario(principal);
		return usuarioService.usuarioManutendor(user.getGrupos(), user).stream().map(usuario -> new UsuarioDTO(usuario))
				.collect(Collectors.toList());
	}

	@CrossOrigin(origins = "*")
	@GetMapping(path = { "/{id}" })
	public UsuarioDTO findById(@PathVariable Long id) {
		Usuario usuario = usuarioService.findById(id);
		UsuarioDTO usuarioDTO = new UsuarioDTO(usuario);
		return usuarioDTO;
	}

	@CrossOrigin(origins = "*")
	@PostMapping
	public ResponseEntity<Usuario> novo(@RequestBody Usuario usuario) {
		usuario = usuarioService.novo(usuario);
		URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{nroIntUsuario}")
				.buildAndExpand(usuario.getNroIntUsuario()).toUri();
		return ResponseEntity.created(uri).body(usuario);
	}

	@CrossOrigin(origins = "*")
	@RequestMapping(value = "/{id}", method = RequestMethod.PUT)
	public ResponseEntity<Usuario> update(@RequestBody Usuario usuario, @PathVariable Long id) {
		usuario = usuarioService.update(usuario, id);
		return ResponseEntity.noContent().build();
	}

	@CrossOrigin(origins = "*")
	@DeleteMapping(value = { "/{id}" })
	public ResponseEntity<?> delete(@PathVariable Long id) {
		usuarioService.delete(id);
		return ResponseEntity.noContent().build();
	}

	private Usuario buscaUsuario(Principal principal) {
		usuarioService.findAll().stream().map(usuario -> new UsuarioDTO(usuario)).collect(Collectors.toList());
		Usuario user = usuarioService.findByUsuario(principal.getName());
		System.out.print(user);
		return user;
	}

}
