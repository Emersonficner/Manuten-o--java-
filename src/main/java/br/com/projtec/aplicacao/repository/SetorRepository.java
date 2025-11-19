package br.com.projtec.aplicacao.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import br.com.projtec.aplicacao.entity.Setor;
import br.com.projtec.enums.IndSimNaoEnum;

public interface SetorRepository extends JpaRepository<Setor, Long> {
	
	@Query("select s from Setor s where s.indExcluido in (:nao)  ORDER BY id DESC")
	List<Setor> listaSetorAtivo(@Param("nao")IndSimNaoEnum nao);

}
