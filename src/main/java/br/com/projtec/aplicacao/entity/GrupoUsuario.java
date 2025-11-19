package br.com.projtec.aplicacao.entity;

import java.io.Serializable;
import java.util.Objects;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@JsonIgnoreProperties({ "usuario" })
public class GrupoUsuario implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "NRO_INT_GRUPO_USUARIO")
	private Long NroIntGrupoUsuario;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "NRO_INT_USUARIO")
	private Usuario usuario;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "GRUPO")
	private Grupo grupo;

	public GrupoUsuario() {
		super();
		// TODO Auto-generated constructor stub
	}

	public GrupoUsuario(Long nroIntGrupoUsuario, Usuario usuario, Grupo grupo) {
		super();
		NroIntGrupoUsuario = nroIntGrupoUsuario;
		this.usuario = usuario;
		this.grupo = grupo;
	}

	public Long getNroIntGrupoUsuario() {
		return NroIntGrupoUsuario;
	}

	public void setNroIntGrupoUsuario(Long nroIntGrupoUsuario) {
		NroIntGrupoUsuario = nroIntGrupoUsuario;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}

	public Grupo getGrupo() {
		return grupo;
	}

	public void setGrupo(Grupo grupo) {
		this.grupo = grupo;
	}

	@Override
	public int hashCode() {
		return Objects.hash(NroIntGrupoUsuario, grupo, usuario);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		GrupoUsuario other = (GrupoUsuario) obj;
		return Objects.equals(NroIntGrupoUsuario, other.NroIntGrupoUsuario) && Objects.equals(grupo, other.grupo)
				&& Objects.equals(usuario, other.usuario);
	}

}
