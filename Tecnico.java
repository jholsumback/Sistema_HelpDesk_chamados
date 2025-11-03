public class Tecnico extends Usuario {
    public Tecnico(String nome, String email) {
        super(nome, email); // Chama o construtor da classe mãe
    }

    // Polimorfismo
    public void resolverChamado(Chamado chamado) {
        System.out.println(getNome() + " Resolveu o chamado de forma básica.");
        chamado.fecharChamado();
    }

}
