package org.example.exerciciosDasAulas.testesUnitarios;

public class CalculadoraDesconto {

    public double aplicarDesconto(double valorCompra, boolean clienteVip) {
        if (valorCompra <= 0) {
            throw new IllegalArgumentException("O valor da compra deve ser maior que zero.");
        }

        if (clienteVip) {
            return valorCompra * 0.90;
        }

        // Cliente comum: sem desconto.
        // Obs.: a especificação só fala do cliente comum abaixo de R$ 100,00.
        // O caso de cliente comum com compra >= R$ 100,00 não foi definido (ver pergunta para a Flora).
        return valorCompra;
    }
}
