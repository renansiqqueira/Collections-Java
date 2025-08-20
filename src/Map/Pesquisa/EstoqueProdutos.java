package Map.Pesquisa;

import java.util.HashMap;
import java.util.Map;

public class EstoqueProdutos {
    Map<Integer, Produto> produtoMap;

    public EstoqueProdutos() {
        this.produtoMap = new HashMap<>();
    }


    public void adicionarProduto(Integer cod, String nome, int quantidade, double preco) {
        produtoMap.put(cod, new Produto(nome, quantidade, preco));
    }

    public void exibirProdutos() {
        System.out.println(produtoMap);
    }

    public double calcularValorTotalEstoque() {
        double totalEstoque = 0;
        if (!produtoMap.isEmpty()) {
            for (Produto p : produtoMap.values()) {
                totalEstoque += p.getPreco() * p.getQuantidade();
            }
        }
        return totalEstoque;
    }

    public Produto obterProdutoMaisCaro() {
        Produto produtoMaisCaro = null;
        double maiorValor = Double.MIN_VALUE;
        for (Produto p : produtoMap.values()) {
            if (p.getPreco() > maiorValor) {
                produtoMaisCaro = p;
                maiorValor = p.getPreco();
            }
        }
        return produtoMaisCaro;
    }

    public Produto obterProdutoMaisBarato() {
        Produto produtoMaisBarato = null;
        double menorValor = Double.MAX_VALUE;
        for (Produto p : produtoMap.values()) {
            if (p.getPreco() < menorValor) {
                produtoMaisBarato = p;
                menorValor = p.getPreco();
            }
        }
        return produtoMaisBarato;
    }

    public Produto obterProdutoMaiorQuantidadeValorTotalNoEstoque() {
        double valorProdutoMaisInvestido = Double.MIN_VALUE;
        Produto produto = null;

        for (Map.Entry<Integer, Produto> entry : produtoMap.entrySet()) {
            double valorProdutoAtual = entry.getValue().getPreco() * entry.getValue().getQuantidade();
            if (valorProdutoMaisInvestido < valorProdutoAtual) {
                valorProdutoMaisInvestido = valorProdutoAtual;
                produto = entry.getValue();
            }
        }
        return produto;
    }
}
