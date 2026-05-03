package Parte3.adapters;

import Parte3.algoritmos.ArCondicionadoVentoBaumn;
import Parte3.interfaces.ArCondicionado;

public class ArCondicionadoVentoBaumnAdapter implements ArCondicionado {
    private ArCondicionadoVentoBaumn ar;
    private boolean ligado;
    private int temperatura;

    public ArCondicionadoVentoBaumnAdapter(ArCondicionadoVentoBaumn ar) {
        this.ar = ar;
        ligado = false;
        temperatura = 24;
    }

    @Override
    public void ligar() {
        ar.ligar();
        ligado = true;
    }

    @Override
    public void desligar() {
        ar.desligar();
        ligado = false;
    }

    @Override
    public void aumentarTemperatura() {
        definirTemperatura(temperatura + 1);
    }

    @Override
    public void diminuirTemperatura() {
        definirTemperatura(temperatura - 1);
    }

    @Override
    public void definirTemperatura(int temperatura) {
        this.temperatura = temperatura;
    }

    @Override
    public int getTemperatura() {
        return temperatura;
    }

    @Override
    public boolean estaLigado() {
        return ligado;
    }
}
