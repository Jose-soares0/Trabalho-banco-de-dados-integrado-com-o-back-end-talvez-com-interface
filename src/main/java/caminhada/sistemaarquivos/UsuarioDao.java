
package caminhada.sistemaarquivos;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.PreparedStatement;

public class UsuarioDao {

    public void inserir(Usuario u) {
        String sql = "INSERT INTO usuarios (nome, email) VALUES (?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, u.getNome());
            stmt.setString(2, u.getEmail());
            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void listar() {
    String sql = "SELECT * FROM usuarios";

    try (Connection conn = Conexao.conectar();
         PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {

        while (rs.next()) {
            System.out.println(
                "ID: " + rs.getInt("id_usuario") +
                " | Nome: " + rs.getString("nome") +
                " | Email: " + rs.getString("email")
            );
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}
}