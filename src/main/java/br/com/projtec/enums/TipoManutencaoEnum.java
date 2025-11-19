package br.com.projtec.enums;

import java.util.Optional;

import br.com.projtec.aplicacao.enumattribute.EnumAttribute;
import br.com.projtec.aplicacao.enumattribute.EnumAttributeUtil;

public enum TipoManutencaoEnum implements EnumAttribute<Integer> {
	ELETRICA(1, "Eletrica"), //sistema/lider setor
	MECANICA(2, "Mecanica"),
	ELETRONICA(3,"Eletronica"),
	HIDRAULICA(4,"hidraulica"),
	SERRALHEIRO(5,"serralheiro");
	
	private String descricao;

	private Integer codigo;

	private TipoManutencaoEnum(Integer codigo, String descricao) {
		this.codigo = codigo;
		this.descricao = descricao;
	}

	public static TipoManutencaoEnum get(Integer codigo) throws Exception {
		if (codigo != null) {
			for (TipoManutencaoEnum obj : TipoManutencaoEnum.values()) {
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

	public static Optional<TipoManutencaoEnum> obter(final Number codigo) {
		return Optional.of(EnumAttributeUtil.fromCodigoAnyNumber(TipoManutencaoEnum.class, codigo));
	}

}