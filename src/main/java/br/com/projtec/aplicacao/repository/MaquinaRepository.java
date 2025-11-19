package br.com.projtec.aplicacao.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import br.com.projtec.aplicacao.entity.Maquina;
import br.com.projtec.aplicacao.entity.Setor;
import br.com.projtec.enums.IndSimNaoEnum;
import br.com.projtec.enums.StatusMaquina;

public interface MaquinaRepository extends JpaRepository<Maquina, Long> {
	
	@Query("select m from Maquina m where m.indExcluido in (:nao) AND m.status <> :emManutencao ORDER BY id DESC")
	List<Maquina> listaMaquinaAtivo(@Param("nao")IndSimNaoEnum nao,@Param("emManutencao") StatusMaquina emManutencao);
	
	@Query("SELECT m FROM Maquina m WHERE m.indExcluido = :nao AND m.setor = :setor AND m.status <> :emManutencao ORDER BY m.id DESC")
	List<Maquina> maquinaPorSetor(@Param("setor") Setor setor, @Param("nao") IndSimNaoEnum nao, @Param("emManutencao") StatusMaquina emManutencao);
	
	@Query("SELECT m FROM Maquina m WHERE m.indExcluido = :nao ORDER BY m.id DESC")
	List<Maquina> maquinaPorSetor( @Param("nao") IndSimNaoEnum nao);

	@Query("SELECT COUNT(m) AS totalMaquinas, COUNT(CASE WHEN m.status = :emManutencao THEN 1 END) AS maquinasEmManutencao FROM Maquina m WHERE m.indExcluido = :nao")
	Map<String, Long> contarMaquinasPorSetor( @Param("nao") IndSimNaoEnum nao, @Param("emManutencao") StatusMaquina emManutencao);


}
