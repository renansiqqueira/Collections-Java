package Map.Ordenacao.LivrariaOnline;

public class Main {
    public static void main(String[] args) {
        LivrariaOnline lo = new LivrariaOnline();

        lo.adicionarLivro("www.amazon.com.br/sau231", "Hábitos Atômicos", "James Clear", 52.8);
        lo.adicionarLivro("www.amazon.com.br/o-poder-do-habito", "O Poder do Hábito", "Charles Duhigg", 29.9);
        lo.adicionarLivro("www.amazon.com.br/a-sutil-arte", "A Sutil Arte de Ligar o F*da-se", "Mark Manson", 15.0);
        lo.adicionarLivro("www.amazon.com.br/a-sutil-arte-de", "A Sutil Arte de Desligar", "Mark Manson", 20.0);
        lo.adicionarLivro("www.amazon.com.br/o-poder-da-acao", "O Poder da Ação", "Paulo Vieira", 45.0);
        lo.adicionarLivro("www.amazon.com.br/mindset-carol", "Mindset", "Carol S. Dweck", 35.5);
        lo.adicionarLivro("www.amazon.com.br/pai-rico-pai-pobre", "Pai Rico Pai Pobre", "Kiyosaki Lecthter", 55);

        lo.exibirLivrosOrdenadosPorPreco();
        lo.removerLivro("Mindset");
        lo.exibirLivrosOrdenadosPorPreco();


        System.out.println("\n\n*********Livros por autor*******\n\n");
        System.out.println(lo.pesquisarLivrosPorAutor("Mark Manson"));
        System.out.println("\n\nLivro mais caro: " + lo.obterLivroMaisCaro());
        System.out.println("\nLivro mais barato: " + lo.obterLivroMaisBarato());
    }
}
