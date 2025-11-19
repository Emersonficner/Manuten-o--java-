package br.com.projtec.aplicacao.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.projtec.aplicacao.entity.Setor;
import br.com.projtec.aplicacao.repository.SetorRepository;
import br.com.projtec.enums.IndSimNaoEnum;

@Service
public class SetorService {
	@Autowired
	SetorRepository setorRepository;

	public List<Setor> findAll() {
		return setorRepository.listaSetorAtivo(IndSimNaoEnum.NAO);
	}

	public Setor findById(Long id) {
		Optional<Setor> obj = setorRepository.findById(id);
		return obj.get();
	}

	public Setor novo(Setor setor) {
		setor.setIndExcluido(IndSimNaoEnum.NAO);
		return setorRepository.save(setor);
	}

	public Setor update(Setor setor, Long id) {
		setor.setIndExcluido(IndSimNaoEnum.NAO);
		setor.setId(id);
		return setorRepository.save(setor);
	}

	public void delete(Long id) {
		Optional<Setor> obj = setorRepository.findById(id);
		obj.get().setIndExcluido(IndSimNaoEnum.SIM);
		setorRepository.save(obj.get());
	}

}
