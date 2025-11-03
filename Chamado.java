public class Chamado {
    private int id;
    private String descricao;
    private String status;
    private Usuario usuario;

    // Construtor
    public Chamado(int id, String descricao, Usuario usuario) {
        this.id = id;
        this.descricao = descricao;
        this.usuario = usuario;
        this.status = "Aberto";

    }

    public void fecharChamado() {
        this.status = "Fechado";

    }

    public String getResumo() {
        return "Chamado #" + id + " - " + descricao + " [" + status + "] " + "(Usuario: " + usuario.getNome() + ")";
    }

}
