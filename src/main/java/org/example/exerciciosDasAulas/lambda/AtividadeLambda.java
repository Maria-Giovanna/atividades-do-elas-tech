package org.example.exerciciosDasAulas.lambda;

/*
 * ATIVIDADE LAMBDA (Nível 1)
 * As interfaces de cada questão estão em arquivos separados nesta mesma pasta.
 */
public class AtividadeLambda {

    // Questão 4
    static void repetir(Acao acao) {
        acao.executar();
        acao.executar();
    }

    // Questão 5
    static void mostrarResultado(Operacao op, int valor) {
        System.out.println(op.aplicar(valor));
    }

    // Questão 6
    static void executarSe(Condicao cond, int valor, Acao acao) {
        if (cond.testar(valor)) {
            acao.executar();
        }
    }

    public static void main(String[] args) {
        // Questão 1
        System.out.println("--- Questão 1 ---");
        Saudacao saudacao = () -> System.out.println("oi");
        saudacao.executar();

        // Questão 2
        System.out.println("--- Questão 2 ---");
        Impressora maiusculo = texto -> System.out.println(texto.toUpperCase());
        Impressora minusculo = texto -> System.out.println(texto.toLowerCase());
        maiusculo.imprimir("Olá Mundo");
        minusculo.imprimir("Olá Mundo");

        // Questão 3
        System.out.println("--- Questão 3 ---");
        Calculo soma = (a, b) -> a + b;
        Calculo multiplicacao = (a, b) -> a * b;
        Calculo maior = (a, b) -> a > b ? a : b;
        System.out.println("Soma: " + soma.calcular(4, 6));
        System.out.println("Multiplicação: " + multiplicacao.calcular(4, 6));
        System.out.println("Maior: " + maior.calcular(4, 6));

        // Questão 4: a lambda vai direto como argumento, sem criar variável
        System.out.println("--- Questão 4 ---");
        repetir(() -> System.out.println("oi"));

        // Questão 5
        System.out.println("--- Questão 5 ---");
        mostrarResultado(n -> n * 2, 5);   // dobro
        mostrarResultado(n -> n * n, 5);   // quadrado
        mostrarResultado(n -> -n, 5);      // negativo

        // Questão 6
        System.out.println("--- Questão 6 ---");
        executarSe(n -> n % 2 == 0, 4, () -> System.out.println("é par!"));
        executarSe(n -> n % 2 == 0, 7, () -> System.out.println("é par!")); // não imprime nada
    }
}
