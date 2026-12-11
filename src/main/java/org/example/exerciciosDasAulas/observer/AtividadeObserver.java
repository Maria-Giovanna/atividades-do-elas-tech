package org.example.exerciciosDasAulas.observer;

import org.example.exerciciosDasAulas.observer.estoque.Estoque;
import org.example.exerciciosDasAulas.observer.estoque.RegistroEstoque;
import org.example.exerciciosDasAulas.observer.voo.PainelAeroporto;
import org.example.exerciciosDasAulas.observer.voo.Passageiro;
import org.example.exerciciosDasAulas.observer.voo.Voo;

/*
 * ATIVIDADE OBSERVER
 *
 * 1. Qual problema o padrão Observer resolve? Dê um exemplo do dia a dia.
 *    Resposta: Ele resolve o problema de avisar várias partes do sistema quando alguma coisa
 *    muda, sem que quem mudou precise ficar perguntando ou conhecer cada uma delas.
 *    Exemplo: inscrever-se num canal do YouTube. Quando sai vídeo novo, todo mundo que está
 *    inscrito recebe a notificação, e o canal não precisa saber quem é cada pessoa.
 *
 * 2. O que é o Subject e o que é o Observer? Como o Subject avisa sem conhecer as classes concretas?
 *    Resposta: O Subject é quem tem a informação que muda (ex.: o Pedido, o Voo). O Observer
 *    é quem quer ser avisado dessa mudança (ex.: Passageiro, Painel). O Subject guarda uma
 *    lista do tipo da INTERFACE (ObservadorVoo) e chama o método da interface (atualizar)
 *    em todos da lista. Ele não sabe se é um Passageiro ou um Painel, só sabe que todos
 *    têm o método atualizar.
 *
 * 3. Para adicionar um Entregador, o que é preciso alterar na classe Pedido? Por quê?
 *    Resposta: Nada. É só criar a classe Entregador implementando a interface de observador
 *    e adicionar ele na lista com adicionarObservador. Como o Pedido trabalha com a interface,
 *    e não com as classes concretas, qualquer classe nova que implemente a interface já funciona.
 */
public class AtividadeObserver {
    public static void main(String[] args) {
        // Questão 4
        System.out.println("--- Questão 4 ---");
        Voo voo = new Voo();
        voo.adicionarObservador(new Passageiro());
        voo.mudarStatus("Embarque iniciado");

        // Questão 5
        System.out.println("--- Questão 5 ---");
        Voo voo2 = new Voo();
        voo2.adicionarObservador(new Passageiro());
        voo2.adicionarObservador(new PainelAeroporto());
        voo2.mudarStatus("Atrasado");

        // Questão 6
        System.out.println("--- Questão 6 ---");
        Estoque estoque = new Estoque();
        estoque.adicionarObservador(new RegistroEstoque());
        estoque.setQuantidade(10);
        estoque.setQuantidade(7);
    }
}
