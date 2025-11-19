package br.com.projtec.aplicacao.entity;

import java.io.Serializable;
import java.util.Objects;

import javax.persistence.Column;
import javax.persistence.Convert;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

import br.com.projtec.aplicacao.enumattribute.IndSimNaoEnumConverter;
import br.com.projtec.enums.IndSimNaoEnum;

@Entity
public class Grupo implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "NRO_INT_GRUPO")
	private Long nroIntGrupo;

	@Column(name = "TXT_DESCRICAO")
	private String txtDescricao;

	@Column(name = "IND_EXCLUIDO")
	@Convert(converter = IndSimNaoEnumConverter.class)
	private IndSimNaoEnum indExcluido;

	public Grupo() {

	}

	public Grupo(Long nroIntGrupo, String txtDescricao, IndSimNaoEnum indExcluido) {
		super();
		this.nroIntGrupo = nroIntGrupo;
		this.txtDescricao = txtDescricao;
		this.indExcluido = indExcluido;
	}

	public Long getNroIntGrupo() {
		return nroIntGrupo;
	}

	public void setNroIntGrupo(Long nroIntGrupo) {
		this.nroIntGrupo = nroIntGrupo;
	}

	public String getTxtDescricao() {
		return txtDescricao;
	}

	public void setTxtDescricao(String txtDescricao) {
		this.txtDescricao = txtDescricao;
	}

	public IndSimNaoEnum getIndExcluido() {
		return indExcluido;
	}

	public void setIndExcluido(IndSimNaoEnum indExcluido) {
		this.indExcluido = indExcluido;
	}

	@Override
	public int hashCode() {
		return Objects.hash(indExcluido, nroIntGrupo, txtDescricao);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Grupo other = (Grupo) obj;
		return indExcluido == other.indExcluido && Objects.equals(nroIntGrupo, other.nroIntGrupo)
				&& Objects.equals(txtDescricao, other.txtDescricao);
	}

}
