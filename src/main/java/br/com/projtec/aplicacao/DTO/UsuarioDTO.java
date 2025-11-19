package br.com.projtec.aplicacao.DTO;

import java.util.List;

import javax.persistence.Convert;

import br.com.projtec.aplicacao.entity.GrupoUsuario;
import br.com.projtec.aplicacao.entity.Setor;
import br.com.projtec.aplicacao.entity.Usuario;
import br.com.projtec.aplicacao.enumattribute.CargoEnumConverter;
import br.com.projtec.enums.CargoEnum;

public class UsuarioDTO {
	private Long nroIntUsuario;
	private String usuario;
	@Convert(converter = CargoEnumConverter.class)
	private String cargoDescrição;
	private CargoEnum cargo;
	private List<GrupoUsuario> grupos;
	private Setor setor;

	public UsuarioDTO() {

	}

	public UsuarioDTO(Usuario usuario) {
		super();
		this.nroIntUsuario = usuario.getNroIntUsuario();
		this.usuario = usuario.getUsuario();
		this.cargo = usuario.getCargo();
		this.cargoDescrição = usuario.getCargo().getDescricao();
		this.grupos = usuario.getGrupos();
		this.setor = usuario.getSetor();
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

	public CargoEnum getCargo() {
		return cargo;
	}

	public void setCargo(CargoEnum cargo) {
		this.cargo = cargo;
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

	public String getCargoDescrição() {
		return cargoDescrição;
	}

	public void setCargoDescrição(String cargoDescrição) {
		this.cargoDescrição = cargoDescrição;
	}

}
