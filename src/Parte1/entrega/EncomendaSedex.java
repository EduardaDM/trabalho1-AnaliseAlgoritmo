package Parte1.entrega;

public class EncomendaSedex implements ModalidadeEntrega {
    private static final double TAXA_BASE_ACIMA_1KG=46.50;
    private static final double TAXA_POR_10G_ADICIONAL=1.50;

    @Override
    public double calcular(double pesoEmGramas) {
        if(pesoEmGramas <= 500){
            return 12.50;
        }else if (pesoEmGramas <= 1000){
            return 20.00;
        }else {
            double gramosAcimaDe1kg = pesoEmGramas - 1000;
            double blocoDe100g = Math.ceil(gramosAcimaDe1kg / 100);
            return TAXA_BASE_ACIMA_1KG + (blocoDe100g * TAXA_POR_10G_ADICIONAL);
        }
    }

    @Override
    public String getNome() {
        return "Encomenda Sedex";
    }
}
