package br.com.projtec.aplicacao.DTO;

public class EtapaPedidoDTO {

	private String nome;
	private Integer codigo;
	private String descricao;

	public EtapaPedidoDTO() {

	}

	public EtapaPedidoDTO(String nome, Integer codigo, String descricao) {
		super();
		this.nome = nome;
		this.codigo = codigo;
		this.descricao = descricao;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Integer getCodigo() {
		return codigo;
	}

	public void setCodigo(Integer codigo) {
		this.codigo = codigo;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

}
