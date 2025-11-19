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

import br.com.projtec.aplicacao.entity.Setor;
import br.com.projtec.aplicacao.service.SetorService;

@RestController
@RequestMapping(value = "/setor")
public class SetorController {

	@Autowired
	private SetorService setorService;

	@CrossOrigin(origins = "*")
	@GetMapping
	public ResponseEntity<List<Setor>> findAll() {
		List<Setor> list = setorService.findAll();
		return ResponseEntity.ok().body(list);
	}

	@CrossOrigin(origins = "*")
	@GetMapping(path = { "/{id}" })
	public ResponseEntity<?> findById(@PathVariable Long id) {
		Setor list = setorService.findById(id);
		return ResponseEntity.ok().body(list);
	}

	@CrossOrigin(origins = "*")
	@PostMapping
	public ResponseEntity<Setor> novo(@RequestBody Setor setor) {
		setor = setorService.novo(setor);
		URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(setor.getId()).toUri();
		return ResponseEntity.created(uri).body(setor);
	}

	@CrossOrigin(origins = "*")
	@RequestMapping(value = "/{id}", method = RequestMethod.PUT)
	public ResponseEntity<Setor> update(@RequestBody Setor setor, @PathVariable Long id) {
		setor = setorService.update(setor, id);
		return ResponseEntity.noContent().build();
	}

	@CrossOrigin(origins = "*")
	@DeleteMapping(value = { "/{id}" })
	public ResponseEntity<?> delete(@PathVariable Long id) {
		setorService.delete(id);
		return ResponseEntity.noContent().build();
	}
}
