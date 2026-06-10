package repository;

import connection.Conexao;
import domain.Acesso;
import domain.Usuario;
import domain.ListagemUsuarios;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class AcessoDAO {

    public static void acessarSistema(Usuario usuario, LocalDate data, LocalTime entrada){
        String sql = "INSERT INTO Acessos (usuario_id, data, entrada) VALUES (?, ?, ?)";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1,usuario.getId());
            stmt.setDate(2, Date.valueOf(data));
            stmt.setTime(3, Time.valueOf(entrada));
            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void desconectarSistema(Usuario usuario){
        String sql = "UPDATE Acessos SET saida =? WHERE usuario_id = ? AND saida IS NULL";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setTime(1, Time.valueOf(LocalTime.now()));
            stmt.setLong(2, usuario.getId());
            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static List<ListagemUsuarios> usuariosLogados() {
        String sql = "SELECT u.nome, u.matricula, a.entrada FROM Acessos AS a " +
                     "JOIN Usuarios AS u ON a.usuario_id = u.id " +
                     "WHERE u.login = true";
        List<ListagemUsuarios> listagemUsuariosLogados = new ArrayList<>();

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                listagemUsuariosLogados.add(new ListagemUsuarios(
                        rs.getString("nome"),
                        rs.getInt("matricula"),
                        rs.getTime("entrada").toLocalTime()
                ));
            }

            return listagemUsuariosLogados;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static List<ListagemUsuarios> listaAcessos() {
        String sql = "SELECT u.nome, u.matricula, a.data, a.entrada, a.saida FROM Acessos AS a " +
                     "JOIN Usuarios AS u ON a.usuario_id = u.id";
        List<ListagemUsuarios> listagemUsuariosLogados = new ArrayList<>();

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Time saidaTime = rs.getTime("saida");
                listagemUsuariosLogados.add(new ListagemUsuarios(
                        rs.getString("nome"),
                        rs.getInt("matricula"),
                        rs.getDate("data").toLocalDate(),
                        rs.getTime("entrada").toLocalTime(),
                        saidaTime != null ? saidaTime.toLocalTime() : null
                ));
            }

            return listagemUsuariosLogados;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static boolean autenticarUsuario(Usuario usuario){
        String sql = "SELECT * FROM Usuarios WHERE matricula = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1,usuario.getMatricula());

            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
