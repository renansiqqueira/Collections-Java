package List.SomaDeNumeros;

public class Main {
    public static void main(String[] args){
        SomaNumeros s = new SomaNumeros();
        s.adicionarNumero(10);
        s.adicionarNumero(5);
        s.adicionarNumero(20);
        s.adicionarNumero(44);
        s.adicionarNumero(7);

        System.out.println("Soma dos números: " + s.calcularSoma());
        System.out.println("Maior número: " + s.maiorNumero());
        System.out.println("Menor número: " + s.menorNumero());
        System.out.println("Lista: " + s.exibeNumeros());

    }
}
