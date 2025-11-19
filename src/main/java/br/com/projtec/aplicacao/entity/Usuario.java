package br.com.projtec.aplicacao.entity;

import java.io.Serializable;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Convert;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Transient;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

import br.com.projtec.aplicacao.enumattribute.CargoEnumConverter;
import br.com.projtec.aplicacao.enumattribute.IndSimNaoEnumConverter;
import br.com.projtec.enums.CargoEnum;
import br.com.projtec.enums.IndSimNaoEnum;

@Entity
public class Usuario implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "NRO_INT_USUARIO")
	private Long nroIntUsuario;

	@Column(name = "USUARIO")
	private String usuario;

	@Column(name = "SENHA", length = 64)
	private String senha;

	@Transient
	@JsonInclude(Include.NON_NULL)
	private String token;

	@Column(name = "CARGO")
	@Convert(converter = CargoEnumConverter.class)
	private CargoEnum cargo;

	@Column(name = "IND_EXCLUIDO")
	@Convert(converter = IndSimNaoEnumConverter.class)
	private IndSimNaoEnum indExcluido;

	@OneToMany(fetch = FetchType.EAGER, mappedBy = "usuario", cascade = CascadeType.ALL)
	private List<GrupoUsuario> grupos;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "SETOR")
	private Setor setor;

	public Usuario() {

	}

	public Usuario(Long nroIntUsuario, String usuario, String senha, String token, CargoEnum cargo,
			IndSimNaoEnum indExcluido, List<GrupoUsuario> grupos, Setor setor) {
		super();
		this.nroIntUsuario = nroIntUsuario;
		this.usuario = usuario;
		this.senha = senha;
		this.token = token;
		this.cargo = cargo;
		this.indExcluido = indExcluido;
		this.grupos = grupos;
		this.setor = setor;
	}

	public Long getNroIntUsuario() {
		return nroIntUsuario;
	}

	public void setNroIntUsuario(Long nroIntUsuario) {
		this.nroIntUsuario = nroIntUsuario;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public String getSenha() {
		return senha;
	}

	public void setSenha(String senha) {
		this.senha = senha;
	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public CargoEnum getCargo() {
		return cargo;
	}

	public void setCargo(CargoEnum cargo) {
		this.cargo = cargo;
	}

	public IndSimNaoEnum getIndExcluido() {
		return indExcluido;
	}

	public void setIndExcluido(IndSimNaoEnum indExcluido) {
		this.indExcluido = indExcluido;
	}

	public List<GrupoUsuario> getGrupos() {
		return grupos;
	}

	public void setGrupos(List<GrupoUsuario> grupos) {
		this.grupos = grupos;
	}

	public Setor getSetor() {
		return setor;
	}

	public void setSetor(Setor setor) {
		this.setor = setor;
	}

	public Usuario(Long nroIntUsuario) {
		super();
		this.nroIntUsuario = nroIntUsuario;
	}

}
