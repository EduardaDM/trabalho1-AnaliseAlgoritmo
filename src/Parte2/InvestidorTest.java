package Parte2;

import org.junit.Test;
import static org.junit.Assert.*;

public class InvestidorTest {

    @Test
    public void deveDispararOrdemCondicionalQuandoValorAtingirGatilho() {
        // Arrange
        Acao acao = new Acao("Petrobras", 30.00);
        Investidor carlos = new Investidor("Carlos");
        carlos.cadastrarEmAcao(acao);
        
        // Carlos quer COMPRAR se o preço cair para <= 28.00
        carlos.programarOrdemCondicional(acao, TipoOrdem.COMPRA, 28.00, TipoCondicao.MENOR_OU_IGUAL);

        // Act - Alteramos o preço da ação diretamente para 28.00 via negociação
        Ordem venda = new Ordem("Mercado", TipoOrdem.VENDA, 28.00);
        Ordem compra = new Ordem("Outro", TipoOrdem.COMPRA, 28.00);
        
        acao.registrarOrdem(venda);
        acao.registrarOrdem(compra); // Match ocorre, preço cai para 28.00 e notifica Carlos

        // Assert
        assertEquals("A ordem condicional deve ter sido lançada", 1, acao.totalOrdens());
        Ordem ordemNoLivro = acao.getOrdens().get(0);
        assertEquals("Carlos", ordemNoLivro.getNomeInvestidor());
        assertEquals(TipoOrdem.COMPRA, ordemNoLivro.getTipo());
    }
}