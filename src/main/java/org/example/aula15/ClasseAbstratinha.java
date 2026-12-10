package org.example.aula15;

public abstract class ClasseAbstratinha {

    static void main() {
        Pagamento pagamento = new Pagamento();

        pagamento.setIdade(3);
        System.out.println(pagamento.getIdade());

    }

    abstract void meuMetodo();



}
