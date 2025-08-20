package Map.Ordenacao.AgendaDeEventos;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class AgendaEventos {
    private Map<LocalDate, Evento> eventosMap;

    public AgendaEventos() {
        this.eventosMap = new HashMap<>();
    }

    public void adicionarEvento(LocalDate data, String nome, String atracao) {
        eventosMap.put(data, new Evento(nome, atracao));
    }

    public void exibirAgenda() {
        //Ordenar com o TreeMap
        Map<LocalDate, Evento> eventosTreeMap = new TreeMap<>(eventosMap);
        for (Map.Entry<LocalDate, Evento> entry : eventosTreeMap.entrySet()) {
            LocalDate data = entry.getKey();
            Evento evento = entry.getValue();
            System.out.println("\n\nData: " + data + "\nEvento: " + evento.getNome() + "\nAtraçao: " + evento.getAtracao());
        }
    }

    public String exibirProximoEvento() {
        Map<LocalDate, Evento> eventosTreeMap = new TreeMap<>(eventosMap);
        LocalDate dataAtual = LocalDate.now();
        LocalDate dataEvento = null;
        String proxEvento = null;

        for (Map.Entry<LocalDate, Evento> entry : eventosTreeMap.entrySet()) {
            dataEvento = entry.getKey();
            if (dataEvento.isEqual(dataAtual) || dataEvento.isAfter(dataAtual)) {
                proxEvento = entry.getValue().getNome();
            }
        }
        return proxEvento;
    }
}
