package br.com.projtec.aplicacao.enumattribute;

import javax.persistence.Converter;

import br.com.projtec.enums.CargoEnum;

@Converter
public class CargoEnumConverter extends AbstractEnumAttributeConverter< CargoEnum, Integer> {

	  public CargoEnumConverter() {
	      super(CargoEnum.class);
	  }
}
