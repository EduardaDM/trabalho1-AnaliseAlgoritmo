package Parte1.entrega;

import org.junit.Test;
import static org.junit.Assert.*;

public class EncomendaSedexTest {

    @Test
    public void freteDeveSer1250QuandoPesoAte500g() {
        EncomendaSedex sedex = new EncomendaSedex();
        double frete = sedex.calcular(500.00);
        assertEquals(12.50, frete, 0.0);
    }
}