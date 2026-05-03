package Parte1.entrega;

import org.junit.Test;
import static org.junit.Assert.*;

public class RetiradaLocalTest {
    
    @Test
    public void freteDeveSerZero() {
        RetiradaLocal retirada = new RetiradaLocal();
        double frete = retirada.calcular(5.0);
        assertEquals(0.0, frete, 0.0);
    }
}