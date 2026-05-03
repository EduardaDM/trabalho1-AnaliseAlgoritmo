package Parte3.facade;

import Parte3.interfaces.ArCondicionado;
import Parte3.interfaces.Lampada;
import Parte3.interfaces.Persiana;

import java.util.Map;
import java.util.LinkedHashMap;

public class ControleCasaInteligente {
        private static final int TEMPERATURA_MODO_TRABALHO = 25;

    private final Map<String, Lampada> lampadas;
    private final Map<String, Persiana> persianas;
    private final Map<String, ArCondicionado> arCondicionados;

    public ControleCasaInteligente(Map<String, Lampada> lampadas, Map<String, Persiana> persianas,
            Map<String, ArCondicionado> arCondicionados) {
        this.lampadas = new LinkedHashMap<>(lampadas);
        this.persianas = new LinkedHashMap<>(persianas);
        this.arCondicionados = new LinkedHashMap<>(arCondicionados);
    }

    // Registros dos dispositivos
    public void adicionarLampada(String nome, Lampada lampada) {
        lampadas.put(nome, lampada);
    }
    public void adicionarPersiana(String nome, Persiana persiana) {
        persianas.put(nome, persiana);
    }
    public void adicionarArCondicionado(String nome, ArCondicionado ar) {
        arCondicionados.put(nome, ar);
    }

    //Controle individual (nome -> identificar setor de onde esta o disp)
    public void ligarLampada(String nome, Lampada lampada) {
        buscaLampada(nome).ligar();
    }
    public void desligarLampada(String nome, Lampada lampada) {
        buscaLampada(nome).desligar();
    }

    public void abrirPersiana(String nome, Persiana persiana) {
        buscarPersiana(nome).abrir();
    }
    public void fecharPersiana(String nome, Persiana persiana) {
        buscarPersiana(nome).fechar();
    }

    public void ligarAr(String nome, ArCondicionado ar) {
        buscarArCondicionado(nome).ligar();
    }
    public void desligarAr(String nome, ArCondicionado ar) {
        buscarArCondicionado(nome).desligar();
    }

    public void aumentarTemperaturaAr(String nome) {
        buscarArCondicionado(nome).aumentarTemperatura();
    }
    public void diminuirTemperaturaAr(String nome) {
        buscarArCondicionado(nome).diminuirTemperatura();
    }
    public void definirTemperaturaAr(String nome, int temperatura) {
        buscarArCondicionado(nome).definirTemperatura(temperatura);
    }

    // Controle coletivo
    public void ligarTodasLampadas() {
        lampadas.values().forEach(Lampada::ligar);
    }
    public void desligarTodasLampadas() {
        lampadas.values().forEach(Lampada::desligar);
    }

    public void abrirTodasPersianas() {
        persianas.values().forEach(Persiana::abrir);
    }
    public void fecharTodasPersianas() {
        persianas.values().forEach(Persiana::fechar);
    }

    public void ligarTodosArs() {
        arCondicionados.values().forEach(ArCondicionado::ligar);
    }
    public void desligarTodosArs() {
        arCondicionados.values().forEach(ArCondicionado::desligar);
    }
    public void definirTemperaturaTodos(int temperatura) {
        arCondicionados.values().forEach(ar -> ar.definirTemperatura(temperatura));
    }

    // == MODOS ==

    /**
     * Modo Sono: desliga luzes e ar-condicionado, fecha persianas.
     */
    public void ativarModoSono() {
        desligarTodasLampadas();
        desligarTodosArs();
        fecharTodasPersianas();
    }

    /**
     * Modo Trabalho: liga luzes e ar-condicionado na temperatura 25, abre
     * persianas.
     */
    public void ativarModoTrabalho() {
        ligarTodasLampadas();
        ligarTodosArs();
        definirTemperaturaTodos(TEMPERATURA_MODO_TRABALHO);
        abrirTodasPersianas();
    }

    //Buscas internas -> evitar repeticao
    private Lampada buscaLampada(String nome) {
        Lampada lampada = lampadas.get(nome);
        if (lampada == null) throw new IllegalArgumentException("Lampada '" + nome + "' não encontrada.");
        return lampada;
    }

    private Persiana buscarPersiana(String nome) {
        Persiana persiana = persianas.get(nome);
        if (persiana == null) throw new IllegalArgumentException("Persiana '" + nome + "' não encontrada.");
        return persiana;
    }

    private ArCondicionado buscarArCondicionado(String nome) {
        ArCondicionado ar = arCondicionados.get(nome);
        if (ar == null) throw new IllegalArgumentException("Ar-condicionado '" + nome + "' não encontrado.");
        return ar;
    }
}
