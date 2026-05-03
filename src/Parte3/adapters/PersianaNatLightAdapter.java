package Parte3.adapters;

import Parte3.algoritmos.PersianaNatLight;
import Parte3.interfaces.Persiana;

public class PersianaNatLightAdapter implements Persiana {
    private PersianaNatLight persiana;
    private boolean aberta;

    public PersianaNatLightAdapter(PersianaNatLight persiana) {
        this.persiana = persiana;
        this.aberta = false;
    }

    @Override
    public void abrir() {
        try {
            if (!persiana.estaPalhetaAberta()) {
                persiana.abrirPalheta();
            }
            if (!persiana.estaPalhetaErguida()) {
                persiana.subirPalheta();
            }
            this.aberta = true;
        } catch (Exception e) {
            throw new RuntimeException("Falha ao abrir a Persiana NatLight", e);
        }
    }

    @Override
    public void fechar() {
        try {
            if (persiana.estaPalhetaErguida()) {
                persiana.descerPalheta();
            }
            if (persiana.estaPalhetaAberta()) {
                persiana.fecharPalheta();
            }
            this.aberta = false;

        } catch (Exception e) {
            throw new RuntimeException("Falha ao fechar a Persiana NatLight", e);
        }
    }

    @Override
    public boolean estaAberta() {
        return this.aberta;
    }
}