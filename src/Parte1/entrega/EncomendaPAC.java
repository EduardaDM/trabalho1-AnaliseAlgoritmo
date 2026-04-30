package Parte1.entrega;

public class EncomendaPAC implements ModalidadeEntrega {
    @Override
    public double calcular(double pesoEmGramas) {
        if (pesoEmGramas <= 1000){
            return 10.00;
        }else if (pesoEmGramas <= 2000){
            return 15.00;
        }else{
            throw new IllegalArgumentException("PAC não aceita pedidos acima de 2 kg. Peso: "
                            + pesoEmGramas + "g");
        }
    }

    @Override
    public String getNome() {
        return "Encomenda PAC";
    }
}