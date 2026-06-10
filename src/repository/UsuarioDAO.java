package repository;

import connection.Conexao;
import domain.Administrador;
import domain.Funcionario;
import domain.Gerente;
import domain.Usuario;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    public static void cadastrarUsuario(Usuario usuario) {
        String sql = "INSERT INTO Usuarios(nome, cpf, cargo, matricula, login) VALUES (?, ?, ?, ?, ?) ";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getCpf());
            stmt.setString(3, usuario.getCargo().name());
            stmt.setInt(4, usuario.getMatricula());
            stmt.setBoolean(5, usuario.isLogin());
            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    usuario.setId(rs.getLong(1));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void removerUsuario(int matricula) {
        String sql = "DELETE FROM Usuarios WHERE matricula = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1,matricula);
            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static Usuario procurarUsuario(int matricula) {
        String sql = "SELECT * FROM Usuarios WHERE matricula = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, matricula);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Long id = rs.getLong("id");
                    String nome = rs.getString("nome");
                    String cpf = rs.getString("cpf");
                    int matricula1 = rs.getInt("matricula");
                    String cargo = rs.getString("cargo");

                    Usuario usuario = switch (cargo) {
                        case "FUNCIONARIO" -> new Funcionario(id, nome, cpf, matricula1);
                        case "GERENTE" -> new Gerente(id, nome, cpf, matricula1);
                        case "ADMINISTRADOR" -> new Administrador(id, nome, cpf, matricula1);
                        default -> throw new IllegalArgumentException("cargo inválido");
                    };

                    return usuario;
                }

                return null;
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static List<Usuario> listarUsuarios() {
        String sql = "SELECT nome, cpf, cargo, matricula FROM Usuarios";
        List<Usuario> usuarios = new ArrayList<>();

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while(rs.next()) {
                Long id = rs.getLong("id");
                String nome = rs.getString("nome");
                String cpf = rs.getString("cpf");
                String cargo = rs.getString("cargo");
                int matricula = rs.getInt("matricula");

                Usuario usuario = switch (cargo) {
                    case "FUNCIONARIO" -> (new Funcionario(id, nome, cpf, matricula));
                    case "GERENTE" -> (new Gerente(id, nome, cpf, matricula));
                    case "ADMINISTRADOR" -> (new Administrador(id, nome, cpf, matricula));
                    default -> throw new IllegalArgumentException ("cargo invalido");
                };

                usuarios.add(usuario);
            }

            return usuarios;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public static boolean usuarioExiste(int matricula) {
        String sql = "SELECT * FROM Usuarios WHERE matricula = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, matricula);

            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void atualizarLogin(Usuario usuario) {
        String sql = "UPDATE Usuarios SET login = ? WHERE matricula = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setBoolean(1, usuario.isLogin());
            stmt.setInt(2, usuario.getMatricula());
            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static boolean buscarLogin(Usuario usuario) {
        String sql = "SELECT login FROM Usuarios WHERE matricula = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, usuario.getMatricula());

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getBoolean("login");
                }

                return false;
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}
