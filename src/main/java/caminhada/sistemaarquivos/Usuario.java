package caminhada.sistemaarquivos;
public class Usuario {
    private int id;
    private String nome;
    private String email;

    public Usuario() {}

    public Usuario(String nome, String email) {
        this.nome = nome;
        this.email = email;
    }

    public String getNome() {
    return nome;
}

public String getEmail() {
    return email;
}
}