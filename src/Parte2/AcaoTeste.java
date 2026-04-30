package Parte2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AcaoTest {

    private Acao acaoBB;
    private Investidor mariana;
    private Investidor joaquim;

    @BeforeEach
    void setUp() {
        acaoBB = new Acao("Banco do Brasil", 23.00);
        mariana = new Investidor("Mariana");
        joaquim = new Investidor("Joaquim");
        
        acaoBB.registrarInvestidor(mariana);
        acaoBB.registrarInvestidor(joaquim);
    }

    @Test
    void deveAdicionarOrdemNaListaQuandoNaoHouverMatch() {
        Ordem compra = new Ordem("Joaquim", TipoOrdem.COMPRA, 24.00);
        acaoBB.registrarOrdem(compra);

        assertEquals(1, acaoBB.totalOrdens());
        assertEquals(23.00, acaoBB.getValor()); // Valor não muda sem match
    }

    @Test
    void deveExecutarOrdemRemoverDaListaEAtualizarValorQuandoHouverMatch() {
        Ordem vendaMariana = new Ordem("Mariana", TipoOrdem.VENDA, 24.00);
        Ordem compraJoaquim = new Ordem("Joaquim", TipoOrdem.COMPRA, 24.00);

        // Act
        acaoBB.registrarOrdem(vendaMariana);
        acaoBB.registrarOrdem(compraJoaquim);

        // Assert
        assertEquals(0, acaoBB.totalOrdens()); // Ordens removidas 
        assertEquals(24.00, acaoBB.getValor()); // Valor atualizado para o match 
    }
}