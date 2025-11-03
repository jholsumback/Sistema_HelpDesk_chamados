import java.util.ArrayList;
import java.util.List;

public class HelpDesk {
    private List<Chamado> chamados;

    public HelpDesk() {
        chamados = new ArrayList<>();
    }

    public void registrarChamado(Chamado c) {
        chamados.add(c);
    }

    public void ListarChamados() {
        System.out.println("\n=== chamados no Sistema ===");
        for (Chamado c : chamados) {
            System.out.println(c.getResumo());
        }

    }

}
