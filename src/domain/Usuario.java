package domain;

import java.util.Objects;

public abstract class Usuario {
    private Long id;
    private String nome;
    private String cpf;
    private Cargo cargo;
    private int matricula;
    private boolean login = false;

    public Usuario(Long id, String nome, String cpf, Cargo cargo, int matricula) {
        if (nome == null || cpf == null || cargo == null) {
            throw new IllegalArgumentException("argumentos invalidos.");
        }

        if (matricula <= 0) {
            throw new IllegalArgumentException("matricula não pode ser negativo.");
        }

        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.cargo = cargo;
        this.matricula = matricula;
    }

    public abstract boolean permissaoLeRelatorio();
    public abstract boolean permissaoExibirUsuariosLogados();
    public abstract boolean permissaoExibirAcessos();
    public abstract boolean permissaoRemoverUsuario();

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Usuario pessoa = (Usuario) o;
        return matricula == pessoa.matricula;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(matricula);
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", cpf='" + cpf + '\'' +
                ", cargo=" + cargo +
                ", matricula=" + matricula +
                '}';
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public Cargo getCargo() {
        return cargo;
    }

    public void setCargo(Cargo cargo) {
        this.cargo = cargo;
    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public boolean isLogin() {
        return login;
    }

    public void setLogin(boolean login) {
        this.login = login;
    }
}
