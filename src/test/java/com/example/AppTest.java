package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AppTest {

    @Test
    public void testSuma() {
        assertEquals(5, App.sumar(2, 3));
    }

    @Test
    public void testResta() {
        assertEquals(-1, App.restar(2, 3));
    }

    @Test
    public void testMultiplicacion() {
        assertEquals(6, App.multiplicar(2, 3));
    }

    @Test
    public void testDivision() {
        assertEquals(2.5, App.dividir(5, 2));
        assertThrows(IllegalArgumentException.class, () -> App.dividir(5, 0));
    }

    @Test
    public void testRaizCuadrada() {
        assertEquals(3.0, App.raizCuadrada(9));
        assertThrows(IllegalArgumentException.class, () -> App.raizCuadrada(-1));
    }

    @Test
    public void testLogaritmoNatural() {
        assertEquals(0.0, App.logaritmoNatural(1));
        assertThrows(IllegalArgumentException.class, () -> App.logaritmoNatural(0));
    }
}
