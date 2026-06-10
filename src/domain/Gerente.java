package domain;

public class Gerente extends Usuario {

    public Gerente(Long id, String nome, String cpf, int matricula) {
        super(id, nome, cpf, Cargo.GERENTE, matricula);
    }

    public Gerente(String nome, String cpf, int matricula) {
        super(null, nome, cpf, Cargo.GERENTE, matricula);
    }

    @Override
    public boolean permissaoLeRelatorio() {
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
    public boolean permissaoRemoverUsuario() {
        return false;
    }
}
