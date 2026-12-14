package com.urbano;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculatriceTest {

    Calculatrice calculatrice = new Calculatrice();

    @Test
    public void testerAddition() {
        assertEquals(10, calculatrice.additionner(5, 3));
    }

    @Test
    public void testerSoustraction() {
        assertEquals(2, calculatrice.soustraire(5, 3));
    }

    @Test
    public void testerMultiplication() {
        assertEquals(15, calculatrice.multiplier(5, 3));
    }
}
