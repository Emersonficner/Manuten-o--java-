package br.com.projtec.aplicacao.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.projtec.aplicacao.DTO.DadosDTO;
import br.com.projtec.aplicacao.entity.SolicitacaoDeManutencao;
import br.com.projtec.aplicacao.repository.SolicitacaoDeManutencaoRepository;
import br.com.projtec.enums.EtapaAtemdimentoEnum;
import br.com.projtec.enums.IndSimNaoEnum;
import br.com.projtec.enums.TipoManutencaoEnum;

@Service
public class DadosService {
	@Autowired
	SolicitacaoDeManutencaoRepository solicitacaoDeManutencaoRepository;

	@Autowired
	private MaquinaService maquinaService;
	
	public List<SolicitacaoDeManutencao> solicitacaoAtrasada() {
		return solicitacaoDeManutencaoRepository.solicitacaoAtrasado(IndSimNaoEnum.NAO);
	}
	
	public List<SolicitacaoDeManutencao> solicitacaoEmAtendimento() {
		return solicitacaoDeManutencaoRepository.solicitacaoEmAtendimento(IndSimNaoEnum.NAO ,EtapaAtemdimentoEnum.EM_ATEMDIMENTO);
	}

	public DadosDTO listaSolicitacao() {
		Map<TipoManutencaoEnum, Map<Integer, Integer>> contagemPorTipoEMes = new HashMap<>();
		List<SolicitacaoDeManutencao> list = solicitacaoDeManutencaoRepository.buscaDados(IndSimNaoEnum.NAO);
		Map<String, Long> dadosMaquinas = maquinaService.contarMaquinasPorSetor();
		Long totalMaquinas = dadosMaquinas.get("totalMaquinas");
		Long maquinasEmManutencao = dadosMaquinas.get("maquinasEmManutencao");
		System.out.println("Total de máquinas: " + totalMaquinas);
		System.out.println("Máquinas em manutenção: " + maquinasEmManutencao);
		
	//	geradorManutencaoPreventiva.run();

		for (SolicitacaoDeManutencao solicitacaoDeManutencao : list) {
			TipoManutencaoEnum tipoManutencao = solicitacaoDeManutencao.getTipoManutencao();
			int mes = solicitacaoDeManutencao.getDthEmissao().getMonthValue();

			Map<Integer, Integer> contagemPorMes = contagemPorTipoEMes.getOrDefault(tipoManutencao, new HashMap<>());
			contagemPorMes.put(mes, contagemPorMes.getOrDefault(mes, 0) + 1);
			contagemPorTipoEMes.put(tipoManutencao, contagemPorMes);
		}

		DadosDTO dadosDTO = new DadosDTO();
		for (Map.Entry<TipoManutencaoEnum, Map<Integer, Integer>> entry : contagemPorTipoEMes.entrySet()) {
			TipoManutencaoEnum tipoManutencao = entry.getKey();
			Map<Integer, Integer> contagemPorMes = entry.getValue();

			for (Map.Entry<Integer, Integer> mesEntry : contagemPorMes.entrySet()) {
				int mes = mesEntry.getKey();
				int contagem = mesEntry.getValue();

				switch (tipoManutencao) {
				case ELETRICA:
					System.out.println("Eletrica - Mês: " + mes + " - Contagem: " + contagem);
					if (mes == 1) {
						dadosDTO.setEletricaJaneiro(contagem);
					}
					if (mes == 2) {
						dadosDTO.setEletricaFevereiro(contagem);
					}
					if (mes == 3) {
						dadosDTO.setEletricaMarco(contagem);
					}
					if (mes == 4) {
						dadosDTO.setEletricaAbril(contagem);
					}
					if (mes == 5) {
						dadosDTO.setEletricaMaio(contagem);
					}
					if (mes == 6) {
						dadosDTO.setEletricaJunho(contagem);
					}
					if (mes == 7) {
						dadosDTO.setEletricaJulho(contagem);
					}
					if (mes == 8) {
						dadosDTO.setEletricaAgosto(contagem);
					}
					if (mes == 9) {
						dadosDTO.setEletricaSetembro(contagem);
					}
					if (mes == 10) {
						dadosDTO.setEletricaOutubro(contagem);
					}
					if (mes == 11) {
						dadosDTO.setEletricaNovembro(contagem);
					}
					if (mes == 12) {
						dadosDTO.setEletricaDezembro(contagem);
					}

					break;
				case ELETRONICA:
					System.out.println("Eletrônica - Mês: " + mes + " - Contagem: " + contagem);
					if (mes == 1) {
						dadosDTO.setEletronicaJaneiro(contagem);
					}
					if (mes == 2) {
						dadosDTO.setEletronicaFevereiro(contagem);
					}
					if (mes == 3) {
						dadosDTO.setEletronicaMarco(contagem);
					}
					if (mes == 4) {
						dadosDTO.setEletronicaAbril(contagem);
					}
					if (mes == 5) {
						dadosDTO.setEletronicaMaio(contagem);
					}
					if (mes == 6) {
						dadosDTO.setEletronicaJunho(contagem);
					}
					if (mes == 7) {
						dadosDTO.setEletronicaJulho(contagem);
					}
					if (mes == 8) {
						dadosDTO.setEletronicaAgosto(contagem);
					}
					if (mes == 9) {
						dadosDTO.setEletronicaSetembro(contagem);
					}
					if (mes == 10) {
						dadosDTO.setEletronicaOutubro(contagem);
					}
					if (mes == 11) {
						dadosDTO.setEletronicaNovembro(contagem);
					}
					if (mes == 12) {
						dadosDTO.setEletronicaDezembro(contagem);
					}

					break;
				case HIDRAULICA:
					System.out.println("Hidráulica - Mês: " + mes + " - Contagem: " + contagem);
					if (mes == 1) {
						dadosDTO.setHidraulicaJaneiro(contagem);
					}
					if (mes == 2) {
						dadosDTO.setHidraulicaFevereiro(contagem);
					}
					if (mes == 3) {
						dadosDTO.setHidraulicaMarco(contagem);
					}
					if (mes == 4) {
						dadosDTO.setHidraulicaAbril(contagem);
					}
					if (mes == 5) {
						dadosDTO.setHidraulicaMaio(contagem);
					}
					if (mes == 6) {
						dadosDTO.setHidraulicaJunho(contagem);
					}
					if (mes == 7) {
						dadosDTO.setHidraulicaJulho(contagem);
					}
					if (mes == 8) {
						dadosDTO.setHidraulicaAgosto(contagem);
					}
					if (mes == 9) {
						dadosDTO.setHidraulicaSetembro(contagem);
					}
					if (mes == 10) {
						dadosDTO.setHidraulicaOutubro(contagem);
					}
					if (mes == 11) {
						dadosDTO.setHidraulicaNovembro(contagem);
					}
					if (mes == 12) {
						dadosDTO.setHidraulicaDezembro(contagem);
					}

					break;
				case MECANICA:
					System.out.println("Mecânica - Mês: " + mes + " - Contagem: " + contagem);
					if (mes == 1) {
						dadosDTO.setMecanicaJaneiro(contagem);
					}
					if (mes == 2) {
						dadosDTO.setMecanicaFevereiro(contagem);
					}
					if (mes == 3) {
						dadosDTO.setMecanicaMarco(contagem);
					}
					if (mes == 4) {
						dadosDTO.setMecanicaAbril(contagem);
					}
					if (mes == 5) {
						dadosDTO.setMecanicaMaio(contagem);
					}
					if (mes == 6) {
						dadosDTO.setMecanicaJunho(contagem);
					}
					if (mes == 7) {
						dadosDTO.setMecanicaJulho(contagem);
					}
					if (mes == 8) {
						dadosDTO.setMecanicaAgosto(contagem);
					}
					if (mes == 9) {
						dadosDTO.setMecanicaSetembro(contagem);
					}
					if (mes == 10) {
						dadosDTO.setMecanicaOutubro(contagem);
					}
					if (mes == 11) {
						dadosDTO.setMecanicaNovembro(contagem);
					}
					if (mes == 12) {
						dadosDTO.setMecanicaDezembro(contagem);
					}

					break;
				case SERRALHEIRO:
					System.out.println("Serralheiro - Mês: " + mes + " - Contagem: " + contagem);
					if (mes == 1) {
						dadosDTO.setSerralheiroJaneiro(contagem);
					}
					if (mes == 2) {
						dadosDTO.setSerralheiroFevereiro(contagem);
					}
					if (mes == 3) {
						dadosDTO.setSerralheiroMarco(contagem);
					}
					if (mes == 4) {
						dadosDTO.setSerralheiroAbril(contagem);
					}
					if (mes == 5) {
						dadosDTO.setSerralheiroMaio(contagem);
					}
					if (mes == 6) {
						dadosDTO.setSerralheiroJunho(contagem);
					}
					if (mes == 7) {
						dadosDTO.setSerralheiroJulho(contagem);
					}
					if (mes == 8) {
						dadosDTO.setSerralheiroAgosto(contagem);
					}
					if (mes == 9) {
						dadosDTO.setSerralheiroSetembro(contagem);
					}
					if (mes == 10) {
						dadosDTO.setSerralheiroOutubro(contagem);
					}
					if (mes == 11) {
						dadosDTO.setSerralheiroNovembro(contagem);
					}
					if (mes == 12) {
						dadosDTO.setSerralheiroDezembro(contagem);
					}

					break;
				}
			}
		}
		dadosDTO.setSolicitacaoEmAbertaEletrica(solicitacaoDeManutencaoRepository
				.contarSolicitacoesEmAbertoPorTipoManutencao(IndSimNaoEnum.NAO, TipoManutencaoEnum.ELETRICA));
		dadosDTO.setSolicitacaoEmAbertaEletronica(solicitacaoDeManutencaoRepository
				.contarSolicitacoesEmAbertoPorTipoManutencao(IndSimNaoEnum.NAO, TipoManutencaoEnum.ELETRONICA));
		dadosDTO.setSolicitacaoEmAbertaHidraulica(solicitacaoDeManutencaoRepository
				.contarSolicitacoesEmAbertoPorTipoManutencao(IndSimNaoEnum.NAO, TipoManutencaoEnum.HIDRAULICA));
		dadosDTO.setSolicitacaoEmAbertaMecanica(solicitacaoDeManutencaoRepository
				.contarSolicitacoesEmAbertoPorTipoManutencao(IndSimNaoEnum.NAO, TipoManutencaoEnum.MECANICA));
		dadosDTO.setSolicitacaoEmAbertaSerralheria(solicitacaoDeManutencaoRepository
				.contarSolicitacoesEmAbertoPorTipoManutencao(IndSimNaoEnum.NAO, TipoManutencaoEnum.SERRALHEIRO));

		dadosDTO.setTotalAberturaChamado(solicitacaoDeManutencaoRepository
				.contarSolicitacoesEmAbertoPorEtapa(IndSimNaoEnum.NAO, EtapaAtemdimentoEnum.ABERTURA_CHAMADO));
		dadosDTO.setTotalAguardandoAtendimento(solicitacaoDeManutencaoRepository
				.contarSolicitacoesEmAbertoPorEtapa(IndSimNaoEnum.NAO, EtapaAtemdimentoEnum.AGUARDANDO_ATEMDIMENTO));
		dadosDTO.setTotalAtendimentoConcluido(solicitacaoDeManutencaoRepository
				.contarSolicitacoesEmAbertoPorEtapa(IndSimNaoEnum.NAO, EtapaAtemdimentoEnum.ATEMDIMENTO_COMCLUIDO));
		dadosDTO.setTotalAtribuicao(solicitacaoDeManutencaoRepository
				.contarSolicitacoesEmAbertoPorEtapa(IndSimNaoEnum.NAO, EtapaAtemdimentoEnum.ATRIBUIÇAO));
		dadosDTO.setTotalEmAtendimento(solicitacaoDeManutencaoRepository
				.contarSolicitacoesEmAbertoPorEtapa(IndSimNaoEnum.NAO, EtapaAtemdimentoEnum.EM_ATEMDIMENTO));
		dadosDTO.setTotalAguardandoTeste(solicitacaoDeManutencaoRepository.contarSolicitacoesEmAbertoPorEtapa(
				IndSimNaoEnum.NAO, EtapaAtemdimentoEnum.MANUTENÇAO_REALIZADA_AGUARDANDO_TESTE));
		dadosDTO.setTotalPriorizacaoDistribuicao(solicitacaoDeManutencaoRepository
				.contarSolicitacoesEmAbertoPorEtapa(IndSimNaoEnum.NAO, EtapaAtemdimentoEnum.PRIORIZAÇAO_DISTRIBUIÇAO));
		dadosDTO.setTotalTranferenciaOutaArea(solicitacaoDeManutencaoRepository
				.contarSolicitacoesEmAbertoPorEtapa(IndSimNaoEnum.NAO, EtapaAtemdimentoEnum.TRANFERENCIA_OUTRA_AREA));
		dadosDTO.setSolicitacaoFinalizadasNoMes(finalizadasNoMes());
		dadosDTO.setSolicitacaoEmAberta(emAbeta());
		dadosDTO.setTotalMaquinas(totalMaquinas);
		dadosDTO.setMaquinasEmManutencao(maquinasEmManutencao);
		return dadosDTO;
	}

	public Long emAbeta() {
		return solicitacaoDeManutencaoRepository.contarSolicitacoesEmAberto(IndSimNaoEnum.NAO);
	}

	public Long finalizadasNoMes() {
		LocalDate initial = LocalDate.now();
		LocalDate start = initial.withDayOfMonth(1);
		LocalDateTime dt = start.atTime(00, 00, 45);
		return solicitacaoDeManutencaoRepository.contarOrdensFinalizadasNoMes(IndSimNaoEnum.NAO, dt);
	}
}
