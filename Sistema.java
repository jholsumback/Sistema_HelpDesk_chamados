public class Sistema {
    public static void main(String[] args) {
        System.out.println("Bem vindo ao HelpDesk da Unitech");

        // Criando usuário
        Usuario cliente = new Usuario("Edmar", "Edmar@unitech.com");

        // Criando chamado
        Chamado chamado1 = new Chamado(1, "Erro ao acessar o sistema", cliente);

        // Criando técnicos
        Tecnico t1 = new Tecnico("Bob", "bob@unitech.com");
        Especialista e1 = new Especialista("Carol", "carol@unitech.com");

        // Criando o sistema
        HelpDesk sistema = new HelpDesk();
        sistema.registrarChamado(chamado1);
        sistema.ListarChamados();

        // Técnico resolve
        t1.resolverChamado(chamado1);
        sistema.ListarChamados();

        // Bug tenta atacar
        Bug bug = new Bug();
        bug.corromperChamado(chamado1);

        // Especialista resolve um novo chamado
        Chamado chamado2 = new Chamado(2, "Falha crítica no servidor", cliente);
        sistema.registrarChamado(chamado2);
        e1.resolverChamado(chamado2);
        sistema.ListarChamados();
    }
}
