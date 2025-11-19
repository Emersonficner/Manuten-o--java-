package br.com.projtec.aplicacao.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import br.com.projtec.aplicacao.entity.Usuario;
import br.com.projtec.enums.IndSimNaoEnum;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

	@Query("select u from Usuario u where u.indExcluido in (:nao) ORDER BY nroIntUsuario DESC")
	List<Usuario> listaUsuarioAtivo(@Param("nao") IndSimNaoEnum nao);

//	@Query("select u from Usuario u where u.grupo in (:listaGrupos) and u.usuario = :usuario and u.indExcluido in (:nao) ORDER BY nroIntUsuario DESC")
//	List<Usuario> listaUsuarioManutendor(@Param("listaGrupos") List<Grupo> listaGrupos, 
//			                             @Param("usuario") Usuario usuario,
//			                             @Param("nao")IndSimNaoEnum nao);

	@Query("SELECT DISTINCT u FROM Usuario u JOIN FETCH u.grupos gu WHERE gu.grupo IN (SELECT gu2.grupo FROM GrupoUsuario gu2 WHERE gu2.usuario = :usuario) AND u.indExcluido = :indSimNaoEnum")
	List<Usuario> listaSolicitacoesPorGrupos(@Param("usuario") Usuario usuario,
			@Param("indSimNaoEnum") IndSimNaoEnum indSimNaoEnum);

//	@Query("select u from Usuario u where u.grupos in (:listaGrupos) and u.indExcluido = :indSimNaoEnum ORDER BY nroIntUsuario DESC")
//	List<Usuario> listaSolicitacoesPorGrupos(@Param("usuario") Usuario usuario, @Param("indSimNaoEnum") IndSimNaoEnum indSimNaoEnum, @Param("listaGrupos") List<Grupo> listaGrupos);

	Usuario findByUsuario(String usuario);
}
