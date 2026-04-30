package Parte1.entrega;

public class RetiradaLocal implements ModalidadeEntrega {

    @Override
    public double calcular(double pesoEmGramas) {
        return 0.00;
    }

    @Override
    public String getNome() {
        return "Retirada no Local";
    }
}
