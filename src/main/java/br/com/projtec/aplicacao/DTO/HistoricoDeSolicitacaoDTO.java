package br.com.projtec.aplicacao.DTO;

import java.time.LocalDateTime;

import javax.persistence.Convert;

import br.com.projtec.aplicacao.entity.HistoricoDeSolicitacao;
import br.com.projtec.aplicacao.enumattribute.EtapaAtemdimentoEnumConverter;
import br.com.projtec.enums.EtapaAtemdimentoEnum;

public class HistoricoDeSolicitacaoDTO {

	private Long nroIntHistorico;
	private Long nroSolicitacao;
	private LocalDateTime dthInclusao;
	private String setor;
	private String maquina;
	private String usuario;
	private String observacao;
	@Convert(converter = EtapaAtemdimentoEnumConverter.class)
	private EtapaAtemdimentoEnum etapa;

	public HistoricoDeSolicitacaoDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	public HistoricoDeSolicitacaoDTO(HistoricoDeSolicitacao historicoDeSolicitacao) {
		super();
		this.nroIntHistorico = historicoDeSolicitacao.getNroIntHistorico();
		this.nroSolicitacao = historicoDeSolicitacao.getNroSolicitacao().getNroIntSolicitacao();
		this.dthInclusao = historicoDeSolicitacao.getDthInclusao();
		this.setor = historicoDeSolicitacao.getSetor().getNome();
		this.maquina = historicoDeSolicitacao.getMaquina().getCodNome();
		this.usuario = historicoDeSolicitacao.getUsuario().getUsuario();
		this.observacao = historicoDeSolicitacao.getObservacao();
		this.etapa = historicoDeSolicitacao.getEtapa();
	}

	public Long getNroIntHistorico() {
		return nroIntHistorico;
	}

	public void setNroIntHistorico(Long nroIntHistorico) {
		this.nroIntHistorico = nroIntHistorico;
	}

	public Long getNroSolicitacao() {
		return nroSolicitacao;
	}

	public void setNroSolicitacao(Long nroSolicitacao) {
		this.nroSolicitacao = nroSolicitacao;
	}

	
	public LocalDateTime getDthInclusao() {
		return dthInclusao;
	}

	public void setDthInclusao(LocalDateTime dthInclusao) {
		this.dthInclusao = dthInclusao;
	}

	public String getSetor() {
		return setor;
	}

	public void setSetor(String setor) {
		this.setor = setor;
	}

	public String getMaquina() {
		return maquina;
	}

	public void setMaquina(String maquina) {
		this.maquina = maquina;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public String getObservacao() {
		return observacao;
	}

	public void setObservacao(String observacao) {
		this.observacao = observacao;
	}

	public EtapaAtemdimentoEnum getEtapa() {
		return etapa;
	}

	public void setEtapa(EtapaAtemdimentoEnum etapa) {
		this.etapa = etapa;
	}

}
