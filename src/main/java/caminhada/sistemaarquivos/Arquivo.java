package caminhada.sistemaarquivos;
public class Arquivo {
    private int id;
    private String nome;
    private String tipo;
    private int idUsuario;

    public Arquivo() {}

    public Arquivo(String nome, String tipo, int idUsuario) {
        this.nome = nome;
        this.tipo = tipo;
        this.idUsuario = idUsuario;
    }

   public String getNome() {
    return nome;
}

public String getTipo() {
    return tipo;
}

public int getIdUsuario() {
    return idUsuario;
}
}