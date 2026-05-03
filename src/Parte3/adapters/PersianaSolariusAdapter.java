package Parte3.adapters;

import Parte3.algoritmos.PersianaSolarius;
import Parte3.interfaces.Persiana;

public class PersianaSolariusAdapter implements Persiana {
    private PersianaSolarius persiana;
     private boolean aberta;

    public PersianaSolariusAdapter(PersianaSolarius persiana) {
        this.persiana = persiana;
        this.aberta = true;
    }

    @Override
    public void abrir() {
        persiana.subirPersiana();
        aberta = true;
    }

    @Override
    public void fechar() {
        persiana.descerPersiana();
        aberta = false;
    }

    @Override
    public boolean estaAberta() {
        return aberta;
    }
}