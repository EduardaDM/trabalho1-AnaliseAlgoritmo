package Parte2;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class AcaoTest {

    private Acao acaoBB;
    private Investidor mariana;
    private Investidor joaquim;

    @Before
    public void setUp() {
        acaoBB = new Acao("Banco do Brasil", 23.00);
        mariana = new Investidor("Mariana");
        joaquim = new Investidor("Joaquim");
        
        // As linhas abaixo foram corrigidas. Apenas os investidores se cadastram!
        mariana.cadastrarEmAcao(acaoBB);
        joaquim.cadastrarEmAcao(acaoBB);
    }

    @Test
    public void deveAdicionarOrdemNaListaQuandoNaoHouverMatch() {
        Ordem compra = new Ordem("Joaquim", TipoOrdem.COMPRA, 24.00);
        acaoBB.registrarOrdem(compra);

        assertEquals("A ordem deve ir para a lista de espera", 1, acaoBB.totalOrdens());
        assertEquals("O valor da ação não deve mudar sem match", 23.00, acaoBB.getValor(), 0.0); 
    }

    @Test
    public void deveExecutarOrdemRemoverDaListaEAtualizarValorQuandoHouverMatch() {
        Ordem vendaMariana = new Ordem("Mariana", TipoOrdem.VENDA, 24.00);
        Ordem compraJoaquim = new Ordem("Joaquim", TipoOrdem.COMPRA, 24.00);

        acaoBB.registrarOrdem(vendaMariana);
        acaoBB.registrarOrdem(compraJoaquim);

        assertEquals("As ordens devem ser removidas da lista após o match", 0, acaoBB.totalOrdens()); 
        assertEquals("O valor da ação deve atualizar para o valor do último match", 24.00, acaoBB.getValor(), 0.0);
    }
}