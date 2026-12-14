package com.urbano;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculatriceTest {

    Calculatrice calculatrice = new Calculatrice();

    @Test
    public void testerAddition() {
        assertEquals(8, calculatrice.additionner(5, 3));
    }

    @Test
    public void testerSoustraction() {
        assertEquals(2, calculatrice.soustraire(5, 3));
    }

    @Test
    public void testerMultiplication() {
        assertEquals(15, calculatrice.multiplier(5, 3));
    }

    @Test
    public void testerDivision() {
        assertEquals(5, calculatrice.diviser(10, 2));
    }

    @Test
    public void testerDivisionParZero() {
        assertThrows(ArithmeticException.class, () -> calculatrice.diviser(10, 0));
    }
}
