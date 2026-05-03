package Parte1.entrega;

import static org.junit.Assert.*;
import org.junit.jupiter.api.Test;

public class EncomendaPACTest {
    @Test
    public void freteDeveSer10QuandoPesoAte1kg() {
        EncomendaPAC pac = new EncomendaPAC();
        double frete = pac.calcular(1000.00);
        
        assertEquals(10.00, frete, 0.0);
    }
}