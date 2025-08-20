package Set.Pesquisa.AgendaDeContatos;

import java.util.HashSet;
import java.util.Set;

public class AgendaContatos {
    Set<Contato> contatoSet;

    public AgendaContatos() {
        contatoSet = new HashSet<>();
    }

    public void adicionarContato(String nome, int numeroTel) {
        contatoSet.add(new Contato(nome, numeroTel));
    }

    public void exibirContatos() {
        System.out.println(contatoSet);
    }


    public void pesquisaPorNome(String nome) {
        Set<Contato> contatosPorNome = new HashSet<>();
        if (!(contatoSet.isEmpty())) {
            for (Contato c : contatoSet) {
                if (c.getNome().startsWith(nome)) {
                    contatosPorNome.add(c);
                    break;
                }
            }
        } else {
            throw new RuntimeException("A agenda está vazia");
        }
        System.out.println(contatosPorNome);
    }


    public void atualizarNumeroContato(String nome, int novoNumero) {
        if (!(contatoSet.isEmpty())) {
            for (Contato c : contatoSet) {
                if (c.getNome().equalsIgnoreCase(nome)) {
                    c.setNumeroTel(novoNumero);
                    break;
                }
            }
        } else {
            throw new RuntimeException("A agenda está vazia");
        }
    }
}
