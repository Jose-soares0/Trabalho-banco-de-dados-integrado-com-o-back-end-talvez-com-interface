package caminhada.sistemaarquivos;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class VisualizacaoDAO {

    public void inserir(Visualizacao v) {
        String sql = "INSERT INTO visualizacoes (id_usuario, id_arquivo) VALUES (?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, v.getIdUsuario());
            stmt.setInt(2, v.getIdArquivo());
            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}