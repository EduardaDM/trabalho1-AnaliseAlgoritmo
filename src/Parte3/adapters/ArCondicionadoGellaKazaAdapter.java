package Parte3.adapters;

import Parte3.algoritmos.ArCondicionadoGellaKaza;
import Parte3.interfaces.ArCondicionado;

public class ArCondicionadoGellaKazaAdapter implements ArCondicionado {
    private final ArCondicionadoGellaKaza ar;

    public ArCondicionadoGellaKazaAdapter(ArCondicionadoGellaKaza ar) {
        this.ar = ar;
    }

    @Override
    public void ligar() {
        ar.ativar();
    }

    @Override
    public void desligar() {
        ar.desativar();
    }

    @Override
    public void aumentarTemperatura() {
        ar.aumentarTemperatura();
    }

    @Override
    public void diminuirTemperatura() {
        ar.diminuirTemperatura();
    }

    @Override
    public void definirTemperatura(int temperaturaPedida) {
        if (!estaLigado()) {
            ligar();
        }

        if (temperaturaPedida < 15 || temperaturaPedida > 35) {
            throw new IllegalArgumentException("Temperatura deve ser entre 15 e 35");
        }

        while (ar.getTemperatura() < temperaturaPedida) {
            aumentarTemperatura();
        }
        while (ar.getTemperatura() > temperaturaPedida) {
            diminuirTemperatura();
        }
    }

    @Override
    public int getTemperatura() {
        return ar.getTemperatura();
    }

    @Override
    public boolean estaLigado() {
        return ar.estaLigado();
    }
}