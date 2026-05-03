package Parte1.modelo;

import org.junit.Test;
import static org.junit.Assert.*;
import Parte1.entrega.EncomendaPAC;

public class PedidoTest {
    
    @Test
    public void deveSomarPesoDosProdutos() {
        Pedido pedido = new Pedido();
        pedido.adicionarProduto(new Produto("Livro A", 50.0, 0.4));
        pedido.adicionarProduto(new Produto("Livro B", 70.0, 0.6));

        assertEquals(1.0, pedido.getPesoTotal(), 0.0);
    }

    @Test
    public void deveSomarValorDosProdutos() {
        Pedido pedido = new Pedido();
        pedido.adicionarProduto(new Produto("Livro A", 50.0, 400.0));
        pedido.adicionarProduto(new Produto("Livro B", 70.0, 600.0));

        assertEquals(120.0, pedido.getValorProdutos(), 0.0);
    }

    @Test
    public void deveCalcularFreteComPAC() {
        // No seu teste original faltou "injetar" a estratégia de entrega no pedido.
        // O padrão Strategy exige que o Pedido saiba qual modalidade usar.
        Pedido pedido = new Pedido(new EncomendaPAC()); 
        
        // Cuidado com os pesos! Na sua classe de frete a regra é em GRAMAS (1000g).
        // Aqui no teste você cadastrou produtos com peso 0.4 e 0.6. A soma dá 1.0.
        // O frete para 1.0 grama cai na regra "<= 1000", então o frete será 10.00.
        pedido.adicionarProduto(new Produto("Livro A", 50.0, 0.4));
        pedido.adicionarProduto(new Produto("Livro B", 70.0, 0.6));

        double frete = pedido.calcularFrete();

        assertEquals(10.0, frete, 0.0);
    }
}