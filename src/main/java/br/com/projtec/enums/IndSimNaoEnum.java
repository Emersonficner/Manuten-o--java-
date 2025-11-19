package br.com.projtec.enums;

import java.util.Optional;

import br.com.projtec.aplicacao.enumattribute.EnumAttribute;
import br.com.projtec.aplicacao.enumattribute.EnumAttributeUtil;

public enum IndSimNaoEnum implements EnumAttribute<String> {
	SIM("S", "Sim"), 
	NAO("N", "Não");

	private String descricao;

	private String codigo;

	private IndSimNaoEnum(String codigo, String descricao) {
		this.codigo = codigo;
		this.descricao = descricao;
	}

	public static IndSimNaoEnum get(String codigo) throws Exception {
		if (codigo != null) {
			for (IndSimNaoEnum obj : IndSimNaoEnum.values()) {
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
	public String getCodigo() {
		return codigo;
	}

	public static Optional<IndSimNaoEnum> obter(final String codigo) {
		return Optional.of(EnumAttributeUtil.fromCodigo(IndSimNaoEnum.class, codigo));
	}

}