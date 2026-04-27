package caminhada.sistemaarquivos;
import java.sql.Timestamp;

public class Visualizacao {
    private int id;
    private Timestamp data;
    private int idUsuario;
    private int idArquivo;

    public Visualizacao() {}

    public Visualizacao(int idUsuario, int idArquivo) {
        this.idUsuario = idUsuario;
        this.idArquivo = idArquivo;
    }

   public int getIdUsuario() {
    return idUsuario;
}

public int getIdArquivo() {
    return idArquivo;
}
}