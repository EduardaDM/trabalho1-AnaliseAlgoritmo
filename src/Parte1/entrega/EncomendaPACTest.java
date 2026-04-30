package Parte1.entrega;

import static org.junit.Assert.assertEquals;
import org.junit.jupiter.api.Test;

class EncomendaPACTest {

    @Test
    void freteDeveSer10QuandoPesoAte1kg() {

        EncomendaPAC pac = new EncomendaPAC();

        double frete = pac.calcular(1000.00);

        assertEquals(10.0,frete,0);
    }
}