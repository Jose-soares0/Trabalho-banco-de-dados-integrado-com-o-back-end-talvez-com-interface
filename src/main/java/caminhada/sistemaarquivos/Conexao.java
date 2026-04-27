package caminhada.sistemaarquivos;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

    private static final String URL = "jdbc:postgresql://localhost:5432/sistema_arquivos";
    private static final String USER = "postgres";
    private static final String PASSWORD = "jose1090"; // coloque sua senha

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}