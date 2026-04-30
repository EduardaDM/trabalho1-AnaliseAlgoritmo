package Parte1.entrega;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class RetiradaLocalTest {
    @Test
    void freteDeveSerZero() {

        RetiradaLocal retirada = new RetiradaLocal();

        double frete = retirada.calcular(5);

        assertEquals(0.0, frete);
    }
}
