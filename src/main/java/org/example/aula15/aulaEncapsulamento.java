package org.example.aula15;

public class aulaEncapsulamento {

    static void main() {
        Pagamento pagamento = new Pagamento();

        pagamento.setIdade(3);
        System.out.println(pagamento.getIdade());

    }
}
