package Set.Convidados;

import java.util.Objects;

public class Convidado {
    private String nome;
    private int codigoConvite;

    public Convidado(String nome, int codigo) {
        this.nome = nome;
        this.codigoConvite = codigo;
    }


    public int getCodigoConvite() {
        return this.codigoConvite;
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Convidado convidado = (Convidado) o;
        return codigoConvite == convidado.codigoConvite;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(codigoConvite);
    }

    @Override
    public String toString() {
        return codigoConvite + " - " + nome;
    }
}
