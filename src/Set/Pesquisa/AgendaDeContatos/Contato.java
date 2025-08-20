package Set.Pesquisa.AgendaDeContatos;

import java.util.Objects;

public class Contato {
    private String nome;
    private int numeroTel;

    public Contato(String nome, int numeroTel) {
        this.nome = nome;
        this.numeroTel = numeroTel;
    }

    public String getNome() {
        return nome;
    }

    public int getNumeroTel() {
        return numeroTel;
    }

    public void setNumeroTel(int numeroTel) {
        this.numeroTel = numeroTel;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Contato contato = (Contato) o;
        return Objects.equals(nome, contato.nome);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(nome);
    }

    @Override
    public String toString() {
        return nome + " - " + numeroTel;
    }
}
