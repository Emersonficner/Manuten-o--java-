package br.com.projtec.enums;

import java.util.Optional;

import br.com.projtec.aplicacao.enumattribute.EnumAttribute;
import br.com.projtec.aplicacao.enumattribute.EnumAttributeUtil;

public enum EtapaPedidoEnum implements EnumAttribute<Integer> {
	EMISSAO(1, "Emissão"), // Gerente
	ENVIADO_PARA_PROGRAMACAO(2, "Enviado para Programação"), // Gerente
	PROGRAMACAO_INICIADA(10, "Programação iniciada"), // programador
	PROGRAMACAO_CONCLUIDA(11, "Programação concluída "), // programador
	PROGAMACAO_EM_APROVACAO(20, "Programação em Aprovação"), // Líder do corte
	PROGAMACAO_APROVADA(21, "Programação Aprovada"), // Líder do corte
	PROGAMACAO_REJEITADA(22, "Programação Rejeitada"), // Líder do corte
	CORTE_INICIALIZADO(30, "Corte_inicializado"), // Operador do corte
	CORTE_SUSPENSO(31, "Corte suspenso"), 
	CORTE_FINALIZADO(32, "Corte_finalizado"), // Operador do corte
	DOBRA_EM_APROVACAO(40, "Dobra em aprovação"), // Líder da Dobra
	DOBRA_APROVACAO(41, "Dobra aprovação"), // Líder da Dobra
	DOBRA_INICIALIZADA(50, "Dobra Inicializado"), // Operador da Dobra
	DOBRA_SUSPENSO(51, "Dobra suspenso"),
	DOBRA_FINALIZADA(52, "Dobra Finalizada"), // Operador da Dobra
	DESPACHADO_PARA_ESTOQUE(60, "Despachado para Estoque"), // Operador da Empilhadeira
	PEDIDO_FINALIZADO(70, "Pedido Flinalizado");// Gerente

	private String descricao;

	private Integer codigo;

	private EtapaPedidoEnum(Integer codigo, String descricao) {
		this.codigo = codigo;
		this.descricao = descricao;
	}

	public static EtapaPedidoEnum get(Integer codigo) throws Exception {
		if (codigo != null) {
			for (EtapaPedidoEnum obj : EtapaPedidoEnum.values()) {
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

	public static Optional<EtapaPedidoEnum> obter(final Number codigo) {
		return Optional.of(EnumAttributeUtil.fromCodigoAnyNumber(EtapaPedidoEnum.class, codigo));
	}

}