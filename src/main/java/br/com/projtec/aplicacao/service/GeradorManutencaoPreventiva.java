package br.com.projtec.aplicacao.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.TimerTask;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.projtec.aplicacao.entity.Maquina;
import br.com.projtec.aplicacao.entity.SolicitacaoDeManutencao;
import br.com.projtec.aplicacao.entity.Usuario;
import br.com.projtec.enums.PrioridadeEnum;
import br.com.projtec.enums.TipoManutencaoEnum;

@Service
public class GeradorManutencaoPreventiva extends TimerTask {

	@Autowired
	private SolicitacaoDeManutencaoService solicitacaoDeManutencaoService;

	@Autowired
	private MaquinaService maquinaService;

	@Autowired
	private UsuarioService usuarioService;

	public GeradorManutencaoPreventiva() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public void run() {
		System.out.println("Executando tarefa de geração de manutenção preventivaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa...");

		
		LocalDateTime dataAtual = LocalDateTime.now();
		Usuario usuario = usuarioService.findById(1l);

		List<Maquina> list = maquinaService.maquinaPorSetor();

		for (Maquina maquina : list) {
			if (verificarEExecutarManutencao(maquina, dataAtual, usuario, TipoManutencaoEnum.ELETRICA,
					maquina.getNumDiasManutPrevEletrica())) {
				maquina.setNumDiasManutPrevEletrica(dataAtual.plusYears(1));
				maquinaService.update(maquina, maquina.getId());
			}
			if (verificarEExecutarManutencao(maquina, dataAtual, usuario, TipoManutencaoEnum.MECANICA,
					maquina.getNumDiasManutPrevMecanica())) {
				maquina.setNumDiasManutPrevMecanica(dataAtual.plusYears(1));
				maquinaService.update(maquina, maquina.getId());
			}
		}
	}

	private boolean verificarEExecutarManutencao(Maquina maquina, LocalDateTime dataAtual, Usuario usuario,
			TipoManutencaoEnum tipoManutencao, LocalDateTime localDateTime) {

		if (dataAtual.isAfter(localDateTime) || dataAtual.isEqual(localDateTime)) {
			SolicitacaoDeManutencao novaManutencao = new SolicitacaoDeManutencao();
			novaManutencao.setMaquina(maquina);
			novaManutencao.setDthEmissao(dataAtual);
			novaManutencao.setSetor(maquina.getSetor());
			LocalDateTime dataFutura = dataAtual.plusDays(10);
			novaManutencao.setDthEntregaSolicitada(dataFutura);
			novaManutencao.setPrioridade(PrioridadeEnum.MEDIA);
			novaManutencao.setTipoManutencao(tipoManutencao);
			novaManutencao.setObservacao("Manutenção preventiva " + tipoManutencao
					+ " gerada automaticamente para a máquina: " + maquina.getNome());
			novaManutencao.setUsuario(usuario);
			novaManutencao.setUsuarioAtual(usuario);

			solicitacaoDeManutencaoService.novoSistema(novaManutencao);
			return true;
		}
		return false;
	}

}
