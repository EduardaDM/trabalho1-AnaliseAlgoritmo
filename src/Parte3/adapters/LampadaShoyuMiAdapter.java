package Parte3.adapters;
import Parte3.interfaces.Lampada;
import Parte3.algoritmos.LampadaShoyuMi;

public class LampadaShoyuMiAdapter implements Lampada{
    private final LampadaShoyuMi lampada;
    private boolean ligada;

    public LampadaShoyuMiAdapter(LampadaShoyuMi lampada) {
        this.lampada = lampada;
        this.ligada = false;
    }

    public void ligar() {
        lampada.ligar();
        ligada = true;
    }

    public void desligar() {
        lampada.desligar();
        ligada = false;
    }

    public boolean estaLigada() {
        return ligada;
    }
}