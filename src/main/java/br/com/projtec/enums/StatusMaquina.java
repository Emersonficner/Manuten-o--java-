package br.com.projtec.enums;

import java.util.Optional;

import br.com.projtec.aplicacao.enumattribute.EnumAttribute;
import br.com.projtec.aplicacao.enumattribute.EnumAttributeUtil;

public enum StatusMaquina implements EnumAttribute<Integer> {
	EM_MANUTENCAO(1, "Em Manutenção"), 
	EM_FUMCIONAMENTO(2, "Em Funcionamento");
	

	private String descricao;

	private Integer codigo;

	private StatusMaquina(Integer codigo, String descricao) {
		this.codigo = codigo;
		this.descricao = descricao;
	}

	public static StatusMaquina get(Integer codigo) throws Exception {
		if (codigo != null) {
			for (StatusMaquina obj : StatusMaquina.values()) {
				if (obj.codigo.equals(codigo)) {
					return obj;
				}
			}
		}
		throw new Exception("TipoEnum informado inválido: " + codigo);
	}

	@Override
	public String getDescricao() {
		return descricao;
	}

	@Override
	public Integer getCodigo() {
		return codigo;
	}

	public static Optional<StatusMaquina> obter(final Number codigo) {
		return Optional.of(EnumAttributeUtil.fromCodigoAnyNumber(StatusMaquina.class, codigo));
	}

}