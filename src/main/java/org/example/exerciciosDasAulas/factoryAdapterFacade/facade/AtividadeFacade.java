package org.example.exerciciosDasAulas.factoryAdapterFacade.facade;

/*
 * ATIVIDADE FACADE
 *
 * Questão 7. Qual problema o Facade resolve?
 *    Resposta: Quando uma tarefa precisa de várias classes trabalhando em uma certa ordem,
 *    quem usa teria que conhecer todas elas e lembrar a sequência. O Facade cria uma
 *    "porta de entrada" simples que faz tudo isso por dentro. É como o síndico do condomínio:
 *    o morador só fala com o síndico, e ele que se vira para chamar o encanador, o eletricista
 *    e o porteiro. O morador não precisa conhecer cada um.
 *
 * Questão 8. V ou F:
 *    (F) A fachada precisa implementar uma interface.
 *    (V) A fachada guarda as classes envolvidas no processo em atributos.
 *    (F) Depois que a fachada existe, é proibido usar as outras classes diretamente.
 */
public class AtividadeFacade {
    public static void main(String[] args) {
        // Questão 9: o main usa só a fachada
        ManhaFacade manha = new ManhaFacade();
        manha.acordar();
    }
}
