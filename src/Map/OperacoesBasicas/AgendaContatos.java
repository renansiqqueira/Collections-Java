package Map.OperacoesBasicas;

import java.util.HashMap;
import java.util.Map;

public class AgendaContatos {
    private Map<String, Integer> agendaContatoMap;

    public AgendaContatos() {
        this.agendaContatoMap = new HashMap<>();
    }

    public void adicionarContato(String nome, Integer numero) {
        agendaContatoMap.put(nome, numero);
    }

    public void removerContato(String nome) {
        if (!agendaContatoMap.isEmpty()) {
            agendaContatoMap.remove(nome);
        } else {
            System.out.println("Agenda vazia");
        }
    }

    public Map<String, Integer> exibirContatos() {
        return agendaContatoMap;
    }

    public Integer pesquisaPorNome(String nome) {
        Integer contato = null;
        if (!agendaContatoMap.isEmpty()) {
            contato = agendaContatoMap.get(nome);
            if (contato == null) {
                System.out.println("Contato não encontrado.");
            }
        } else {
            System.out.println("Agenda vazia");
        }
        return contato;
    }
}
