package Parte2;

import org.junit.Test;
import static org.junit.Assert.*;

public class OrdemTest {

    @Test
    public void deveFazerMatchComTipoOpostoEMesmoValor() {
        // Arrange
        Ordem ordemCompra = new Ordem("Joaquim", TipoOrdem.COMPRA, 24.00);
        Ordem ordemVenda = new Ordem("Mariana", TipoOrdem.VENDA, 24.00);

        // Act & Assert
        assertTrue("Deveria fazer match", ordemCompra.fazMatchCom(ordemVenda));
        assertTrue("Deveria fazer match invertido", ordemVenda.fazMatchCom(ordemCompra));
    }

    @Test
    public void naoDeveFazerMatchComMesmoTipo() {
        // Arrange
        Ordem compra1 = new Ordem("Joaquim", TipoOrdem.COMPRA, 24.00);
        Ordem compra2 = new Ordem("Carlos", TipoOrdem.COMPRA, 24.00);

        // Act & Assert
        assertFalse("Não deve fazer match entre dois tipos iguais", compra1.fazMatchCom(compra2));
    }

    @Test
    public void naoDeveFazerMatchComValoresDiferentes() {
        // Arrange
        Ordem compra = new Ordem("Joaquim", TipoOrdem.COMPRA, 24.00);
        Ordem venda = new Ordem("Mariana", TipoOrdem.VENDA, 24.50);

        // Act & Assert
        assertFalse("Não deve fazer match com valores diferentes", compra.fazMatchCom(venda));
    }
}