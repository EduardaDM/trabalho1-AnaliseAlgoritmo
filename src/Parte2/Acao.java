package Parte2;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

public class Acao {

    private final String nome;
    private double valor;
    private final List<Ordem> ordens;
    // O(1) para adicionar/remover e impede investidores duplicados
    private final Set<Investidor> investidores; 

    public Acao(String nome, double valor) {
        this.nome = Objects.requireNonNull(nome, "Nome da ação é obrigatório");
        if (nome.isBlank()) {
            throw new IllegalArgumentException("Nome da ação não pode ser vazio");
        }
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor da ação deve ser maior que zero");
        }
        this.valor = valor;
        this.ordens = new ArrayList<>();
        this.investidores = new HashSet<>();
    }

    public String getNome() { return nome; }
    public double getValor() { return valor; }
    public int totalOrdens() { return ordens.size(); }
    public List<Ordem> getOrdens() { return new ArrayList<>(ordens); }

    public void registrarOrdem(Ordem ordem) {
        Objects.requireNonNull(ordem, "Ordem não pode ser nula");
        
        Optional<Ordem> match = encontrarMatch(ordem);
        if (match.isPresent()) {
            executarNegociacao(match.get(), ordem);
        } else {
            ordens.add(ordem);
        }
    }

    public void registrarInvestidor(Investidor investidor) {
        Objects.requireNonNull(investidor, "Investidor não pode ser nulo");
        investidores.add(investidor);
    }

    public void removerInvestidor(Investidor investidor) {
        investidores.remove(investidor);
    }

    private Optional<Ordem> encontrarMatch(Ordem novaOrdem) {
        return ordens.stream()
            .filter(existente -> existente.fazMatchCom(novaOrdem))
            .findFirst();
    }

    private void executarNegociacao(Ordem existente, Ordem nova) {
        ordens.remove(existente); 
        atualizarValor(nova.getValor());
    }

    private void atualizarValor(double novoValor) {
        this.valor = novoValor;
        notificarObservadores();
    }

    private void notificarObservadores() {
        // A cópia defensiva evita ConcurrentModificationException 
        // caso um investidor reaja a atualização removendo a si mesmo da lista
        new ArrayList<>(investidores).forEach(inv -> inv.aoValorAtualizar(this));
    }
}