package br.com.projtec.enums;

import java.util.Optional;

import br.com.projtec.aplicacao.enumattribute.EnumAttribute;
import br.com.projtec.aplicacao.enumattribute.EnumAttributeUtil;

public enum CargoEnum implements EnumAttribute<Integer> {

	GERENTE(1, "Gerente", EtapaAtemdimentoEnum.ABERTURA_CHAMADO, EtapaAtemdimentoEnum.AGUARDANDO_ATEMDIMENTO,
			EtapaAtemdimentoEnum.ATEMDIMENTO_COMCLUIDO, EtapaAtemdimentoEnum.ATRIBUIÇAO,
			EtapaAtemdimentoEnum.EM_ATEMDIMENTO, EtapaAtemdimentoEnum.MANUTENÇAO_REALIZADA_AGUARDANDO_TESTE,
			EtapaAtemdimentoEnum.PRIORIZAÇAO_DISTRIBUIÇAO, EtapaAtemdimentoEnum.TRANFERENCIA_OUTRA_AREA),
	SUPERVISOR_MANUTENCAO(2, "Supervisor Manutencao", EtapaAtemdimentoEnum.ABERTURA_CHAMADO,
			EtapaAtemdimentoEnum.AGUARDANDO_ATEMDIMENTO, EtapaAtemdimentoEnum.ATEMDIMENTO_COMCLUIDO,
			EtapaAtemdimentoEnum.ATRIBUIÇAO, EtapaAtemdimentoEnum.EM_ATEMDIMENTO,
			EtapaAtemdimentoEnum.MANUTENÇAO_REALIZADA_AGUARDANDO_TESTE, EtapaAtemdimentoEnum.PRIORIZAÇAO_DISTRIBUIÇAO,
			EtapaAtemdimentoEnum.TRANFERENCIA_OUTRA_AREA),
	LIDER_SETOR(3, "Lider Setor", EtapaAtemdimentoEnum.ABERTURA_CHAMADO, EtapaAtemdimentoEnum.AGUARDANDO_ATEMDIMENTO,
			EtapaAtemdimentoEnum.ATEMDIMENTO_COMCLUIDO, EtapaAtemdimentoEnum.ATRIBUIÇAO,
			EtapaAtemdimentoEnum.EM_ATEMDIMENTO, EtapaAtemdimentoEnum.MANUTENÇAO_REALIZADA_AGUARDANDO_TESTE,
			EtapaAtemdimentoEnum.PRIORIZAÇAO_DISTRIBUIÇAO, EtapaAtemdimentoEnum.TRANFERENCIA_OUTRA_AREA),
	LIDER_MECANICO(4, "Lider Mecânico", EtapaAtemdimentoEnum.AGUARDANDO_ATEMDIMENTO,
			EtapaAtemdimentoEnum.ATEMDIMENTO_COMCLUIDO, EtapaAtemdimentoEnum.ATRIBUIÇAO,
			EtapaAtemdimentoEnum.EM_ATEMDIMENTO, EtapaAtemdimentoEnum.MANUTENÇAO_REALIZADA_AGUARDANDO_TESTE,
			EtapaAtemdimentoEnum.PRIORIZAÇAO_DISTRIBUIÇAO, EtapaAtemdimentoEnum.TRANFERENCIA_OUTRA_AREA),
	MANUTENDOR_MECANICO(5, "Manutendor Mecânico", EtapaAtemdimentoEnum.EM_ATEMDIMENTO,
			EtapaAtemdimentoEnum.AGUARDANDO_ATEMDIMENTO, EtapaAtemdimentoEnum.MANUTENÇAO_REALIZADA_AGUARDANDO_TESTE,
			EtapaAtemdimentoEnum.ATEMDIMENTO_COMCLUIDO),
	LIDER_ELETRICA(6, "Lider Elétrica", EtapaAtemdimentoEnum.ATRIBUIÇAO),
	MANUTENDOR_ELETRICA(7, "Manutendor Elétrica", EtapaAtemdimentoEnum.TRANFERENCIA_OUTRA_AREA),
	LIDER_SERRALHERIA(8, "Lider Serralheria", EtapaAtemdimentoEnum.ATRIBUIÇAO),
	MANUTENDOR_SERRALHEIRO(9, " Manutendor Serralheiro", EtapaAtemdimentoEnum.EM_ATEMDIMENTO),
	LIDER_ELETRONICA(10, "Lider Eletrônica", EtapaAtemdimentoEnum.ATRIBUIÇAO),
	MANUTENDOR_ELETRONICA(11, "Manutendor Eletrônica", EtapaAtemdimentoEnum.EM_ATEMDIMENTO),
	LIDER_HIDRAULICA(12, "Lider Hidraúlica", EtapaAtemdimentoEnum.ATRIBUIÇAO),
	MANUTENDOR_HIDRAULICO(13, "Manutendor Hidraúlico", EtapaAtemdimentoEnum.EM_ATEMDIMENTO),
	SUPERVISOR_PRODUCAO(14, "Supervisor Produção", EtapaAtemdimentoEnum.ABERTURA_CHAMADO);

	private Integer codigo;
	private String descricao;
	private EtapaAtemdimentoEnum[] etapas;

	private CargoEnum(Integer codigo, String descricao, EtapaAtemdimentoEnum... etapas) {
		this.codigo = codigo;
		this.descricao = descricao;
		this.etapas = etapas;
	}

	public static CargoEnum get(Integer codigo) throws Exception {
		if (codigo != null) {
			for (CargoEnum obj : CargoEnum.values()) {
				if (obj.codigo.equals(codigo)) {
					return obj;
				}
			}
		}
		throw new Exception("TipoGuia informado inválido: " + codigo);
	}

	@Override
	public String getDescricao() {
		return descricao;
	}

	public EtapaAtemdimentoEnum[] getEtapas() {
		return etapas;
	}

	@Override
	public Integer getCodigo() {
		return codigo;
	}

	public static Optional<CargoEnum> obter(final Number codigo) {
		return Optional.of(EnumAttributeUtil.fromCodigoAnyNumber(CargoEnum.class, codigo));
	}

}