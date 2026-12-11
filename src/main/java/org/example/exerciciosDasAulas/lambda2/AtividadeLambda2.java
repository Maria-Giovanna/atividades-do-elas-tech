package org.example.exerciciosDasAulas.lambda2;

import java.util.Random;
import java.util.function.Consumer;
import java.util.function.Supplier;

/*
 * ATIVIDADE LAMBDA 2
 *
 * Obs.: não consegui fazer as questões 4 e 5.
 */
public class AtividadeLambda2 {
    public static void main(String[] args) {
        // Questão 1 - Runnable: não recebe nada, não devolve nada
        System.out.println("--- Questão 1 ---");
        Runnable tarefa1 = () -> System.out.println("executando tarefa");
        Runnable tarefa2 = () -> System.out.println("executando segunda tarefa");
        tarefa1.run();
        tarefa2.run();

        // Questão 2 - Consumer: algo entra, nada sai
        System.out.println("--- Questão 2 ---");
        Consumer<String> saudacao = nome -> System.out.println("Olá, " + nome);
        Consumer<String> maiusculo = nome -> System.out.println(nome.toUpperCase());
        saudacao.accept("Flora");
        maiusculo.accept("Flora");

        // Questão 3 - Supplier: nada entra, algo sai
        System.out.println("--- Questão 3 ---");
        Supplier<String> aviso = () -> "Aviso: O sistema está online!";
        System.out.println(aviso.get());

        Random random = new Random();
        Supplier<Integer> numeroAleatorio = () -> random.nextInt(100);
        System.out.println(numeroAleatorio.get());
        System.out.println(numeroAleatorio.get());
    }
}
