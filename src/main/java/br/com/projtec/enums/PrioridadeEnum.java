package br.com.projtec.enums;

import java.util.Optional;

import br.com.projtec.aplicacao.enumattribute.EnumAttribute;
import br.com.projtec.aplicacao.enumattribute.EnumAttributeUtil;

public enum PrioridadeEnum implements EnumAttribute<Integer> {
	BAIXA(1, "Baixa"), 
	MEDIA(2, "Média"),
	ALTA(3, "Alta"),
	URGENTE(4, "Urgente");
	

	private String descricao;

	private Integer codigo;

	private PrioridadeEnum(Integer codigo, String descricao) {
		this.codigo = codigo;
		this.descricao = descricao;
	}

	public static PrioridadeEnum get(Integer codigo) throws Exception {
		if (codigo != null) {
			for (PrioridadeEnum obj : PrioridadeEnum.values()) {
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

	public static Optional<PrioridadeEnum> obter(final Number codigo) {
		return Optional.of(EnumAttributeUtil.fromCodigoAnyNumber(PrioridadeEnum.class, codigo));
	}

}