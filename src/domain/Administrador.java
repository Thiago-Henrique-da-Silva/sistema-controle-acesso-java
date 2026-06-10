package domain;

public class Administrador extends Usuario {

    public Administrador(Long id, String nome, String cpf, int matricula) {
        super(id, nome, cpf, Cargo.ADMINISTRADOR, matricula);
    }

    public Administrador(String nome, String cpf, int matricula) {
        super(null, nome, cpf, Cargo.ADMINISTRADOR, matricula);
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
        return true;
    }
}
