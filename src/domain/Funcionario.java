package domain;

public class Funcionario extends Usuario {

    public Funcionario(String nome, String cpf, int matricula) {
        super(nome, cpf, Cargo.FUNCIONARIO, matricula);
    }

    @Override
    public boolean permissaoLerelatorio() {
        return true;
    }

    @Override
    public boolean permissaoExibirUsuariosLogados() {
        return false;
    }

    @Override
    public boolean permissaoExibirAcessos() {
        return false;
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
