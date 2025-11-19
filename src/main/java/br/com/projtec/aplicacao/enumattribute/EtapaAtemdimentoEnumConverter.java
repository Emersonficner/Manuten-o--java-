package br.com.projtec.aplicacao.enumattribute;

import javax.persistence.Converter;

import br.com.projtec.enums.EtapaAtemdimentoEnum;

@Converter
public class EtapaAtemdimentoEnumConverter extends AbstractEnumAttributeConverter< EtapaAtemdimentoEnum, Integer> {

	  public EtapaAtemdimentoEnumConverter() {
	      super(EtapaAtemdimentoEnum.class);
	  }
	  
}
