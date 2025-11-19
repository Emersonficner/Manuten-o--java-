package br.com.projtec.aplicacao.enumattribute;

import javax.persistence.Converter;

import br.com.projtec.enums.StatusMaquina;

@Converter
public class StatusEnumConverter extends AbstractEnumAttributeConverter<StatusMaquina, Integer> {

	public StatusEnumConverter() {
		super(StatusMaquina.class);
	}

}
