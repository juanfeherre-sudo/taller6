package com.example;

import com.example.math.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AppTest {

    @Test
    public void testSuma() {
        BinaryOperation op = new Suma();
        assertTrue(op.isValid(2, 3));
        assertEquals(5, op.execute(2, 3).intValue());
    }

    @Test
    public void testResta() {
        BinaryOperation op = new Resta();
        assertTrue(op.isValid(2, 3));
        assertEquals(-1, op.execute(2, 3).intValue());
    }

    @Test
    public void testMultiplicacion() {
        BinaryOperation op = new Multiplicacion();
        assertTrue(op.isValid(2, 3));
        assertEquals(6, op.execute(2, 3).intValue());
    }

    @Test
    public void testDivision() {
        BinaryOperation op = new Division();
        assertTrue(op.isValid(5, 2));
        assertEquals(2.5, op.execute(5, 2).doubleValue());
        
        assertFalse(op.isValid(5, 0));
        assertEquals("No se puede dividir por cero.", op.getValidationErrorMessage());
    }

    @Test
    public void testRaizCuadrada() {
        UnaryOperation op = new RaizCuadrada();
        assertTrue(op.isValid(9));
        assertEquals(3.0, op.execute(9).doubleValue());
        
        assertFalse(op.isValid(-1));
        assertEquals("No se puede calcular la raíz cuadrada de un número negativo.", op.getValidationErrorMessage());
    }

    @Test
    public void testLogaritmoNatural() {
        UnaryOperation op = new LogaritmoNatural();
        assertTrue(op.isValid(1));
        assertEquals(0.0, op.execute(1).doubleValue());
        
        assertFalse(op.isValid(0));
        assertEquals("El logaritmo natural solo está definido para números mayores que cero.", op.getValidationErrorMessage());
    }
}
