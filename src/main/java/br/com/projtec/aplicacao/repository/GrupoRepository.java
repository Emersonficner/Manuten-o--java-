package br.com.projtec.aplicacao.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import br.com.projtec.aplicacao.entity.Grupo;
import br.com.projtec.enums.IndSimNaoEnum;

public interface GrupoRepository extends JpaRepository<Grupo, Long> {
	
	@Query("select g from Grupo g where g.indExcluido in (:nao)  ORDER BY id DESC")
	List<Grupo> listaGrupoAtivo(@Param("nao")IndSimNaoEnum nao);

}
