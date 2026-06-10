package service;

import domain.Acesso;
import domain.ListagemUsuarios;
import domain.Usuario;
import exception.*;
import repository.AcessoDAO;
import repository.UsuarioDAO;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class AcessoService {

    public void acessarSistema(Usuario usuario, LocalDate data, LocalTime entrada){
        if(!UsuarioDAO.usuarioExiste(usuario.getMatricula())) {
            throw new UsuarioNaoCadastradoException("usuario não encontrado.");
        }

        if (UsuarioDAO.buscarLogin(usuario)) {
            throw new UsuarioJaLogadoException("este usuario ja esta logado.");
        }

        usuario.setLogin(true);
        UsuarioDAO.atualizarLogin(usuario);
        AcessoDAO.acessarSistema(usuario, data, entrada);
    }

    public void desconectarSistema(Usuario usuario){
        if (!UsuarioDAO.usuarioExiste(usuario.getMatricula())) {
            throw new UsuarioNaoCadastradoException("usuario não encontrado.");
        }

        if (!UsuarioDAO.buscarLogin(usuario)) {
            throw new UsuarioNaoEstaLogadoException("este usuario não esta logado.");
        }

        usuario.setLogin(false);
        UsuarioDAO.atualizarLogin(usuario);
        AcessoDAO.desconectarSistema(usuario);
    }

    public boolean lerRelatorio(Usuario usuario) {
        if (!UsuarioDAO.usuarioExiste(usuario.getMatricula())) {
            throw new UsuarioNaoCadastradoException("usuario não encontrado.");
        }

        if (!usuario.permissaoLeRelatorio()) {
            throw new AcessoNaoPermitido("usuario sem permissão.");
        }

        return true;
    }

    public List<ListagemUsuarios> exibirUsuariosLogados(Usuario usuario) {
        List<ListagemUsuarios> usuariosLogados = AcessoDAO.usuariosLogados();

        if (!UsuarioDAO.usuarioExiste(usuario.getMatricula())) {
            throw new UsuarioNaoCadastradoException("usuario não encontrado.");
        }

        if(usuariosLogados.isEmpty()) {
            throw new ListaUsuariosVaziaException("lista de usuarios vazia.");
        }

        if(!usuario.permissaoExibirUsuariosLogados()) {
            throw new AcessoNaoPermitido("usuario sem permissão.");
        }

        return usuariosLogados;
    }

    public List<ListagemUsuarios> exibirAcessos(Usuario usuario) {
        List<ListagemUsuarios> usuariosLogados = AcessoDAO.listaAcessos();

        if (!UsuarioDAO.usuarioExiste(usuario.getMatricula())) {
            throw new UsuarioNaoCadastradoException("usuario não encontrado.");
        }

        if(usuariosLogados.isEmpty()) {
            throw new ListaUsuariosVaziaException("lista de usuarios vazia.");
        }

        if (!usuario.permissaoExibirAcessos()) {
            throw new AcessoNaoPermitido("usuario sem permissão.");
        }

        return usuariosLogados;
    }
}
