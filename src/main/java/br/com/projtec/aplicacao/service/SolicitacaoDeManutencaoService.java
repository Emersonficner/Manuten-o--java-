package br.com.projtec.aplicacao.service;

import java.time.LocalDateTime;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.projtec.aplicacao.entity.Grupo;
import br.com.projtec.aplicacao.entity.GrupoUsuario;
import br.com.projtec.aplicacao.entity.Maquina;
import br.com.projtec.aplicacao.entity.SolicitacaoDeManutencao;
import br.com.projtec.aplicacao.entity.Usuario;
import br.com.projtec.aplicacao.repository.SolicitacaoDeManutencaoRepository;
import br.com.projtec.enums.CargoEnum;
import br.com.projtec.enums.EtapaAtemdimentoEnum;
import br.com.projtec.enums.IndSimNaoEnum;
import br.com.projtec.enums.StatusMaquina;

@Service
public class SolicitacaoDeManutencaoService {

	@Autowired
	SolicitacaoDeManutencaoRepository solicitacaoDeManutencaoRepository;

	@Autowired
	MaquinaService maquinaService;

	// @Autowired
	// SolicitacaoManutencaoRepository solicitacaoManutencaoRepository;

	@Autowired
	GrupoService grupoService;

//	public List<SolicitacaoDeManutencao> lista(SolicitacaoDeManutencao ed) {
//		return solicitacaoManutencaoRepository.lista(ed);
//	}

	public List<SolicitacaoDeManutencao> findAll() {
		return solicitacaoDeManutencaoRepository.findAll();
	}

//	public List<SolicitacaoDeManutencao> listaPedidoPorCargo(EtapaAtemdimentoEnum[] listaCodEtapas) {
//		return solicitacaoDeManutencaoRepository.findByOrderByprioridadeAscdthEmissaoDesc(listaCodEtapas,
//				IndSimNaoEnum.NAO);
//	}
	public List<SolicitacaoDeManutencao> listaSolicitacoesPorGrupo(List<GrupoUsuario> list, Usuario usuario) {
		List<Grupo> listGrupos = new LinkedList<>();
		for (GrupoUsuario grupoUsuario : list) {
			listGrupos.add(grupoUsuario.getGrupo());
		}
		System.out.println(usuario.getCargo());
		if (usuario.getCargo() == CargoEnum.LIDER_SETOR) {
			return solicitacaoDeManutencaoRepository.listaSolicitacoesPorGrupos(usuario, IndSimNaoEnum.NAO);
		}
		if (usuario.getCargo() == CargoEnum.MANUTENDOR_MECANICO || usuario.getCargo() == CargoEnum.MANUTENDOR_ELETRONICA
				|| usuario.getCargo() == CargoEnum.MANUTENDOR_HIDRAULICO
				|| usuario.getCargo() == CargoEnum.MANUTENDOR_ELETRICA
				|| usuario.getCargo() == CargoEnum.MANUTENDOR_SERRALHEIRO) {
			return solicitacaoDeManutencaoRepository.listaSolicitacoesPorGruposs(usuario, IndSimNaoEnum.NAO);
		} else {
			System.out.println(usuario.getCargo());
			return solicitacaoDeManutencaoRepository.listaSolicitacoesPorGrupo(listGrupos, usuario, IndSimNaoEnum.NAO);
		}
	}

	public SolicitacaoDeManutencao findById(Long id) {
		Optional<SolicitacaoDeManutencao> obj = solicitacaoDeManutencaoRepository.findById(id);
		return obj.get();
	}

	public SolicitacaoDeManutencao novo(Usuario usuario, SolicitacaoDeManutencao solicitacaoDeManutencao) {

		Maquina maquina = maquinaService.findById(solicitacaoDeManutencao.getMaquina().getId());
		maquina.setStatus(StatusMaquina.EM_MANUTENCAO);
		maquinaService.update(maquina, maquina.getId());
		solicitacaoDeManutencao.setUsuario(usuario);
		solicitacaoDeManutencao.setUsuarioAtual(usuario);
		solicitacaoDeManutencao.setSetor(usuario.getSetor());
		solicitacaoDeManutencao.setIndExcluido(IndSimNaoEnum.NAO);
		LocalDateTime agora = LocalDateTime.now();
		solicitacaoDeManutencao.setDthEmissao(agora);
		solicitacaoDeManutencao.setEtapa(EtapaAtemdimentoEnum.ABERTURA_CHAMADO);
		solicitacaoDeManutencao.setDthFim(agora);
		solicitacaoDeManutencao.setGrupo(grupoService.findById(1l));
		return solicitacaoDeManutencaoRepository.save(solicitacaoDeManutencao);
	}
	public SolicitacaoDeManutencao novoSistema(SolicitacaoDeManutencao solicitacaoDeManutencao) {

		Maquina maquina = maquinaService.findById(solicitacaoDeManutencao.getMaquina().getId());
		maquina.setStatus(StatusMaquina.EM_MANUTENCAO);
		maquinaService.update(maquina, maquina.getId());
		solicitacaoDeManutencao.setIndExcluido(IndSimNaoEnum.NAO);
		LocalDateTime agora = LocalDateTime.now();
		solicitacaoDeManutencao.setDthEmissao(agora);
		solicitacaoDeManutencao.setEtapa(EtapaAtemdimentoEnum.ABERTURA_CHAMADO);
		solicitacaoDeManutencao.setDthFim(agora);
		solicitacaoDeManutencao.setGrupo(grupoService.findById(1l));
		return solicitacaoDeManutencaoRepository.save(solicitacaoDeManutencao);
	}
	public SolicitacaoDeManutencao update(SolicitacaoDeManutencao solicitacaoDeManutencao, Long id) {
		if (solicitacaoDeManutencao.getEtapa() == EtapaAtemdimentoEnum.ATEMDIMENTO_COMCLUIDO) {
			Maquina maquina = maquinaService.findById(solicitacaoDeManutencao.getMaquina().getId());
			maquina.setStatus(StatusMaquina.EM_FUMCIONAMENTO);
			maquinaService.update(maquina, maquina.getId());
		}

		solicitacaoDeManutencao.setNroIntSolicitacao(id);
		solicitacaoDeManutencao.setIndExcluido(IndSimNaoEnum.NAO);
		if (solicitacaoDeManutencao.getEtapa() != EtapaAtemdimentoEnum.ATEMDIMENTO_COMCLUIDO) {
			LocalDateTime agora = LocalDateTime.now();
			solicitacaoDeManutencao.setDthFim(agora);
		}
		return solicitacaoDeManutencaoRepository.save(solicitacaoDeManutencao);
	}

	public void delete(Long id) {
		Optional<SolicitacaoDeManutencao> obj = solicitacaoDeManutencaoRepository.findById(id);
		obj.get().setIndExcluido(IndSimNaoEnum.SIM);
		solicitacaoDeManutencaoRepository.save(obj.get());
	}

}
