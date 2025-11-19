package br.com.projtec.aplicacao.controller;

import java.net.URI;
import java.util.List;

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

import br.com.projtec.aplicacao.DTO.GrupoUsuarioDTO;
import br.com.projtec.aplicacao.entity.Grupo;
import br.com.projtec.aplicacao.entity.GrupoUsuario;
import br.com.projtec.aplicacao.entity.Usuario;
import br.com.projtec.aplicacao.service.GrupoService;
import br.com.projtec.aplicacao.service.GrupoUsuarioService;

@RestController
@RequestMapping(value = "/grupo")
public class GrupoController {

	@Autowired
	private GrupoService grupoService;

	@Autowired
	private GrupoUsuarioService grupoUsuarioService;

	@CrossOrigin(origins = "*")
	@GetMapping
	public ResponseEntity<List<Grupo>> findAll() {
		List<Grupo> list = grupoService.findAll();
		return ResponseEntity.ok().body(list);
	}

	@CrossOrigin(origins = "*")
	@GetMapping(path = { "/{id}" })
	public ResponseEntity<?> findById(@PathVariable Long id) {
		Grupo list = grupoService.findById(id);
		return ResponseEntity.ok().body(list);
	}

	@CrossOrigin(origins = "*")
	@PostMapping
	public ResponseEntity<Grupo> novo(@RequestBody Grupo grupo) {
		grupo = grupoService.novo(grupo);
		URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(grupo.getNroIntGrupo())
				.toUri();
		return ResponseEntity.created(uri).body(grupo);
	}

	@CrossOrigin(origins = "*")
	@RequestMapping(value = "/usuarios", method = RequestMethod.POST)
	public ResponseEntity<Grupo> novo(@RequestBody GrupoUsuarioDTO grupoUsuarioDTO) {
		Grupo grupo = grupoUsuarioDTO.getGrupo();
		List<Usuario> usuarios = grupoUsuarioDTO.getUsuarios();

		String descricao = grupo.getTxtDescricao();
		System.out.println("Grupo: " + descricao);

		for (Usuario dado : usuarios) {
			Long usuarioId = dado.getNroIntUsuario();

			// Verificar se o usuário já está associado ao grupo
			if (!grupoUsuarioService.existeAssociacao(grupo.getNroIntGrupo(), usuarioId)) {
				System.out.println(dado.getUsuario());
				System.out.println(usuarioId);
				System.out.println(dado.getCargo());

				GrupoUsuario grupoUsuario = new GrupoUsuario();
				grupoUsuario.setGrupo(grupo);
				grupoUsuario.setUsuario(dado);
				grupoUsuarioService.novo(grupoUsuario);
			}
		}

		return ResponseEntity.ok().build();
	}

	@CrossOrigin(origins = "*")
	@RequestMapping(value = "/{id}", method = RequestMethod.PUT)
	public ResponseEntity<Grupo> update(@RequestBody Grupo grupo, @PathVariable Long id) {
		grupo = grupoService.update(grupo, id);
		return ResponseEntity.noContent().build();
	}

	@CrossOrigin(origins = "*")
	@DeleteMapping(value = { "/{id}" })
	public ResponseEntity<?> delete(@PathVariable Long id) {
		grupoService.delete(id);
		return ResponseEntity.noContent().build();
	}
}
