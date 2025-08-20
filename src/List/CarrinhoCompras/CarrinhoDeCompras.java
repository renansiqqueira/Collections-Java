package List.CarrinhoCompras;

import java.util.ArrayList;
import java.util.List;

public class CarrinhoDeCompras {
    List<Item> itemList;

    public CarrinhoDeCompras() {
        itemList = new ArrayList<>();
    }

    public void adicionarItem(String nome, double preco, int quantidade) {
        itemList.add(new Item(nome, preco, quantidade));
    }

    public void removerItem(String nome) {
        List<Item> itensARemover = new ArrayList<>();
        if (!(itemList.isEmpty())) {
            for (Item i : itemList) {
                if (i.getNome().equalsIgnoreCase(nome)) {
                    itensARemover.add(i);
                }
            }
            itemList.removeAll(itensARemover);
        } else {
            System.out.println("Lista vazia");
        }
    }

    public double valorTotal() {
        double total = 0;
        if (!(itemList.isEmpty())) {
            for (Item i : itemList) {
                total += i.getPreco() * i.getQuantidade();
            }
            return total;
        } else {
            throw new RuntimeException("A lista está vazia");
        }
    }

    public void exibirItens() {
        if (!(itemList.isEmpty())) {
            System.out.println(this.itemList);
        } else {
            System.out.println("A lista está vazia");
        }
    }
}