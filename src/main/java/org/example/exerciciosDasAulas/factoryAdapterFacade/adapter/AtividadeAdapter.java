package org.example.exerciciosDasAulas.factoryAdapterFacade.adapter;

/*
 * ATIVIDADE ADAPTER
 *
 * Questão 4. Por que não dá para simplesmente escrever implements na classe da outra empresa?
 *    Resposta: Porque a classe é deles, não é minha, então eu não posso alterar o código dela
 *    (muitas vezes nem tenho acesso ao código, só à biblioteca pronta). E os métodos dela têm
 *    outros nomes (sendPayment em vez de pagar). No lugar, eu crio uma classe Adapter que
 *    implementa a MINHA interface e, por dentro, chama o método da classe de fora.
 *
 * Questão 5. Em um Adapter, onde fica a tradução (ex.: conversão de dólar para real)?
 *    Resposta: c) No método implementado da interface, dentro do adapter
 */
public class AtividadeAdapter {
    public static void main(String[] args) {
        // Questão 6
        // 1. Linha que NÃO compila, porque PayPalAPI não implementa Pagamento:
        // Pagamento pagamentoErrado = new PayPalAPI();

        // 2. Usando o adapter:
        Pagamento pagamento = new PayPalAdapter(new PayPalAPI());
        pagamento.pagar();
    }
}
