public class Bug {
    public void corromperChamado(Chamado c) {
        System.out.println("\nO Bug sombrio tentou corromper o chamado: " + c.getResumo());
        System.out.println("Mas os atributos são privados! O encapsulamento protegeu o sistema");
    }
}
