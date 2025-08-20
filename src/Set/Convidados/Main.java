package Set.Convidados;

public class Main {
    public static void main(String[] args) {
        ConjuntoConvidados cc = new ConjuntoConvidados();

        cc.adicionarConvidado("Renan", 2);
        cc.adicionarConvidado("Renan", 2);
        cc.adicionarConvidado("Renan", 1);
        cc.adicionarConvidado("Rafael", 3);
        cc.adicionarConvidado("Vinicius", 5);
        cc.adicionarConvidado("Valentina", 4);

        cc.exibirConvidados();

        cc.removerConvidadoPorCodigoConvite(2);
        cc.exibirConvidados();
        System.out.println("Numero de convidados: " + cc.contarConvidados());

    }
}
