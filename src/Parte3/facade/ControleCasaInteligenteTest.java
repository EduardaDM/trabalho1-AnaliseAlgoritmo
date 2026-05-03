package Parte3.facade;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

import Parte3.adapters.*;
import Parte3.algoritmos.*;
import Parte3.interfaces.*;

import java.util.HashMap;

public class ControleCasaInteligenteTest {

    private ControleCasaInteligente casa;
    private Lampada lampadaQuarto;
    private Persiana persianaSala;
    private ArCondicionado arEscritorio;

    @Before 
    public void setUp() {
        lampadaQuarto = new LampadaPhellipesAdapter(new LampadaPhellipes());
        persianaSala = new PersianaNatLightAdapter(new PersianaNatLight());
        arEscritorio = new ArCondicionadoGellaKazaAdapter(new ArCondicionadoGellaKaza());

        casa = new ControleCasaInteligente(new HashMap<>(), new HashMap<>(), new HashMap<>());
        
        casa.adicionarLampada("Quarto", lampadaQuarto);
        casa.adicionarPersiana("Sala", persianaSala);
        casa.adicionarArCondicionado("Escritorio", arEscritorio);
    }

    @Test
    public void deveAtivarModoSonoCorretamente() {
        lampadaQuarto.ligar();
        arEscritorio.ligar();
        persianaSala.abrir();

        casa.ativarModoSono();

        // No JUnit 4, a mensagem vem antes da validação
        assertFalse("A lâmpada deveria estar desligada", lampadaQuarto.estaLigada());
        assertFalse("O ar condicionado deveria estar desligado", arEscritorio.estaLigado());
        assertFalse("A persiana deveria estar fechada", persianaSala.estaAberta());
    }

    @Test
    public void deveAtivarModoTrabalhoCorretamente() {
        lampadaQuarto.desligar();
        arEscritorio.desligar();
        persianaSala.fechar();

        casa.ativarModoTrabalho();

        assertTrue("A lâmpada deveria estar ligada", lampadaQuarto.estaLigada());
        assertTrue("O ar condicionado deveria estar ligado", arEscritorio.estaLigado());
        assertEquals("O ar deveria estar em 25 graus", 25, arEscritorio.getTemperatura());
        assertTrue("A persiana deveria estar aberta", persianaSala.estaAberta());
    }
    
    @Test
    public void deveDefinirTemperaturaDoGellaKazaGradativamente() {
        arEscritorio.ligar(); 
        
        casa.definirTemperaturaTodos(20);
        
        assertEquals("A temperatura deve descer para 20 corretamente", 20, arEscritorio.getTemperatura());
    }
}