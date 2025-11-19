package br.com.projtec.aplicacao.entity;

import java.io.Serializable;
import java.util.LinkedList;
import java.util.List;
public class SolicitacaoDeManutencaoPesq extends SolicitacaoDeManutencao implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	List<Grupo> listaGrupos = new LinkedList<>();

	public List<Grupo> getListaGrupos() {
		return listaGrupos;
	}

	public void setListaGrupos(List<Grupo> listaGrupos) {
		this.listaGrupos = listaGrupos;
	}
	
	

}