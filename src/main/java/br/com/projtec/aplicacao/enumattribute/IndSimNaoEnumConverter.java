package br.com.projtec.aplicacao.enumattribute;

import javax.persistence.Converter;

import br.com.projtec.enums.IndSimNaoEnum;

@Converter
public class IndSimNaoEnumConverter extends AbstractEnumAttributeConverter<IndSimNaoEnum, String> {

	  public IndSimNaoEnumConverter() {
	      super(IndSimNaoEnum.class);
	  }
}
