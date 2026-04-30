package Parte1.modelo;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class PedidoTest {
    
    @Test
    void deveSomarPesoDosProdutos() {

        Pedido pedido = new Pedido();

        pedido.adicionarProduto(new Produto("Livro A", 50, 0.4));
        pedido.adicionarProduto(new Produto("Livro B", 70, 0.6));

        assertEquals(1.0, pedido.getPesoTotal());
    }

    @Test
    void deveSomarValorDosProdutos() {

        Pedido pedido = new Pedido();

        pedido.adicionarProduto(new Produto("Livro A", 50, 0.4));
        pedido.adicionarProduto(new Produto("Livro B", 70, 0.6));

        assertEquals(120.0, pedido.getValorTotal());
    }

    @Test
    void deveCalcularFreteComPAC() {

        Pedido pedido = new Pedido();

        pedido.adicionarProduto(new Produto("Livro A", 50, 0.4));
        pedido.adicionarProduto(new Produto("Livro B", 70, 0.4));

        double frete = pedido.calcularFrete();

        assertEquals(10.0, frete);
    }
}