package Parte1.modelo;

import java.util.ArrayList;
import java.util.List;

import Parte1.entrega.ModalidadeEntrega;

public class Pedido {
    private List<Produto> produtos;
    private ModalidadeEntrega entrega;

    public Pedido(){
        this.produtos=new ArrayList<>();
    }

    public Pedido(ModalidadeEntrega entrega){
        this.produtos=new ArrayList<>();
        this.entrega=entrega;
    }

    public void adicionarProduto(Produto produto){
        this.produtos.add(produto);
    }

    public double getPesoTotal(){
        return produtos.stream()
                .mapToDouble(Produto::getPeso).sum();
    }

    public double getValorProdutos(){
        return produtos.stream()
                .mapToDouble(Produto::getValor).sum();
    }

    public double calcularFrete(){
        return entrega.calcular(getPesoTotal());
    }

    public double getValorTotal(){
        return getValorProdutos()+calcularFrete();
    }

    public List<Produto> getProdutos(){
        return  produtos;
    }

    public ModalidadeEntrega getEntrega(){
        return entrega;
    }

    public void setEntrega(ModalidadeEntrega entrega){
        this.entrega=entrega;
    }
}