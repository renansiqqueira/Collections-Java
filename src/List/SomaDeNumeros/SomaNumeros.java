package List.SomaDeNumeros;

import java.util.ArrayList;
import java.util.List;

public class SomaNumeros {
    List<Integer> inteirosList = new ArrayList<>();

    public void adicionarNumero(int numero){
        inteirosList.add(numero);
    }

    public int calcularSoma(){
        int soma = 0;
        for(Integer numero : inteirosList){
            soma += numero;
        }
        return soma;
    }


    public int maiorNumero(){
        int maiorNum = 0;
        for(Integer numero : inteirosList){
           if(numero > maiorNum){
               maiorNum = numero;
           }
        }
        return maiorNum;
    }

    public int menorNumero(){
        int menorNumero = Integer.MAX_VALUE;
        for(Integer numero : inteirosList){
            if(numero < menorNumero){
                menorNumero = numero;
            }
        }
        return menorNumero;
    }

    public List<Integer> exibeNumeros(){
        return inteirosList;
    }
}
