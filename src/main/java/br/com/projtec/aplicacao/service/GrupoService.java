package br.com.projtec.aplicacao.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.projtec.aplicacao.entity.Grupo;
import br.com.projtec.aplicacao.repository.GrupoRepository;
import br.com.projtec.enums.IndSimNaoEnum;

@Service
public class GrupoService {

	@Autowired
	GrupoRepository grupoRepository;

	public List<Grupo> findAll() {
		return grupoRepository.listaGrupoAtivo(IndSimNaoEnum.NAO);
	}
	
	public Grupo findById(Long nroIntGrupo) {
		Optional<Grupo> obj = grupoRepository.findById(nroIntGrupo);
		return obj.get();
	}

	public Grupo novo(Grupo grupo) {
		grupo.setIndExcluido(IndSimNaoEnum.NAO);
		return grupoRepository.save(grupo);
	}

	public Grupo update(Grupo grupo, Long id) {
		grupo.setIndExcluido(IndSimNaoEnum.NAO);
		grupo.setNroIntGrupo(id);
		;
		return grupoRepository.save(grupo);
	}

	public void delete(Long id) {
		Optional<Grupo> obj = grupoRepository.findById(id);
		obj.get().setIndExcluido(IndSimNaoEnum.SIM);
		grupoRepository.save(obj.get());
	}

}
