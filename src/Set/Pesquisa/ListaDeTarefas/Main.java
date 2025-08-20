package Set.Pesquisa.ListaDeTarefas;

public class Main {
    public static void main(String[] args) {
        ListaTarefas lt = new ListaTarefas();

        lt.adicionarTarefa("Ir pra academia");
        lt.adicionarTarefa("Ir pra academia");
        lt.adicionarTarefa("Ir pra faculdade");
        lt.adicionarTarefa("Trabalhar");

        System.out.println(lt.exibirTarefas());

        lt.removerTarefa("Ir pra academia");

        System.out.println(lt.exibirTarefas());

        System.out.println(lt.contarTarefas());

        lt.marcarTarefaConcluida("Trabalhar");
        lt.marcarTarefaPendente("Ir pra academia");

        System.out.println(lt.obterTarefasConcluidas());
        System.out.println(lt.obterTarefasPendentes());
    }
}
