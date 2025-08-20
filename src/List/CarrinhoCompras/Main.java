package List.CarrinhoCompras;

public class Main {
    public static void main(String[] args){
        CarrinhoDeCompras c = new CarrinhoDeCompras();

        c.adicionarItem("iPhone",3499,1);
        c.adicionarItem("Frigobar",500,2);
        c.adicionarItem("Capinha", 10,1);
        c.exibirItens();

        System.out.println("R$" + c.valorTotal());
    }
}
