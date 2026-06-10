package domain;

public class Funcionario extends Usuario {

    public Funcionario(Long id, String nome, String cpf, int matricula) {
        super(id, nome, cpf, Cargo.FUNCIONARIO, matricula);
    }

    public Funcionario(String nome, String cpf, int matricula) {
        super(null, nome, cpf, Cargo.FUNCIONARIO, matricula);
    }

    @Override
    public boolean permissaoLeRelatorio() {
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
    public boolean permissaoRemoverUsuario() {
        return false;
    }
}
