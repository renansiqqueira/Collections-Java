package Set.Pesquisa.AgendaDeContatos;

public class Main {
    public static void main(String[] args) {
        AgendaContatos ac = new AgendaContatos();

        ac.adicionarContato("Renan", 973204508);
        ac.adicionarContato("Alessandra", 973204508);
        ac.adicionarContato("Renan", 973204444);
        ac.adicionarContato("Maria", 974202552);

        ac.exibirContatos();

        ac.pesquisaPorNome("Maria");
        ac.atualizarNumeroContato("Alessandra",964454487);
        ac.pesquisaPorNome("Maria");

        ac.exibirContatos();
    }


}
