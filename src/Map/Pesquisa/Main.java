package Map.Pesquisa;

public class Main {
    public static void main(String[] args) {
        EstoqueProdutos estoque = new EstoqueProdutos();

        estoque.adicionarProduto(1 , "Celular",100,10000);
        estoque.adicionarProduto(2 , "Computador",1,3000);
        estoque.adicionarProduto(3 , "Carro",1,125000);
        estoque.adicionarProduto(4 , "Monitor",2,500);
        estoque.exibirProdutos();

        System.out.println("Total em estoque R$" + estoque.calcularValorTotalEstoque());
        System.out.println("Produto mais caro: " + estoque.obterProdutoMaisCaro().getNome());


        System.out.println("Produto mais barato: " + estoque.obterProdutoMaisBarato().getNome());
        estoque.obterProdutoMaiorQuantidadeValorTotalNoEstoque();
    }
}
