package List.CatalogoLivros;

public class Main {
    public static void main(String[] args) {
        CatalogoLivros cl = new CatalogoLivros();
        cl.adicionarLivro("Hábitos Atômicos", "James Clear", 2018);
        cl.adicionarLivro("Hábitos Atômicos", "James Clear", 2024);
        cl.adicionarLivro("Pai Rico, Pai Pobre", "Letcher Kiyosaki", 1990);
        cl.adicionarLivro("Desastres da vida adulta", "Letcher Kiyosaki", 1995);
        cl.adicionarLivro("Sapiens: Uma Breve História da Humanidade", "Yuval Noah Harari", 2000);
        cl.adicionarLivro("O Homem Mais Rico da Babilônia", "George S. Clason", 2001);

        System.out.println(cl.pesquisarPorAutor("Letcher Kiyosaki"));
//        System.out.println(cl.pesquisarPorIntervaloAnos(1990, 2000));
//        System.out.println(cl.pesquisarPorTitulo("Hábitos Atômicos"));
    }
}
