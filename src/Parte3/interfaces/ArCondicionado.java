package Parte3.interfaces;

public interface ArCondicionado {
    void ligar();
    void desligar();
    void aumentarTemperatura();
    void diminuirTemperatura();
    void definirTemperatura(int temperatura);
    
    int getTemperatura();
    boolean estaLigado();
}