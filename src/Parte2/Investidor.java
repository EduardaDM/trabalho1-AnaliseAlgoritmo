package Parte2;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Investidor { 

    private final String nome;
    private final List<String> notificacoes;
    private final List<OrdemCondicional> ordensProgramadas; // O investidor gerencia suas condições

    public Investidor(String nome) {
        this.nome = Objects.requireNonNull(nome, "Nome é obrigatório");
        this.notificacoes = new ArrayList<>();
        this.ordensProgramadas = new ArrayList<>();
    }

    public String getNome() { return nome; }
    public List<String> getNotificacoes() { return new ArrayList<>(notificacoes); }
    public int totalNotificacoes() { return notificacoes.size(); }

    public void registrarOrdem(Acao acao, TipoOrdem tipo, double valor) {
        acao.registrarOrdem(new Ordem(nome, tipo, valor));
    }

    public void cadastrarEmAcao(Acao acao) {
        acao.registrarInvestidor(this); // Alinhado com a classe Acao refatorada
    }

    public void descadastrarDeAcao(Acao acao) {
        acao.removerInvestidor(this); // Alinhado com a classe Acao refatorada
    }

    // O professor pede para programar ordens baseadas no valor da ação 
    public void programarOrdemCondicional(Acao acao, TipoOrdem tipo, double valorGatilho, TipoCondicao condicao) {
        ordensProgramadas.add(new OrdemCondicional(acao, tipo, valorGatilho, condicao));
    }

    // Único método de atualização (Observer Pattern resolvido)
    public void aoValorAtualizar(Acao acao) {
        String mensagem = String.format("Ação %s atualizada para R$%.2f", acao.getNome(), acao.getValor());
        notificacoes.add(mensagem);
        System.out.printf("[%s] %s%n", nome, mensagem);

        verificarOrdensProgramadas(acao);
    }

    // Algoritmo interno para disparar ordens agendadas
    private void verificarOrdensProgramadas(Acao acao) {
        List<OrdemCondicional> executadas = new ArrayList<>();
        
        for (OrdemCondicional oc : ordensProgramadas) {
            if (oc.getAcao().equals(acao) && oc.condicaoAtingida(acao.getValor())) {
                registrarOrdem(acao, oc.getTipo(), oc.getValorGatilho());
                executadas.add(oc);
            }
        }
        
        // Remove as ordens que já foram disparadas (O(K) onde K é ordens disparadas)
        ordensProgramadas.removeAll(executadas); 
    }
}