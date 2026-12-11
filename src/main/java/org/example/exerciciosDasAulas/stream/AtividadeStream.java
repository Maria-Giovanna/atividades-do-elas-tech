package org.example.exerciciosDasAulas.stream;

import java.util.List;

/*
 * ATIVIDADE STREAM
 */
public class AtividadeStream {
    public static void main(String[] args) {
        // Questão 1: filtrar só os números pares e salvar numa nova lista
        System.out.println("--- Questão 1 ---");
        List<Integer> numeros = List.of(1, 2, 3, 4, 5, 6);
        List<Integer> pares = numeros.stream()
                .filter(n -> n % 2 == 0)
                .toList();
        System.out.println("Pares: " + pares);

        // Questão 2: transformar as frutas em maiúsculo e imprimir cada uma
        System.out.println("--- Questão 2 ---");
        List<String> frutas = List.of("maçã", "banana", "uva", "laranja");
        frutas.stream()
                .map(String::toUpperCase)
                .forEach(System.out::println);

        // Questão 3: filtrar as cidades que começam com "S" e contar
        System.out.println("--- Questão 3 ---");
        List<String> cidades = List.of("São Paulo", "Rio de Janeiro", "Salvador", "Belo Horizonte", "Santos", "Curitiba");
        long quantidade = cidades.stream()
                .filter(cidade -> cidade.startsWith("S"))
                .count();
        System.out.println("Cidades que começam com S: " + quantidade);
    }
}
