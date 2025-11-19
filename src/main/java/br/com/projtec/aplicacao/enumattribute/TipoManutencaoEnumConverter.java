package br.com.projtec.aplicacao.enumattribute;

import javax.persistence.Converter;

import br.com.projtec.enums.TipoManutencaoEnum;

@Converter
public class TipoManutencaoEnumConverter extends AbstractEnumAttributeConverter<TipoManutencaoEnum, Integer> {

	public TipoManutencaoEnumConverter() {
		super(TipoManutencaoEnum.class);
	}

}
