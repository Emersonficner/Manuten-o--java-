package br.com.projtec.aplicacao.entity;

import java.io.Serializable;
import java.util.List;
import java.util.Objects;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Convert;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import br.com.projtec.aplicacao.enumattribute.IndSimNaoEnumConverter;
import br.com.projtec.enums.IndSimNaoEnum;

@Entity
@JsonIgnoreProperties({ "maquinas"})
public class Setor implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "NOME")
	private String nome;

	@Column(name = "TXT_OBS")
	private String observacao;

	@Column(name = "NUMERO_SETOR")
	private String numeroSetor;

	@Column(name = "IND_EXCLUIDO")
	@Convert(converter = IndSimNaoEnumConverter.class)
	private IndSimNaoEnum indExcluido;

	@OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL, mappedBy = "setor")
	private List<Maquina> maquinas;

	public Setor() {

	}

	public Setor(Long id, String nome, List<Maquina> maquinas, String observacao, String numeroSetor,
			IndSimNaoEnum indExcluido) {
		super();
		this.id = id;
		this.nome = nome;
		this.observacao = observacao;
		this.numeroSetor = numeroSetor;
		this.indExcluido = indExcluido;
		this.maquinas = maquinas;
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

	public String getNumeroSetor() {
		return numeroSetor;
	}

	public void setNumeroSetor(String numeroSetor) {
		this.numeroSetor = numeroSetor;
	}

	public IndSimNaoEnum getIndExcluido() {
		return indExcluido;
	}

	public void setIndExcluido(IndSimNaoEnum indExcluido) {
		this.indExcluido = indExcluido;
	}

	public List<Maquina> getMaquinas() {
		return maquinas;
	}

	public void setMaquinas(List<Maquina> maquinas) {
		this.maquinas = maquinas;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, indExcluido, nome, numeroSetor, observacao);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Setor other = (Setor) obj;
		return Objects.equals(id, other.id) && indExcluido == other.indExcluido && Objects.equals(nome, other.nome)
				&& Objects.equals(numeroSetor, other.numeroSetor) && Objects.equals(observacao, other.observacao);
	}

}
