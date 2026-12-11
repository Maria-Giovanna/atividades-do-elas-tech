package org.example.exerciciosDasAulas.construtores;

/*
 * ATIVIDADE CONSTRUTORES
 *
 * Perguntas:
 *
 * - Olhando só a linha do new, dá pra saber o que cada true/false significa?
 *   Resposta: Não. Na linha do new aparece só "true, true, false" e não dá pra saber qual
 *   é o perfume, qual é o laço e qual é a hidratação sem abrir a classe Agendamento
 *   e olhar a ordem do construtor.
 *
 * - Se você trocar a ordem do perfume e do laço sem querer, o código compila? Alguém perceberia o erro?
 *   Resposta: Compila sim, porque os dois são boolean e o Java só confere o tipo.
 *   Provavelmente ninguém perceberia na hora, o erro só apareceria quando o pet
 *   saísse com o extra errado.
 *
 * - No agendamento b, quantos valores você digitou só pra dizer "não quero isso"?
 *   Resposta: 5 valores: false (perfume), false (laço), false (hidratação),
 *   "" (observação) e 0 (desconto).
 */
public class AtividadeConstrutores {
    public static void main(String[] args) {
        Agendamento thor = new Agendamento("Thor", "banho", "14h", true, true, false, "alérgico a shampoo", 10);
        Agendamento luna = new Agendamento("Luna", "tosa", "10h", false, false, false, "", 0);
        Agendamento mel = new Agendamento("Mel", "banho", "16h", false, false, true, "", 0);

        thor.mostrar();
        luna.mostrar();
        mel.mostrar();
    }
}
