package br.com.projtec.aplicacao.security;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import br.com.projtec.aplicacao.entity.Usuario;
import br.com.projtec.aplicacao.repository.UsuarioRepository;

@Service
public class JwtUserDetailsService implements UserDetailsService {

	@Autowired
	private UsuarioRepository repository;

	private List<Usuario> usuario = new ArrayList<>();
	private String nome;
	private String senha;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		setUsuario(repository.findAll());
		for (Usuario usuario : this.getUsuario()) {
			if (usuario.getUsuario().equals(username)) {
				this.nome = usuario.getUsuario();
				this.senha = usuario.getSenha();
			}
		}
		return new User(this.nome, this.senha, new ArrayList<>());
	}

	public List<Usuario> getUsuario() {
		return usuario ;
}

	public void setUsuario(List<Usuario> usuario) {
		this.usuario = usuario;
	}

}
