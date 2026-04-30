package Parte1.entrega;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class EncomendaSedexTest {

    @Test
    void freteDeveSer1250QuandoPesoAte500g() {
        EncomendaSedex sedex = new EncomendaSedex();
        double frete = sedex.calcular(500.00);
        assertEquals(12.50, frete);
    }
}
