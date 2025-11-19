package br.com.projtec.aplicacao.enumattribute;

import javax.persistence.Converter;

import br.com.projtec.enums.EtapaPedidoEnum;

@Converter
public class EtapaPedidoEnumConverter extends AbstractEnumAttributeConverter< EtapaPedidoEnum, Integer> {

	  public EtapaPedidoEnumConverter() {
	      super(EtapaPedidoEnum.class);
	  }
	  
}
