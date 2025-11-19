package br.com.projtec.aplicacao.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import br.com.projtec.aplicacao.entity.Grupo;
import br.com.projtec.aplicacao.entity.SolicitacaoDeManutencao;
import br.com.projtec.aplicacao.entity.Usuario;
import br.com.projtec.enums.EtapaAtemdimentoEnum;
import br.com.projtec.enums.IndSimNaoEnum;
import br.com.projtec.enums.TipoManutencaoEnum;

public interface SolicitacaoDeManutencaoRepository extends JpaRepository<SolicitacaoDeManutencao, Long> {

	@Query("select s from SolicitacaoDeManutencao s where  s.indExcluido = :indSimNaoEnum and s.etapa!= 31 and s.usuario = :usuario ORDER BY prioridade DESC")
	List<SolicitacaoDeManutencao> listaSolicitacoesPorGrupos(@Param("usuario") Usuario usuario,
			@Param("indSimNaoEnum") IndSimNaoEnum indSimNaoEnum);

	@Query("select s from SolicitacaoDeManutencao s where  s.indExcluido = :indSimNaoEnum and s.etapa!= 31 and s.usuarioAtual = :usuario ORDER BY prioridade DESC")
	List<SolicitacaoDeManutencao> listaSolicitacoesPorGruposs(@Param("usuario") Usuario usuario,
			@Param("indSimNaoEnum") IndSimNaoEnum indSimNaoEnum);

	@Query("select s from SolicitacaoDeManutencao s where s.grupo in (:listaGrupos) and s.etapa!= 31 and s.indExcluido = :indSimNaoEnum or s.usuario = :usuario ORDER BY prioridade DESC")
	List<SolicitacaoDeManutencao> listaSolicitacoesPorGrupo(@Param("listaGrupos") List<Grupo> listaGrupos,
			@Param("usuario") Usuario usuario, @Param("indSimNaoEnum") IndSimNaoEnum indSimNaoEnum);
	
	@Query("select s from SolicitacaoDeManutencao s where CURRENT_DATE>=s.dthEntregaSolicitada and s.indExcluido = :indSimNaoEnum")
	List<SolicitacaoDeManutencao> solicitacaoAtrasado(@Param("indSimNaoEnum")IndSimNaoEnum indSimNaoEnum);
	
	@Query("select s from SolicitacaoDeManutencao s where s.indExcluido = :indSimNaoEnum")
	List<SolicitacaoDeManutencao> buscaDados(@Param("indSimNaoEnum")IndSimNaoEnum indSimNaoEnum);
	//@Query("select s from SolicitacaoDeManutencao s where s.etapa=31 and s.dthFim>=:dataInicioMes and s.indExcluido = :indSimNaoEnum")
	//List<SolicitacaoDeManutencao> solicitacaoPorMes(@Param("indSimNaoEnum")IndSimNaoEnum indSimNaoEnum,@Param("dataInicioMes") LocalDateTime dataInicioMes);
	@Query("SELECT COUNT(s) FROM SolicitacaoDeManutencao s WHERE s.etapa = 31 AND s.dthFim >= :dataInicioMes AND s.indExcluido = :indSimNaoEnum")
	Long contarOrdensFinalizadasNoMes(@Param("indSimNaoEnum") IndSimNaoEnum indSimNaoEnum, @Param("dataInicioMes") LocalDateTime dataInicioMes);
	
	@Query("SELECT COUNT(s) FROM SolicitacaoDeManutencao s WHERE s.etapa <> 31 AND s.indExcluido = :indSimNaoEnum")
	Long contarSolicitacoesEmAberto(@Param("indSimNaoEnum") IndSimNaoEnum indSimNaoEnum);
	
	@Query("SELECT COUNT(s) FROM SolicitacaoDeManutencao s WHERE s.etapa <> 31 AND s.indExcluido = :indSimNaoEnum AND s.tipoManutencao = :tipoManutencaoEnum")
	Long contarSolicitacoesEmAbertoPorTipoManutencao(@Param("indSimNaoEnum") IndSimNaoEnum indSimNaoEnum, @Param("tipoManutencaoEnum") TipoManutencaoEnum tipoManutencaoEnum);

	@Query("SELECT COUNT(s) FROM SolicitacaoDeManutencao s WHERE s.indExcluido = :indSimNaoEnum AND s.etapa = :etapaAtemdimentoEnum")
	Long contarSolicitacoesEmAbertoPorEtapa(@Param("indSimNaoEnum") IndSimNaoEnum indSimNaoEnum, @Param("etapaAtemdimentoEnum") EtapaAtemdimentoEnum etapaAtemdimentoEnum);
	
	@Query("select s from SolicitacaoDeManutencao s where s.indExcluido = :indSimNaoEnum AND s.etapa = :etapaAtemdimentoEnum")
	List<SolicitacaoDeManutencao> solicitacaoEmAtendimento(@Param("indSimNaoEnum")IndSimNaoEnum indSimNaoEnum , @Param("etapaAtemdimentoEnum")EtapaAtemdimentoEnum etapaAtemdimentoEnum);
}
