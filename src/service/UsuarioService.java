package service;

import domain.*;
import exception.AcessoNaoPermitido;
import exception.ListaUsuariosVaziaException;
import exception.UsuarioJaCadastradoException;
import exception.UsuarioNaoCadastradoException;
import repository.UsuarioDAO;
import java.util.List;

public class UsuarioService {

    public void cadastrarFuncionario(String nome, String cpf, int matricula) {
        if (UsuarioDAO.usuarioExiste(matricula)) {
            throw new UsuarioJaCadastradoException("este usuario já está cadastrado.");
        }

        Usuario usuario = new Funcionario(nome,cpf,matricula);
        UsuarioDAO.cadastrarUsuario(usuario);
    }

    public void cadastrarGerente(String nome, String cpf, int matricula) {
        if (UsuarioDAO.usuarioExiste(matricula)) {
            throw new UsuarioJaCadastradoException("este usuario já está cadastrado.");
        }

        Usuario usuario = new Gerente(nome,cpf,matricula);
        UsuarioDAO.cadastrarUsuario(usuario);
    }

    public void cadastrarAdministrador(String nome, String cpf, int matricula) {
        if (UsuarioDAO.usuarioExiste(matricula)) {
            throw new UsuarioJaCadastradoException("este usuario já está cadastrado.");
        }

        Usuario usuario = new Administrador(nome,cpf,matricula);
        UsuarioDAO.cadastrarUsuario(usuario);
    }

    public Usuario procurarUsuario(int matricula) {
        if (!UsuarioDAO.usuarioExiste(matricula)) {
            throw new UsuarioNaoCadastradoException("nenhum usuario encontrado.");
        }

        Usuario usuario = UsuarioDAO.procurarUsuario(matricula);
        return usuario;
    }

    public void removerUsuario(int matriculaPrincipal,int matriculaRemover) {
        if(!UsuarioDAO.usuarioExiste(matriculaPrincipal)) {
            throw new UsuarioNaoCadastradoException("nenhum usuario encontrado.");
        }

        Usuario usuario = UsuarioDAO.procurarUsuario(matriculaPrincipal);

        if(!usuario.permissaoRemoverUsuario()) {
            throw new AcessoNaoPermitido("usuario sem permissão.");
        }

        if(!UsuarioDAO.usuarioExiste(matriculaRemover)) {
            throw new UsuarioNaoCadastradoException("nenhum usuario encontrado.");
        }

        UsuarioDAO.removerUsuario(matriculaRemover);
    }

    public List<Usuario> listarUsuarios() {
        List<Usuario> usuarios = UsuarioDAO.listarUsuarios();

        if  (usuarios.isEmpty()) {
            throw new ListaUsuariosVaziaException("lista de usuarios vazia");
        }

        return usuarios;
    }
}
