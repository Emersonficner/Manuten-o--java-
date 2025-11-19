package br.com.projtec.aplicacao.security.requests;

import java.io.Serializable;

public class JwtRequest implements Serializable {

	private static final long serialVersionUID = 1611963017291540399L;

	private String nome;
	private String senha;

	public JwtRequest() {
	}

	public JwtRequest(String nome, String senha) {
		super();
		this.nome = nome;
		this.senha = senha;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getSenha() {
		return senha;
	}

	public void setSenha(String senha) {
		this.senha = senha;
	}

}
