package Parte1.modelo;

public class Produto {
    private String nome;
    private double valor;
    private double pesoEmGramas;

    public Produto(String nome, double valor, double pesoEmGramas) {
        this.nome = nome;
        this.valor = valor;
        this.pesoEmGramas = pesoEmGramas;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public double getPeso() {
        return pesoEmGramas;
    }

    public void setPeso(double pesoEmGramas) {
        this.pesoEmGramas = pesoEmGramas;
    }
}
