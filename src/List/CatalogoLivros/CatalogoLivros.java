package List.CatalogoLivros;

import java.util.ArrayList;
import java.util.List;

public class CatalogoLivros {
    List<Livros> livrosList;

    public CatalogoLivros() {
        livrosList = new ArrayList<>();
    }

    public void adicionarLivro(String titulo, String autor, int anoPublicacao) {
        livrosList.add(new Livros(titulo, autor, anoPublicacao));
    }

    public List<Livros> pesquisarPorAutor(String autor) {
        List<Livros> livrosDoAutor = new ArrayList<>();
        if (!(livrosList.isEmpty())) {
            for (Livros l : livrosList) {
                if (l.getAutor().equalsIgnoreCase(autor)) {
                    livrosDoAutor.add(l);
                }
            }
        } else {
            System.out.println("Lista vazia");
        }
        return livrosDoAutor;
    }

    public List<Livros> pesquisarPorIntervaloAnos(int anoInicial, int anoFinal) {
        List<Livros> livrosNoIntervalo = new ArrayList<>();
        if (!(livrosList.isEmpty())) {
            for (Livros livro : livrosList) {
                if (anoInicial <= livro.getAnoPublicacao() && anoFinal >= livro.getAnoPublicacao()) {
                    livrosNoIntervalo.add(livro);
                }
            }
        } else {
            System.out.println("Lista vazia");
        }
        return livrosNoIntervalo;
    }


    public List<Livros> pesquisarPorTitulo(String titulo) {
        List<Livros> livrosPorTitulo = new ArrayList<>();

        if (!(livrosList.isEmpty())) {
            for (Livros livros : livrosList) {
                if (livros.getTitulo().equalsIgnoreCase(titulo)) {
                    livrosPorTitulo.add(livros);
                }
            }
        } else {
            System.out.println("Lista vazia");
        }
        return livrosPorTitulo;
    }
}
