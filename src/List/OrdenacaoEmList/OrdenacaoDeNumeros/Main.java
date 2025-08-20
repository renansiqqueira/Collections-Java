package List.OrdenacaoEmList.OrdenacaoDeNumeros;

public class Main {
    public static void main(String[] args){
        OrdenacaoNumeros on = new OrdenacaoNumeros();
        on.adicionarNumero(1);
        on.adicionarNumero(12);
        on.adicionarNumero(14);
        on.adicionarNumero(11);
        on.adicionarNumero(5);
        on.adicionarNumero(3);

        on.exibirNumeros();

        System.out.println(on.ordenarAscendente());
        System.out.println(on.ordenarDescendente());

        on.exibirNumeros();
    }
}
