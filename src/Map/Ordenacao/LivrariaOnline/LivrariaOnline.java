package Map.Ordenacao.LivrariaOnline;

import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.TreeMap;

public class LivrariaOnline {
    private Map<String, Livro> livrosMap;

    public LivrariaOnline() {
        this.livrosMap = new HashMap<>();
    }

    public void adicionarLivro(String link, String title, String author, double price) {
        livrosMap.put(link, new Livro(title, author, price));
    }

    public void removerLivro(String title) {
        if (!livrosMap.isEmpty()) {
            for (Map.Entry<String, Livro> entry : livrosMap.entrySet()) {
                if (entry.getValue().getTitle().equalsIgnoreCase(title)) {
                    livrosMap.remove(entry.getKey());
                    break;
                }
            }
        } else {
            throw new NoSuchElementException("Não há livros para exibir");
        }
    }

    public void exibirLivrosOrdenadosPorPreco() {
        Map<String, Livro> livrosTreeMap = new TreeMap<>(livrosMap);
        if (!livrosTreeMap.isEmpty()) {
            for (Map.Entry<String, Livro> entry : livrosTreeMap.entrySet()) {
                System.out.println(entry.getValue());
            }
        } else {
            throw new NoSuchElementException("Não há livros para exibir");
        }
    }

    public Map<String, Livro> pesquisarLivrosPorAutor(String author) {
        Map<String, Livro> livrosPorAutor = new HashMap<>();
        for (Map.Entry<String, Livro> entry : livrosMap.entrySet()) {
            if (entry.getValue().getAuthor().equalsIgnoreCase(author)) {
                livrosPorAutor.put(entry.getKey(), entry.getValue());
            }
        }
        return livrosPorAutor;
    }


    public String obterLivroMaisCaro() {
        Double maiorValor = Double.MIN_VALUE;
        String livroMaisCaro = null;

        for (Map.Entry<String, Livro> entry : livrosMap.entrySet()) {
            if (entry.getValue().getPrice() > maiorValor) {
                maiorValor = entry.getValue().getPrice();
                livroMaisCaro = entry.getValue().getTitle();
            }
        }
        return livroMaisCaro;
    }


    public String obterLivroMaisBarato() {
        Double menorValor = Double.MAX_VALUE;
        String livroMaisBrato = null;

        for (Map.Entry<String, Livro> entry : livrosMap.entrySet()) {
            if (entry.getValue().getPrice() < menorValor) {
                menorValor = entry.getValue().getPrice();
                livroMaisBrato = entry.getValue().getTitle();
            }
        }
        return livroMaisBrato;
    }
}