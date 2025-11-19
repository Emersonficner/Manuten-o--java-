package br.com.projtec.aplicacao.DTO;

import java.time.LocalDateTime;

import javax.persistence.Convert;

import br.com.projtec.aplicacao.entity.SolicitacaoDeManutencao;
import br.com.projtec.aplicacao.enumattribute.EtapaAtemdimentoEnumConverter;
import br.com.projtec.enums.EtapaAtemdimentoEnum;

public class SolicitacaoDTO {

	private String setor;
	private String prioridade;
	private long nroIntSolicitacao;
	private LocalDateTime dthEntregaSolicitada;
	private String maquina;
	private String usuario;
	private String usuarioAtual;
	private String observacao;
	@Convert(converter = EtapaAtemdimentoEnumConverter.class)
	private EtapaAtemdimentoEnum etapa;

	public SolicitacaoDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	public SolicitacaoDTO(SolicitacaoDeManutencao solicitacaoDeManutencao) {
		super();
		this.dthEntregaSolicitada = solicitacaoDeManutencao.getDthEntregaSolicitada();
		this.prioridade = solicitacaoDeManutencao.getPrioridade().getDescricao();
		this.nroIntSolicitacao = solicitacaoDeManutencao.getNroIntSolicitacao();
		this.setor = solicitacaoDeManutencao.getSetor().getNome();
		this.maquina = solicitacaoDeManutencao.getMaquina().getCodNome();
		this.usuario = solicitacaoDeManutencao.getUsuario().getUsuario();
		this.usuarioAtual = solicitacaoDeManutencao.getUsuarioAtual().getUsuario();
		this.observacao = solicitacaoDeManutencao.getObservacao();
		this.etapa = solicitacaoDeManutencao.getEtapa();
	}

	public String getPrioridade() {
		return prioridade;
	}

	public void setPrioridade(String prioridade) {
		this.prioridade = prioridade;
	}

	public long getNroIntSolicitacao() {
		return nroIntSolicitacao;
	}

	public void setNroIntSolicitacao(long nroIntSolicitacao) {
		this.nroIntSolicitacao = nroIntSolicitacao;
	}

	public LocalDateTime getDthEntregaSolicitada() {
		return dthEntregaSolicitada;
	}

	public void setDthEntregaSolicitada(LocalDateTime dthEntregaSolicitada) {
		this.dthEntregaSolicitada = dthEntregaSolicitada;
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

	public String getUsuarioAtual() {
		return usuarioAtual;
	}

	public void setUsuarioAtual(String usuarioAtual) {
		this.usuarioAtual = usuarioAtual;
	}

}
