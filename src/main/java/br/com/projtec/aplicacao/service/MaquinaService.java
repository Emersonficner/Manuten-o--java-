package br.com.projtec.aplicacao.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.projtec.aplicacao.entity.Maquina;
import br.com.projtec.aplicacao.entity.Setor;
import br.com.projtec.aplicacao.entity.Usuario;
import br.com.projtec.aplicacao.repository.MaquinaRepository;
import br.com.projtec.enums.CargoEnum;
import br.com.projtec.enums.IndSimNaoEnum;
import br.com.projtec.enums.StatusMaquina;

@Service
public class MaquinaService {
	@Autowired
	MaquinaRepository maquinaRepository;

	public Map<String, Long> contarMaquinasPorSetor() {
		Map<String, Long> dadosMaquinas = maquinaRepository.contarMaquinasPorSetor(IndSimNaoEnum.NAO,
				StatusMaquina.EM_MANUTENCAO);
		return dadosMaquinas;
	}

	public List<Maquina> maquinaPorSetor(Usuario usuario, Setor setor) {
		if (usuario.getCargo() == CargoEnum.LIDER_SETOR) {
			return maquinaRepository.maquinaPorSetor(setor, IndSimNaoEnum.NAO, StatusMaquina.EM_MANUTENCAO);
		} else {
			return maquinaRepository.listaMaquinaAtivo(IndSimNaoEnum.NAO, StatusMaquina.EM_MANUTENCAO);
		}
	}
	
	public List<Maquina> maquinaPorSetor() {
			return maquinaRepository.maquinaPorSetor(IndSimNaoEnum.NAO);
	}

	public Maquina findById(Long id) {
		Optional<Maquina> obj = maquinaRepository.findById(id);
		return obj.get();
	}

	public Maquina novo(Maquina maquina) {
		maquina.setStatus(StatusMaquina.EM_FUMCIONAMENTO);
		maquina.setIndExcluido(IndSimNaoEnum.NAO);
		return maquinaRepository.save(maquina);
	}

	public Maquina update(Maquina maquina, Long id) {
		maquina.setId(id);
		maquina.setIndExcluido(IndSimNaoEnum.NAO);
		return maquinaRepository.save(maquina);
	}

	public void delete(Long id) {
		Optional<Maquina> obj = maquinaRepository.findById(id);
		obj.get().setIndExcluido(IndSimNaoEnum.SIM);
		maquinaRepository.save(obj.get());
	}

}
