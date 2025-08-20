package Set.PalavrasUnicas;

import java.util.HashSet;
import java.util.Set;

public class ConjuntoPalavrasUnicas {
    private Set<String> palavrasSet;

    public ConjuntoPalavrasUnicas() {
        this.palavrasSet = new HashSet<>();
    }

    public void adicionarPalavra(String palavra) {
        palavrasSet.add(palavra);
    }

    public void removerPalavra(String palavra) {

        if (!(palavrasSet.isEmpty())) {
            if (palavrasSet.contains(palavra)) {
                palavrasSet.remove(palavra);
            } else {
                throw new RuntimeException("Esta palavra não está no conjunto");
            }
        } else {
            throw new RuntimeException("Este conjunto está vazio");
        }
    }

    public boolean verificarPalavra(String palavra) {
        return palavrasSet.contains(palavra);
    }

    public void exibirPalavrasUnicas() {
        System.out.println(this.palavrasSet);
    }
}
