package Set.Pesquisa.ListaDeTarefas;

import Set.Pesquisa.AgendaDeContatos.Contato;

import java.util.HashSet;
import java.util.Set;

public class ListaTarefas {
    private Set<Tarefa> tarefaSet;

    public ListaTarefas() {
        this.tarefaSet = new HashSet<>();
    }

    public void adicionarTarefa(String descricao) {
        tarefaSet.add(new Tarefa(descricao));
    }

    public void removerTarefa(String descricao) {
        Tarefa tarefaParaRemover = null;
        if (!(tarefaSet.isEmpty())) {
            for (Tarefa t : tarefaSet) {
                if (t.getDescricao().equalsIgnoreCase(descricao)) {
                    tarefaParaRemover = t;
                    break;
                }
            }
            tarefaSet.remove(tarefaParaRemover);
        } else {
            System.out.println("A lista de tarefas está vazia");
        }
    }

    public Set<Tarefa> exibirTarefas() {
        return tarefaSet;
    }


    public int contarTarefas() {
        return tarefaSet.size();
    }

    public Set<Tarefa> obterTarefasConcluidas() {
        Set<Tarefa> tarefasConcluidas = new HashSet<>();
        if (!(tarefaSet.isEmpty())) {
            for (Tarefa t : tarefaSet) {
                if (t.isConcluida()) {
                    tarefasConcluidas.add(t);
                }
            }
            return tarefasConcluidas;
        } else {
            System.out.println("A lista de tarefas está vazia");
            return null;
        }
    }


    public Set<Tarefa> obterTarefasPendentes() {
        Set<Tarefa> tarefasPendentes = new HashSet<>();
        if (!(tarefaSet.isEmpty())) {
            for (Tarefa t : tarefaSet) {
                if (!(t.isConcluida())) {
                    tarefasPendentes.add(t);
                }
            }
            return tarefasPendentes;
        } else {
            System.out.println("A lista de tarefas está vazia");
            return null;
        }
    }

    public void marcarTarefaConcluida(String descricao) {
        if (!(tarefaSet.isEmpty())) {
            for (Tarefa t : tarefaSet) {
                if (t.getDescricao().equalsIgnoreCase(descricao)) {
                    t.setConcluida(true);
                    break;
                }
            }
        } else {
            System.out.println("A lista de tarefas está vazia");
        }
    }


    public void marcarTarefaPendente(String descricao) {
        if (!(tarefaSet.isEmpty())) {
            for (Tarefa t : tarefaSet) {
                if (t.getDescricao().equalsIgnoreCase(descricao)) {
                    t.setConcluida(false);
                    break;
                }
            }
        } else {
            System.out.println("A lista de tarefas está vazia");
        }
    }


//    public void limparListaTarefas(){
//        removerTarefa(tarefaSet);
//    }


}
