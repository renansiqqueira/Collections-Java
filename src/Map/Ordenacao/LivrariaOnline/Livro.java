package Map.Ordenacao.LivrariaOnline;

public class Livro {
    private String title;
    private String author;
    private double price;

    public Livro(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "\n\nTítulo: " + title +
                "\nAutor: " + author +
                "\nPreço : $" + price;
    }
}
