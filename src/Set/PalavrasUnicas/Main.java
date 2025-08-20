package Set.PalavrasUnicas;

public class Main {
    public static void main(String[] args) {
        ConjuntoPalavrasUnicas palavrasUnicas = new ConjuntoPalavrasUnicas();

        palavrasUnicas.adicionarPalavra("Tenis");
        palavrasUnicas.adicionarPalavra("Tenis");
        palavrasUnicas.adicionarPalavra("Mochila");
        palavrasUnicas.adicionarPalavra("Bolsa");
        palavrasUnicas.adicionarPalavra("Mochila");


        palavrasUnicas.exibirPalavrasUnicas();
        palavrasUnicas.removerPalavra("Tenis");
        palavrasUnicas.exibirPalavrasUnicas();
        palavrasUnicas.verificarPalavra("Mochila");

    }
}
