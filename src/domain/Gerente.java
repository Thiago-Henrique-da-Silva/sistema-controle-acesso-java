package domain;

public class Gerente extends Usuario {

    public Gerente(String nome, String cpf, int matricula) {
        super(nome, cpf, Cargo.GERENTE, matricula);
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
        return false;
    }

    @Override
    public boolean permissaoRemoverUsuario() {
        return false;
    }
}
