package br.com.projtec.aplicacao.enumattribute;

import javax.persistence.Converter;

import br.com.projtec.enums.PrioridadeEnum;

@Converter
public class PrioridadeEnumConverter extends AbstractEnumAttributeConverter< PrioridadeEnum, Integer> {

	  public PrioridadeEnumConverter() {
	      super(PrioridadeEnum.class);
	  }
	  
}
