package List.OrdenacaoEmList.OrdenacaoDePessoas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class OrdenacaoPessoas {
    List<Pessoa> pessoaList;

    public OrdenacaoPessoas() {
        pessoaList = new ArrayList<>();
    }

    public void adicionarPessoa(String nome, int idade, double altura){
        pessoaList.add(new Pessoa(nome, idade, altura));
    }

    public List<Pessoa> ordenarPorIdade(){
        List<Pessoa> pessoasPorIdade = new ArrayList<>(pessoaList);
        if(!(pessoaList.isEmpty())){
            Collections.sort(pessoasPorIdade);
            return pessoasPorIdade;
        }else {
           throw new RuntimeException("A lista está vazia");
        }
    }

    public List<Pessoa> ordenarPorAltura() {
        List<Pessoa> pessoasPorAltura = new ArrayList<>(pessoaList);
        Comparator<Pessoa> c = new ComparatorPorAltura();
        if (!pessoaList.isEmpty()) {
            //Collections.sort(pessoasPorAltura, new ComparatorPorAltura());
            Collections.sort(pessoasPorAltura, c);
            return pessoasPorAltura;
        } else {
            throw new RuntimeException("A lista está vazia!");
        }
    }


}
