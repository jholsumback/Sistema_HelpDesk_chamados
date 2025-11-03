public class Usuario {
    private String nome;
    private String email;

    // Construtor
    public Usuario(String nome, String email) {
        this.nome = nome;
        this.email = email;
    }

    // Método Get (Acesso)
    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

}
