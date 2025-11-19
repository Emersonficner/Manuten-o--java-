package br.com.projtec.aplicacao.controller;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import br.com.projtec.aplicacao.entity.Usuario;
import br.com.projtec.aplicacao.repository.UsuarioRepository;
import br.com.projtec.aplicacao.security.JwtTokenUtil;
import br.com.projtec.aplicacao.security.JwtUserDetailsService;
import br.com.projtec.aplicacao.security.requests.JwtRequest;


@CrossOrigin
@RestController
public class JwtAuthenticateControllers {

	private List<Usuario> usuarios = new ArrayList<>();
	private String token;
	private Long id;
	
	@Autowired
	private UsuarioRepository repository;

//	@Autowired
//	private PasswordEncoder passwordEncoder;
	
	@Autowired
	private JwtUserDetailsService jwtUserDetailService;
	
	@Autowired
	private JwtTokenUtil jwtTokenUtil;
	
	@Autowired
	private AuthenticationManager authenticationManager;
			
	@CrossOrigin
	@RequestMapping(value = "/login", method = RequestMethod.POST)
	public Optional<Usuario> createAuthenticeToken(@RequestBody JwtRequest authenticateRequest) throws Exception {
		usuarios = repository.findAll();
		for (Usuario usuario : usuarios) {
			if (usuario.getUsuario().equals(authenticateRequest.getNome())) {
		       	authenticate(authenticateRequest.getNome(), authenticateRequest.getSenha());
				final UserDetails userDetails = jwtUserDetailService
						.loadUserByUsername(authenticateRequest.getNome());
				this.token = jwtTokenUtil.generateToken(userDetails);
				this.id = usuario.getNroIntUsuario();
				Optional<Usuario> obj = null;
				obj = repository.findById(this.id);
				obj.orElseThrow().setToken(token);
				obj.orElseThrow().setSenha("");
				return obj;
				
			}
		}
		this.id = (long) 1;
		Optional<Usuario> obj = null;
		obj = repository.findById(this.id);
		obj.orElseThrow().setToken(null);
		obj.orElseThrow().setNroIntUsuario(null);
		obj.orElseThrow().setSenha("");
		obj.orElseThrow().setUsuario("");
		obj.orElseThrow().setCargo(null);
		return obj;
	}
	
	private void authenticate(String username, String password) throws Exception {
		
		try {
			authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(username, password));

		} catch (DisabledException e) {

			throw new Exception("USER_DISABLED", e);

		} catch (BadCredentialsException e) {

			throw new Exception("INVALID_CREDENTIALS", e);
		}
	}
}