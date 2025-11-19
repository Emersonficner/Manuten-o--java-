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
import javax.persistence.Transient;

import br.com.projtec.aplicacao.enumattribute.IndSimNaoEnumConverter;
import br.com.projtec.aplicacao.enumattribute.StatusEnumConverter;
import br.com.projtec.enums.IndSimNaoEnum;
import br.com.projtec.enums.StatusMaquina;

@Entity
public class Maquina implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "NOME")
	private String nome;

	@Column(name = "TXT_OBS")
	private String observacao;

	@Column(name = "NUMERO_MAQUINA")
	private String numeroMaquina;

	@Column(name = "NUM_DIAS_MANUT_PREV_MECANICA")
	private LocalDateTime numDiasManutPrevMecanica;

	@Column(name = "NUM_DIAS_MANUT_PREV_ELETRICA")
	private LocalDateTime numDiasManutPrevEletrica;

	@Column(name = "IND_EXCLUIDO")
	@Convert(converter = IndSimNaoEnumConverter.class)
	private IndSimNaoEnum indExcluido;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "setor_id")
	private Setor setor;

	@Column(name = "IND_STATUS")
	@Convert(converter = StatusEnumConverter.class)
	private StatusMaquina status;

	@Transient
	private String codNome;

	public Maquina() {
		super();
		// TODO Auto-generated constructor stub
	}

	public StatusMaquina getStatus() {
		return status;
	}

	public void setStatus(StatusMaquina status) {
		this.status = status;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getObservacao() {
		return observacao;
	}

	public void setObservacao(String observacao) {
		this.observacao = observacao;
	}

	public String getNumeroMaquina() {
		return numeroMaquina;
	}

	public void setNumeroMaquina(String numeroMaquina) {
		this.numeroMaquina = numeroMaquina;
	}

	public LocalDateTime getNumDiasManutPrevMecanica() {
		return numDiasManutPrevMecanica;
	}

	public void setNumDiasManutPrevMecanica(LocalDateTime numDiasManutPrevMecanica) {
		this.numDiasManutPrevMecanica = numDiasManutPrevMecanica;
	}

	public LocalDateTime getNumDiasManutPrevEletrica() {
		return numDiasManutPrevEletrica;
	}

	public void setNumDiasManutPrevEletrica(LocalDateTime numDiasManutPrevEletrica) {
		this.numDiasManutPrevEletrica = numDiasManutPrevEletrica;
	}

	public void setCodNome(String codNome) {
		this.codNome = codNome;
	}

	public IndSimNaoEnum getIndExcluido() {
		return indExcluido;
	}

	public void setIndExcluido(IndSimNaoEnum indExcluido) {
		this.indExcluido = indExcluido;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public String getCodNome() {
		return numeroMaquina + " - " + nome;
	}

	public Setor getSetor() {
		return setor;
	}

	public void setSetor(Setor setor) {
		this.setor = setor;
	}

	@Override
	public int hashCode() {
		return Objects.hash(codNome, id, indExcluido, nome, numDiasManutPrevEletrica, numDiasManutPrevMecanica,
				numeroMaquina, observacao, setor, status);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Maquina other = (Maquina) obj;
		return Objects.equals(codNome, other.codNome) && Objects.equals(id, other.id)
				&& indExcluido == other.indExcluido && Objects.equals(nome, other.nome)
				&& Objects.equals(numDiasManutPrevEletrica, other.numDiasManutPrevEletrica)
				&& Objects.equals(numDiasManutPrevMecanica, other.numDiasManutPrevMecanica)
				&& Objects.equals(numeroMaquina, other.numeroMaquina) && Objects.equals(observacao, other.observacao)
				&& Objects.equals(setor, other.setor) && status == other.status;
	}
}
