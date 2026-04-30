package Parte2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InvestidorTest {

    @Test
    void deveDispararOrdemCondicionalQuandoValorAtingirGatilho() {
        // Arrange
        Acao acao = new Acao("Petrobras", 30.00);
        Investidor carlos = new Investidor("Carlos");
        carlos.cadastrarEmAcao(acao);
        
        // Carlos quer COMPRAR se o preço cair para <= 28.00
        carlos.programarOrdemCondicional(acao, TipoOrdem.COMPRA, 28.00, TipoCondicao.MENOR_OU_IGUAL);

        // Act - Alguém faz o preço cair para 28.00
        Ordem venda = new Ordem("Mercado", TipoOrdem.VENDA, 28.00);
        Ordem compra = new Ordem("Outro", TipoOrdem.COMPRA, 28.00);
        acao.registrarOrdem(venda);
        acao.registrarOrdem(compra); // Match ocorre, preço cai para 28.00 e notifica Carlos

        // Assert
        // Como o preço caiu, Carlos deve ter disparado sua ordem de compra de 28.00
        assertEquals(1, acao.totalOrdens()); 
        Ordem ordemNoLivro = acao.getOrdens().get(0);
        assertEquals("Carlos", ordemNoLivro.getNomeInvestidor());
        assertEquals(TipoOrdem.COMPRA, ordemNoLivro.getTipo());
    }
}