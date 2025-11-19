package br.com.projtec.aplicacao.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import br.com.projtec.aplicacao.entity.HistoricoDeSolicitacao;
import br.com.projtec.enums.EtapaAtemdimentoEnum;

public interface HistoricoSolicitacaoRepository extends JpaRepository<HistoricoDeSolicitacao, Long> {
	
//	@Query("select p from Pedido p join p.user u where u.username = :username and p.status = :status")
//	List<Pedido> findByPermicao(@Param("status")CargoEnum status, @Param("username")String username);

	@Query("select s from HistoricoDeSolicitacao s where s.etapa in (:listaCodEtapas) ORDER BY dthInclusao DESC ")
	List<HistoricoDeSolicitacao> listaSolicitacaoPorCargo(@Param("listaCodEtapas")EtapaAtemdimentoEnum[] listaCodEtapas);
		
	@Query("SELECT h FROM HistoricoDeSolicitacao h WHERE h.nroSolicitacao.nroIntSolicitacao = :id ORDER BY h.dthInclusao DESC")
	List<HistoricoDeSolicitacao> buscaHistoricoPorSolicitacao(@Param("id") Long id);
	
	@Query("SELECT h FROM HistoricoDeSolicitacao h WHERE h.maquina.id = :id ORDER BY h.dthInclusao DESC")
	List<HistoricoDeSolicitacao> buscaHistoricoPorMaquina(@Param("id") Long id);

	
}
