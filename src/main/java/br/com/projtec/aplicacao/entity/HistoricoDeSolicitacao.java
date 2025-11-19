package br.com.projtec.aplicacao.entity;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

import javax.persistence.Column;
import javax.persistence.Convert;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

import br.com.projtec.aplicacao.enumattribute.EtapaAtemdimentoEnumConverter;
import br.com.projtec.enums.EtapaAtemdimentoEnum;

@Entity
public class HistoricoDeSolicitacao implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "NRO_INT_HISTORICO")
	private Long nroIntHistorico;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "NRO_INT_SOLICITACAO")
	private SolicitacaoDeManutencao nroSolicitacao;

	@Column(name = "DTH_INCLUSAO")
	private LocalDateTime dthInclusao;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "SETOR")
	private Setor setor;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "MAQUINA")
	private Maquina maquina;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "USUARIO")
	private Usuario usuario;

	@Column(name = "TXT_OBS")
	private String observacao;

	@Column(name = "COD_ETAPA")
	@Convert(converter = EtapaAtemdimentoEnumConverter.class)
	private EtapaAtemdimentoEnum etapa;

	public HistoricoDeSolicitacao() {

	}

	public HistoricoDeSolicitacao(Long nroIntHistorico, SolicitacaoDeManutencao nroSolicitacao,
			LocalDateTime dthInclusao, Setor setor, Maquina maquina, Usuario usuario, String observacao,
			EtapaAtemdimentoEnum etapa) {
		super();
		this.nroIntHistorico = nroIntHistorico;
		this.nroSolicitacao = nroSolicitacao;
		this.dthInclusao = dthInclusao;
		this.setor = setor;
		this.maquina = maquina;
		this.usuario = usuario;
		this.observacao = observacao;
		this.etapa = etapa;
	}

	public Long getNroIntHistorico() {
		return nroIntHistorico;
	}

	public void setNroIntHistorico(Long nroIntHistorico) {
		this.nroIntHistorico = nroIntHistorico;
	}

	public SolicitacaoDeManutencao getNroSolicitacao() {
		return nroSolicitacao;
	}

	public void setNroSolicitacao(SolicitacaoDeManutencao nroSolicitacao) {
		this.nroSolicitacao = nroSolicitacao;
	}

	public LocalDateTime getDthInclusao() {
		return dthInclusao;
	}

	public void setDthInclusao(LocalDateTime dthInclusao) {
		this.dthInclusao = dthInclusao;
	}

	public Setor getSetor() {
		return setor;
	}

	public void setSetor(Setor setor) {
		this.setor = setor;
	}

	public Maquina getMaquina() {
		return maquina;
	}

	public void setMaquina(Maquina maquina) {
		this.maquina = maquina;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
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

	@Override
	public int hashCode() {
		return Objects.hash(nroIntHistorico);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		HistoricoDeSolicitacao other = (HistoricoDeSolicitacao) obj;
		return Objects.equals(nroIntHistorico, other.nroIntHistorico);
	}

}
