package br.com.projtec.aplicacao.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import br.com.projtec.aplicacao.entity.GrupoUsuario;
import br.com.projtec.enums.IndSimNaoEnum;

public interface GrupoUsuarioRepository extends JpaRepository<GrupoUsuario, Long> {

	@Query("select g from Grupo g where g.indExcluido in (:nao)  ORDER BY id DESC")
	List<GrupoUsuario> listaGrupoAtivo(@Param("nao") IndSimNaoEnum nao);

	@Query("SELECT CASE WHEN COUNT(g) > 0 THEN TRUE ELSE FALSE END " + "FROM GrupoUsuario g "
			+ "WHERE g.grupo.id = :grupoId " + "AND g.usuario.id = :usuarioId")
	boolean existsByGrupoIdAndUsuarioId(@Param("grupoId") Long grupoId, @Param("usuarioId") Long usuarioId);

}
