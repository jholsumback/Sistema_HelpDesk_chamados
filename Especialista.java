public class Especialista extends Usuario {
    public Especialista(String nome, String email) {
        super(nome, email);
    }

    // Polimorfismo
    public void resolverChamado(Chamado chamado) {
        System.out.println(getNome() + " Analisou profundamento e resolveu o chamado critico");
        chamado.fecharChamado();
    }

}
