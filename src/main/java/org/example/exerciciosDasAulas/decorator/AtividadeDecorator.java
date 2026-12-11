package org.example.exerciciosDasAulas.decorator;

/*
 * ATIVIDADE DECORATOR NA AÇAITERIA
 *
 * Questão 1. Por que criar uma classe para cada combinação é um problema? O que o Decorator faz no lugar?
 *    Resposta: Porque o número de classes explode: com 4 adicionais já dá pra montar 15
 *    combinações diferentes, e cada adicional novo dobra esse número. Fica impossível de manter,
 *    e se o preço da granola mudar eu teria que mexer em várias classes. O Decorator cria
 *    uma classe só para cada adicional, e eles vão "embrulhando" o açaí um dentro do outro,
 *    então eu monto qualquer combinação na hora, sem criar classe nova.
 *
 * Questão 2. Por que a classe AcaiDecorator tem implements Acai?
 *    Resposta: b) Para que um adicional também conte como açaí e possa ir dentro de outro adicional
 */
public class AtividadeDecorator {
    public static void main(String[] args) {
        // Questão 3
        Acai acaiComGranola = new Granola(new AcaiSimples());
        System.out.println(acaiComGranola.getDescricao());
        System.out.printf("Preço: R$ %.2f%n", acaiComGranola.getPreco());

        System.out.println();

        Acai acaiComGranolaEMorango = new Morango(new Granola(new AcaiSimples()));
        System.out.println(acaiComGranolaEMorango.getDescricao());
        System.out.printf("Preço: R$ %.2f%n", acaiComGranolaEMorango.getPreco());
    }
}
