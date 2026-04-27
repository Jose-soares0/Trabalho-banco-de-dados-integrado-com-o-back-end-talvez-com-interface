package caminhada.sistemaarquivos;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.PreparedStatement;

public class ArquivoDao {

    public void inserir(Arquivo a) {
        String sql = "INSERT INTO arquivos (nome, tipo, id_usuario) VALUES (?, ?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, a.getNome());
            stmt.setString(2, a.getTipo());
            stmt.setInt(3, a.getIdUsuario());
            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void listar() {
    String sql = "SELECT * FROM arquivos";

    try (Connection conn = Conexao.conectar();
         PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {

        while (rs.next()) {
            System.out.println(
                "ID: " + rs.getInt("id_arquivo") +
                " | Nome: " + rs.getString("nome") +
                " | Tipo: " + rs.getString("tipo") +
                " | ID Usuário: " + rs.getInt("id_usuario")
            );
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}
}