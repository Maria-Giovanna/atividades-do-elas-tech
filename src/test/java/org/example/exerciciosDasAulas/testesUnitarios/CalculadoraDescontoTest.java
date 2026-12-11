package org.example.exerciciosDasAulas.testesUnitarios;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculadoraDescontoTest {

    @Test
    void clienteComumComCompraMenorQueCemNaoTemDesconto() {
        // Arrange
        CalculadoraDesconto calculadora = new CalculadoraDesconto();

        // Act
        double resultado = calculadora.aplicarDesconto(50.0, false);

        // Assert
        assertEquals(50.0, resultado, 0.001);
    }

    @Test
    void clienteVipGanhaDezPorCentoDeDesconto() {
        // Arrange
        CalculadoraDesconto calculadora = new CalculadoraDesconto();

        // Act
        double resultado = calculadora.aplicarDesconto(200.0, true);

        // Assert
        assertEquals(180.0, resultado, 0.001);
    }

    @Test
    void valorNegativoDeveLancarErro() {
        // Arrange
        CalculadoraDesconto calculadora = new CalculadoraDesconto();

        // Act + Assert
        assertThrows(IllegalArgumentException.class, () -> calculadora.aplicarDesconto(-10.0, false));
    }
}
