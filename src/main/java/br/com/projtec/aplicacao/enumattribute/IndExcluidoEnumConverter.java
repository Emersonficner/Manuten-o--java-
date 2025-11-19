package br.com.projtec.aplicacao.enumattribute;

import javax.persistence.Converter;

import br.com.projtec.enums.IndExcluidoEnum;

@Converter
public class IndExcluidoEnumConverter extends AbstractEnumAttributeConverter< IndExcluidoEnum, Integer> {

	  public IndExcluidoEnumConverter() {
	      super(IndExcluidoEnum.class);
	  }
}
