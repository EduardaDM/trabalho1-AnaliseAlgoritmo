package Parte2;

import java.util.Objects;

public class Ordem {

    private final String nomeInvestidor;
    private final TipoOrdem tipo;
    private final double valor;

    public Ordem(String nomeInvestidor, TipoOrdem tipo, double valor) {
        this.nomeInvestidor = Objects.requireNonNull(nomeInvestidor, "Nome é obrigatório");
        this.tipo = Objects.requireNonNull(tipo, "Tipo é obrigatório");
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor da ordem deve ser maior que zero");
        }
        this.valor = valor;
    }

    public boolean fazMatchCom(Ordem outra) {
        return this.tipo != outra.tipo && Double.compare(this.valor, outra.valor) == 0;
    }

    public String getNomeInvestidor() { return nomeInvestidor; }
    public TipoOrdem getTipo() { return tipo; }
    public double getValor() { return valor; }

    @Override
    public String toString() {
        return String.format("Ordem[%s, %s, R$%.2f]", nomeInvestidor, tipo, valor);
    }
}