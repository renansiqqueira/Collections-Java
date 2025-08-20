package List.OrdenacaoEmList.OrdenacaoDeNumeros;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class OrdenacaoNumeros {
    private List<Integer> integerList;

    public OrdenacaoNumeros() {
        this.integerList = new ArrayList<>();
    }

    public void adicionarNumero(int num) {
        integerList.add(num);
    }

    public List<Integer> ordenarAscendente() {
        List<Integer> numerosAsc = new ArrayList<>(integerList);
        Collections.sort(numerosAsc);

        if (!numerosAsc.isEmpty()) {
            Collections.sort(numerosAsc);
            return numerosAsc;
        } else {
            throw new RuntimeException("A lista está vazia!");
        }
    }


    public List<Integer> ordenarDescendente() {
        List<Integer> numerosAsc = new ArrayList<>(integerList);
        Collections.sort(numerosAsc);

        if (!numerosAsc.isEmpty()) {
            numerosAsc.sort(Collections.reverseOrder());
            return numerosAsc;
        } else {
            throw new RuntimeException("A lista está vazia!");
        }
    }


    public List<Integer> exibirNumeros() {
        if(!(integerList.isEmpty())){
            return integerList;
        }else{
            throw new RuntimeException("A lista está vazia!");
        }
    }
}
