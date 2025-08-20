package Set.Convidados;

import java.util.HashSet;
import java.util.Set;

public class ConjuntoConvidados {
    Set<Convidado> convidadoSet;

    public ConjuntoConvidados() {
        convidadoSet = new HashSet<>();
    }

    public void adicionarConvidado(String nome, int codigoConvite) {
        convidadoSet.add(new Convidado(nome, codigoConvite));
    }

    public void removerConvidadoPorCodigoConvite(int codigoConvite) {
        Convidado convidadoPraRemover = null;
        if (!(convidadoSet.isEmpty())) {
            for (Convidado c : convidadoSet) {
                if (c.getCodigoConvite() == codigoConvite) {
                    convidadoPraRemover = c;
                    break;
                }
            }
            convidadoSet.remove(convidadoPraRemover);
        } else {
            throw new RuntimeException("Este set está vazio");
        }
    }

    public int contarConvidados() {
        return convidadoSet.size();
    }

    public void exibirConvidados() {
        if (!(convidadoSet.isEmpty())) {
            System.out.println(convidadoSet);
        }else{
            System.out.println("O conjunto está vazio");
        }
    }
}
