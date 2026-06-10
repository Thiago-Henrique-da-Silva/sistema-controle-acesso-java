package connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
    private static final String url = "jdbc:mysql://localhost:3306/ControleAcesso";
    private static final String user = "root";
    private static final String password = "senha";

    public static Connection getConnection(){
        try {
            Connection conn = DriverManager.getConnection(url,user,password);
            System.out.println("Conectado com sucesso!");
            return conn;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
