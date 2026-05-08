package service;

import domain.Acesso;
import domain.Cargo;
import domain.Usuario;
import exception.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class AcessoService {
    private List<Acesso> acessos = new ArrayList<>();
    private Set<Usuario> usuariosLogados = new HashSet<>();

    public void acessarSistema(Usuario usuario, LocalDate data, LocalTime entrada){
        Acesso acesso = new Acesso(usuario,data,entrada);

        if(usuariosLogados.contains(usuario)) {
            throw new UsuarioJaLogadoException("este usuario ja esta logado.");
        }

        acessos.add(acesso);
        usuariosLogados.add(usuario);
    }

    public void desconectarSistema(Usuario usuario, LocalTime saida){
        if (!usuariosLogados.contains(usuario)) {
            throw new UsuarioNaoEstaLogadoException("este usuario não esta logado.");
        }

        for (Acesso acesso : acessos) {
            if (acesso.getUsuario().equals(usuario)) {
                acesso.setSaida(saida);
            }
        }

        usuariosLogados.remove(usuario);
    }

    public boolean lerRelatorio(Usuario usuario) {
        if (!usuariosLogados.contains(usuario)) {
            throw new UsuarioNaoEstaLogadoException("faça login para acessar esta função.");
        }

        if(!usuario.permissaoLerelatorio()) {
            throw new AcessoNaoPermitido("usuario sem permissão para acessar");
        }

        return true;
    }

    public Set<Usuario> exibirUsuariosLogados(Usuario usuario) {
        if (!usuariosLogados.contains(usuario)) {
            throw new UsuarioNaoEstaLogadoException("faça login para acessar esta função.");
        }

        if(!usuario.permissaoExibirUsuariosLogados()) {
            throw new AcessoNaoPermitido("usuario sem permissão para acessar");
        }

        return usuariosLogados;
    }

    public List<Acesso> exibirAcessos(Usuario usuario) {
        if (!usuariosLogados.contains(usuario)) {
            throw new UsuarioNaoEstaLogadoException("faça login para acessar esta função.");
        }

        if (!usuario.permissaoExibirAcessos()) {
            throw new AcessoNaoPermitido("usuario sem permissão para acessar");
        }

        if (acessos.isEmpty()) {
            throw new ListaAcessosVaziaException("registro de acessos vazia.");
        }



        return acessos;
    }
}
