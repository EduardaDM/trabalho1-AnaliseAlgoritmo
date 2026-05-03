package Parte3.adapters;
import Parte3.interfaces.Lampada;
import Parte3.algoritmos.LampadaPhellipes;

public class LampadaPhellipesAdapter implements Lampada {
    private LampadaPhellipes lampada;
    private int intensidade;

    public LampadaPhellipesAdapter(LampadaPhellipes lampada) {
        this.lampada = lampada;
        this.intensidade = 0; // Intensidade inicial
    }

    @Override
    public void ligar() {
        lampada.setIntensidade(100);
        intensidade = 100;
        ;
    }

    @Override
    public void desligar() {
        lampada.setIntensidade(0);
        intensidade = 0;
    }
    
    public boolean estaLigada() {
        return intensidade > 0;
    }
}