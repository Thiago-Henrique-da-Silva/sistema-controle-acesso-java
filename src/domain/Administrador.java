package domain;

public class Administrador extends Usuario {

    public Administrador(String nome, String cpf, int matricula) {
        super(nome, cpf, Cargo.ADMINISTRADOR, matricula);
    }

    @Override
    public boolean permissaoLerelatorio() {
        return true;
    }

    @Override
    public boolean permissaoExibirUsuariosLogados() {
        return true;
    }

    @Override
    public boolean permissaoExibirAcessos() {
        return true;
    }

    @Override
    public boolean permissaoEditarUsuario() {
        return true;
    }

    @Override
    public boolean permissaoRemoverUsuario() {
        return true;
    }
}
