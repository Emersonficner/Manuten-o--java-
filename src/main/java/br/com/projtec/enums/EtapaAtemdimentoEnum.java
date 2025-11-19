package br.com.projtec.enums;

import java.util.Optional;

import br.com.projtec.aplicacao.enumattribute.EnumAttribute;
import br.com.projtec.aplicacao.enumattribute.EnumAttributeUtil;

public enum EtapaAtemdimentoEnum implements EnumAttribute<Integer> {
	ABERTURA_CHAMADO(1, "Abertura de chamado"), //sistema/lider setor
	PRIORIZAÇAO_DISTRIBUIÇAO(2, "Priorizaçao Distribuiçao"), // Gerente/supervisor
	ATRIBUIÇAO(10, "Atribuição"), //lideres manutençao /supervisor
	AGUARDANDO_ATEMDIMENTO(11, "Aguardando Atendimento"), //manutendores
	EM_ATEMDIMENTO(21, "Em Atendimento"), //manutendores
	TRANFERENCIA_OUTRA_AREA(22, "Transferencia Outra Area"), //manutndores  obs (lider outra area distruibuir)
	MANUTENÇAO_REALIZADA_AGUARDANDO_TESTE(30, "Manutençao  Realizada Aguardando Teste"), //manutendores/lider do setor/obs voltar atribuiçao
	ATEMDIMENTO_COMCLUIDO(31, "Atemdimento Concluido");//lider setor obs aparcer gerente ,supervisor,lideres da area 
	
	private String descricao;

	private Integer codigo;

	private EtapaAtemdimentoEnum(Integer codigo, String descricao) {
		this.codigo = codigo;
		this.descricao = descricao;
	}

	public static EtapaAtemdimentoEnum get(Integer codigo) throws Exception {
		if (codigo != null) {
			for (EtapaAtemdimentoEnum obj : EtapaAtemdimentoEnum.values()) {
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

	public static Optional<EtapaAtemdimentoEnum> obter(final Number codigo) {
		return Optional.of(EnumAttributeUtil.fromCodigoAnyNumber(EtapaAtemdimentoEnum.class, codigo));
	}

}