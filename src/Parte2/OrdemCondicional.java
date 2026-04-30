package Parte2;

public class OrdemCondicional {
    private final Acao acao;
    private final TipoOrdem tipo;
    private final double valorGatilho;
    private final TipoCondicao condicao;

    public OrdemCondicional(Acao acao, TipoOrdem tipo, double valorGatilho, TipoCondicao condicao) {
        this.acao = acao;
        this.tipo = tipo;
        this.valorGatilho = valorGatilho;
        this.condicao = condicao;
    }

    public boolean condicaoAtingida(double valorAtualAcao) {
        if (condicao == TipoCondicao.MENOR_OU_IGUAL) {
            return valorAtualAcao <= valorGatilho;
        } else {
            return valorAtualAcao >= valorGatilho;
        }
    }

    public Acao getAcao() { return acao; }
    public TipoOrdem getTipo() { return tipo; }
    public double getValorGatilho() { return valorGatilho; }
}