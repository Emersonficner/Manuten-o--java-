package br.com.projtec.aplicacao.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.projtec.aplicacao.entity.GrupoUsuario;
import br.com.projtec.aplicacao.repository.GrupoUsuarioRepository;
import br.com.projtec.enums.IndSimNaoEnum;

@Service
public class GrupoUsuarioService {

	@Autowired
	GrupoUsuarioRepository grupoUsuarioRepository;

	public List<GrupoUsuario> findAll() {
		return grupoUsuarioRepository.listaGrupoAtivo(IndSimNaoEnum.NAO);
	}
	
	public GrupoUsuario findById(Long nroIntGrupo) {
		Optional<GrupoUsuario> obj = grupoUsuarioRepository.findById(nroIntGrupo);
		return obj.get();
	}

	
	public GrupoUsuario novo(GrupoUsuario grupo) {
		return grupoUsuarioRepository.save(grupo);
	}
	public boolean existeAssociacao(Long grupoId, Long usuarioId) {
	    return grupoUsuarioRepository.existsByGrupoIdAndUsuarioId(grupoId, usuarioId);
	}
	public GrupoUsuario update(GrupoUsuario grupo, Long id) {
		grupo.setNroIntGrupoUsuario(id);
	
		return grupoUsuarioRepository.save(grupo);
	}

	public void delete(Long id) {
		Optional<GrupoUsuario> obj = grupoUsuarioRepository.findById(id);
		grupoUsuarioRepository.save(obj.get());
	}

}
