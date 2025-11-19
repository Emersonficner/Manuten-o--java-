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
import javax.persistence.Lob;
import javax.persistence.ManyToOne;

import org.hibernate.annotations.Type;

import br.com.projtec.aplicacao.enumattribute.EtapaAtemdimentoEnumConverter;
import br.com.projtec.aplicacao.enumattribute.IndSimNaoEnumConverter;
import br.com.projtec.aplicacao.enumattribute.PrioridadeEnumConverter;
import br.com.projtec.aplicacao.enumattribute.TipoManutencaoEnumConverter;
import br.com.projtec.enums.EtapaAtemdimentoEnum;
import br.com.projtec.enums.IndSimNaoEnum;
import br.com.projtec.enums.PrioridadeEnum;
import br.com.projtec.enums.TipoManutencaoEnum;

@Entity
public class SolicitacaoDeManutencao implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "NRO_INT_SOLICITACAO")
	private Long nroIntSolicitacao;

	@Column(name = "PRIORIDADE")
	@Convert(converter = PrioridadeEnumConverter.class)
	private PrioridadeEnum prioridade;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "SETOR")
	private Setor setor;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "MAQUINA")
	private Maquina maquina;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "USUARIO")
	private Usuario usuario;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "USUARIO_ATUAL")
	private Usuario usuarioAtual;

	@Column(name = "DTH_EMISSAO")
	private LocalDateTime dthEmissao;

	@Column(name = "DTH_ENTREGA_SOLICITADA")
	private LocalDateTime dthEntregaSolicitada;

	@Column(name = "DTH_FIM")
	private LocalDateTime dthFim;

	@Column(name = "TXT_OBS")
	private String observacao;

	@Column(name = "COD_ETAPA")
	@Convert(converter = EtapaAtemdimentoEnumConverter.class)
	private EtapaAtemdimentoEnum etapa;

	@Column(name = "COD_TIPO_MANUTENCAO")
	@Convert(converter = TipoManutencaoEnumConverter.class)
	private TipoManutencaoEnum tipoManutencao;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "GRUPO")
	private Grupo grupo;

	@Column(name = "IND_EXCLUIDO")
	@Convert(converter = IndSimNaoEnumConverter.class)
	private IndSimNaoEnum indExcluido;

	@Lob
	@Type(type = "org.hibernate.type.TextType")
	@Column(name = "RELATORIO_SERVICO_EXECUTADO")
	private String relatorioServicoExecutado;

	public SolicitacaoDeManutencao() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getNroIntSolicitacao() {
		return nroIntSolicitacao;
	}

	public void setNroIntSolicitacao(Long nroIntSolicitacao) {
		this.nroIntSolicitacao = nroIntSolicitacao;
	}

	public PrioridadeEnum getPrioridade() {
		return prioridade;
	}

	public void setPrioridade(PrioridadeEnum prioridade) {
		this.prioridade = prioridade;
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

	public Usuario getUsuarioAtual() {
		return usuarioAtual;
	}

	public void setUsuarioAtual(Usuario usuarioAtual) {
		this.usuarioAtual = usuarioAtual;
	}

	public LocalDateTime getDthEmissao() {
		return dthEmissao;
	}

	public void setDthEmissao(LocalDateTime dthEmissao) {
		this.dthEmissao = dthEmissao;
	}

	public LocalDateTime getDthEntregaSolicitada() {
		return dthEntregaSolicitada;
	}

	public void setDthEntregaSolicitada(LocalDateTime dthEntregaSolicitada) {
		this.dthEntregaSolicitada = dthEntregaSolicitada;
	}

	public LocalDateTime getDthFim() {
		return dthFim;
	}

	public void setDthFim(LocalDateTime dthFim) {
		this.dthFim = dthFim;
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

	public TipoManutencaoEnum getTipoManutencao() {
		return tipoManutencao;
	}

	public void setTipoManutencao(TipoManutencaoEnum tipoManutencao) {
		this.tipoManutencao = tipoManutencao;
	}

	public Grupo getGrupo() {
		return grupo;
	}

	public void setGrupo(Grupo grupo) {
		this.grupo = grupo;
	}

	public IndSimNaoEnum getIndExcluido() {
		return indExcluido;
	}

	public void setIndExcluido(IndSimNaoEnum indExcluido) {
		this.indExcluido = indExcluido;
	}

	public String getRelatorioServicoExecutado() {
		return relatorioServicoExecutado;
	}

	public void setRelatorioServicoExecutado(String relatorioServicoExecutado) {
		this.relatorioServicoExecutado = relatorioServicoExecutado;
	}

	public Setor getSetor() {
		return setor;
	}

	public void setSetor(Setor setor) {
		this.setor = setor;
	}

	@Override
	public int hashCode() {
		return Objects.hash(nroIntSolicitacao);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		SolicitacaoDeManutencao other = (SolicitacaoDeManutencao) obj;
		return Objects.equals(nroIntSolicitacao, other.nroIntSolicitacao);
	}

}