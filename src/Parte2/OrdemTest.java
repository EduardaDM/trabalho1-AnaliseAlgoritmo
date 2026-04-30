package Parte2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class OrdemTest {

    @Test
    void deveFazerMatchComTipoOpostoEMesmoValor() {
        // Arrange
        Ordem ordemCompra = new Ordem("Joaquim", TipoOrdem.COMPRA, 24.00);
        Ordem ordemVenda = new Ordem("Mariana", TipoOrdem.VENDA, 24.00);

        // Act & Assert
        assertTrue(ordemCompra.fazMatchCom(ordemVenda));
        assertTrue(ordemVenda.fazMatchCom(ordemCompra));
    }

    @Test
    void naoDeveFazerMatchComMesmoTipo() {
        Ordem compra1 = new Ordem("Joaquim", TipoOrdem.COMPRA, 24.00);
        Ordem compra2 = new Ordem("Carlos", TipoOrdem.COMPRA, 24.00);

        assertFalse(compra1.fazMatchCom(compra2));
    }

    @Test
    void naoDeveFazerMatchComValoresDiferentes() {
        Ordem compra = new Ordem("Joaquim", TipoOrdem.COMPRA, 24.00);
        Ordem venda = new Ordem("Mariana", TipoOrdem.VENDA, 24.50);

        assertFalse(compra.fazMatchCom(venda));
    }
}