package org.example.exerciciosDasAulas.singleton;

/*
 * ATIVIDADE SINGLETON
 *
 * 1. O que o padrão Singleton garante?
 *    Resposta: b) Que exista apenas um objeto da classe no programa.
 *
 * 2. Por que o construtor de um Singleton é private?
 *    Resposta: Para que ninguém de fora da classe consiga dar "new" e criar outro objeto.
 *    Assim, a única forma de pegar o objeto é pelo método getInstancia(), que sempre
 *    devolve o mesmo.
 *
 * 3. Complete a lacuna: private ______ Configuracao instancia;
 *    Resposta: c) static
 *
 * 4. O que acontece se alguém tentar escrever "Configuracao c = new Configuracao();" fora da classe?
 *    Resposta: O código não compila. Dá erro porque o construtor é private e não pode
 *    ser acessado de fora da classe.
 *
 * 5. Qual é a forma correta de obter o objeto de um Singleton chamado Configuracao?
 *    Resposta: b) Configuracao.getInstancia()
 */
public class AtividadeSingleton {
    public static void main(String[] args) {
        // Questão 6
        ContadorVisitas pagina1 = ContadorVisitas.getInstancia();
        ContadorVisitas pagina2 = ContadorVisitas.getInstancia();

        pagina1.registrarVisita();
        pagina2.registrarVisita();
        pagina1.registrarVisita();

        System.out.println("Total de visitas: " + pagina2.getTotal());
        System.out.println("pagina1 e pagina2 são o mesmo objeto? " + (pagina1 == pagina2));

        // Questão 7
        Carrinho telaProdutos = Carrinho.getInstancia();
        Carrinho telaPromocoes = Carrinho.getInstancia();

        telaProdutos.adicionarItem();
        telaPromocoes.adicionarItem();
        telaProdutos.adicionarItem();
        telaPromocoes.adicionarItem();

        System.out.println("Itens no carrinho: " + telaProdutos.getQuantidadeItens());
        System.out.println("telaProdutos e telaPromocoes são o mesmo carrinho? " + (telaProdutos == telaPromocoes));
    }
}
