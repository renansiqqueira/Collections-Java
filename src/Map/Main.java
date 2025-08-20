package Map;

import Map.OperacoesBasicas.AgendaContatos;

public class Main {
    public static void main(String[] args) {
        AgendaContatos ac = new AgendaContatos();

        ac.adicionarContato("Renan", 973204508);
        ac.adicionarContato("Rafael", 973204508);
        ac.adicionarContato("Alessandra", 11111111);
        ac.adicionarContato("Alessandra", 94454487);
        ac.adicionarContato("Valentina", 123456789);
        System.out.println(ac.exibirContatos());


        ac.removerContato("Renan");
        System.out.println(ac.exibirContatos());

        System.out.println(ac.pesquisaPorNome("Valentina"));

    }
}
