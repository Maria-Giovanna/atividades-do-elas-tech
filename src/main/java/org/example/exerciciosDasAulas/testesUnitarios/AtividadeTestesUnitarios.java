package org.example.exerciciosDasAulas.testesUnitarios;

/*
 * ATIVIDADE TESTES UNITÁRIOS
 *
 * 1. Qual é a principal vantagem de ter Testes Unitários nesse momento?
 *    Resposta: B) O teste apita Vermelho imediatamente na máquina da programadora antes de
 *    o bug ir para o cliente (evitando regressão).
 *
 * 2. Por que os Testes Unitários ficam na base da pirâmide?
 *    Resposta: C) Porque eles testam pequenas partes isoladas do código, rodando em
 *    milissegundos e sendo muito mais baratos e fáceis de manter.
 *
 * 3. O que fazemos na etapa "Assert"?
 *    Resposta: B) Usamos os comandos do JUnit (como assertEquals ou assertTrue) para
 *    verificar se o resultado obtido bateu com o esperado.
 *
 * 4. Qual comando garante que conta.sacar(-50.0) lança IllegalArgumentException?
 *    Resposta: D) assertThrows(IllegalArgumentException.class, () -> conta.sacar(-50.0));
 *
 * 5. O que significa a etapa "GREEN"?
 *    Resposta: B) Escrever o código mais simples e direto possível na classe principal
 *    apenas para fazer o teste passar e ficar verde.
 *
 * 6.
 *  - Por que testar só com System.out.println() no main não funciona quando o projeto cresce?
 *    Resposta: Porque depende de alguém olhar o console e conferir tudo no olho, toda vez.
 *    Com muitas classes isso fica lento, é fácil deixar passar um erro, e ninguém vai
 *    reconferir tudo a cada mudança. O teste unitário confere sozinho e avisa na hora.
 *
 *  - Detetive de Código: qual anotação ela esqueceu?
 *    Resposta: A anotação @Test em cima do método.
 *
 *  - Por que só fazemos o Refactor depois que o teste ficou Verde?
 *    Resposta: Porque com o teste verde a gente tem a garantia de que o código funciona.
 *    Aí dá pra mexer e deixar ele bonito sem medo: se o teste ficar vermelho de novo,
 *    a gente sabe na hora que a refatoração quebrou alguma coisa.
 *
 * ATIVIDADE PRÁTICA: a classe está em CalculadoraDesconto.java e os testes em
 * src/test/java/org/example/exerciciosDasAulas/testesUnitarios/CalculadoraDescontoTest.java
 *
 * Flora, percebi que tem um caso que não estamos cobrindo -> cliente comum com compra
 * maior ou igual a R$ 100,00. A especificação só define o cliente comum abaixo de R$ 100
 * e o VIP em qualquer valor, assim fica sem um resultado esperado pra testar.
 * Posso adicionar esse caso?
 */
public class AtividadeTestesUnitarios {
}
