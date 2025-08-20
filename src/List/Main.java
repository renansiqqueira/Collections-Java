package List;

public class Main {
    public static void main(String[] args){
        ListaTarefas list = new ListaTarefas();

        list.adicionarTarefa("Ir à academia");
        list.adicionarTarefa("Estudar");
        list.adicionarTarefa("Passear Scooby");

        list.obterDescricaoTarefas();
        System.out.println("Numero total de tarefas: " + list.obterNumeroTotalTarefas());

        list.removerTarefa("Ir à academia");
        list.obterDescricaoTarefas();
        System.out.println("Numero total de tarefas: " + list.obterNumeroTotalTarefas());
    }
}
