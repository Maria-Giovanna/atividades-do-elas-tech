package org.example.exerciciosDasAulas.observer.estoque;

import java.util.ArrayList;
import java.util.List;

public class Estoque {
    private List<ObservadorEstoque> observadores = new ArrayList<>();

    public void adicionarObservador(ObservadorEstoque o) {
        observadores.add(o);
    }

    public void setQuantidade(int quantidade) {
        for (ObservadorEstoque o : observadores) {
            o.atualizar(quantidade);
        }
    }
}
