package br.com.projtec.aplicacao.DTO;

import java.util.List;

import br.com.projtec.aplicacao.entity.Grupo;
import br.com.projtec.aplicacao.entity.Usuario;

public class GrupoUsuarioDTO {
	
    private Grupo grupo;
    private List<Usuario> usuarios;

    public Grupo getGrupo() {
        return grupo;
    }

    public void setGrupo(Grupo grupo) {
        this.grupo = grupo;
    }

    public List<Usuario> getUsuarios() {
        return usuarios;
    }

    public void setUsuarios(List<Usuario> usuarios) {
        this.usuarios = usuarios;
    }
    @Override
    public String toString() {
        return "GrupoUsuarioDTO{" +
               "grupo=" + grupo +
               ", usuarios=" + usuarios +
               '}';
    }
}

