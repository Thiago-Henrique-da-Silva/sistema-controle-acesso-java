package service;

import domain.*;
import exception.AcessoNaoPermitido;
import exception.ListaUsuariosVaziaException;
import exception.UsuarioJaCadastradoException;
import exception.UsuarioNaoCadastradoException;

import java.util.HashMap;
import java.util.Map;

public class UsuarioService {
    private Map<Integer, Usuario> usuarios = new HashMap<>();

    private boolean validarMatricula(int matricula) {
        return usuarios.containsKey(matricula);
    }

    public void cadastrarFuncionario(String nome, String cpf, int matricula) {
        if (validarMatricula(matricula)) {
            throw new UsuarioJaCadastradoException("este usuario já está cadastrado.");
        }

        Usuario usuario = new Funcionario(nome,cpf,matricula);
        usuarios.put(matricula, usuario);
    }

    public void cadastrarGerente(String nome, String cpf, int matricula) {
        if (validarMatricula(matricula)) {
            throw new UsuarioJaCadastradoException("este usuario já está cadastrado.");
        }

        Usuario usuario = new Gerente(nome,cpf,matricula);
        usuarios.put(matricula, usuario);
    }

    public void cadastrarAdministrador(String nome, String cpf, int matricula) {
        if (validarMatricula(matricula)) {
            throw new UsuarioJaCadastradoException("este usuario já está cadastrado.");
        }

        Usuario usuario = new Administrador(nome,cpf,matricula);
        usuarios.put(matricula, usuario);
    }

    public Usuario editarUsuario(Usuario usuarioPrincipal,int matricula) {
        if (!validarMatricula(matricula)) {
            throw new UsuarioNaoCadastradoException("nenhum usuario encontrado.");
        }

        if (!usuarioPrincipal.permissaoEditarUsuario()) {
            throw new AcessoNaoPermitido("usuario sem permissão para acessar.");
        }

        Usuario usuario = usuarios.get(matricula);
        return usuario;
    }

    public Usuario procurarUsuario(int matricula) {
        if (!validarMatricula(matricula)) {
            throw new UsuarioNaoCadastradoException("nenhum usuario encontrado.");
        }

        Usuario usuario = usuarios.get(matricula);
        return usuario;
    }

    public void removerUsuario(Usuario usuarioPrincipal,int matricula) {
        if (!validarMatricula(matricula)) {
            throw new UsuarioNaoCadastradoException("nenhum usuario encontrado.");
        }

        if (!usuarioPrincipal.permissaoRemoverUsuario()) {
            throw new AcessoNaoPermitido("usuario sem permissão para acessar.");
        }

        usuarios.remove(matricula);
    }

    public Map<Integer, Usuario> listarUsuarios() {
        if (usuarios.isEmpty()) {
            throw new ListaUsuariosVaziaException("lista de usuarios vazia.");
        }

        return usuarios;
    }
}
