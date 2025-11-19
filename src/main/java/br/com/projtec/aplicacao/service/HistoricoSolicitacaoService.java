package br.com.projtec.aplicacao.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.projtec.aplicacao.entity.HistoricoDeSolicitacao;
import br.com.projtec.aplicacao.repository.HistoricoSolicitacaoRepository;

@Service
public class HistoricoSolicitacaoService {

	@Autowired
	HistoricoSolicitacaoRepository historicoSolicitacaoRepository;

	public List<HistoricoDeSolicitacao> findAll() {
		return historicoSolicitacaoRepository.findAll();
	}
	
	public  List<HistoricoDeSolicitacao> findById(Long id) {
		System.out.println(id);
		List<HistoricoDeSolicitacao> obj = historicoSolicitacaoRepository.buscaHistoricoPorSolicitacao(id);
		return obj;
	}

	public HistoricoDeSolicitacao novo(HistoricoDeSolicitacao historicoDeSolicitacao) {
		return historicoSolicitacaoRepository.save(historicoDeSolicitacao);
	}
	
	public  List<HistoricoDeSolicitacao> findByMaquina(Long id) {
		System.out.println(id);
		List<HistoricoDeSolicitacao> obj = historicoSolicitacaoRepository.buscaHistoricoPorMaquina(id);
		return obj;
	}
}
