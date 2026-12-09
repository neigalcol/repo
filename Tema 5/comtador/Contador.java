package comtador;

import java.text.CompactNumberFormat;

public class Contador {

    private int valor = 0;

    public void incrementar(){
        valor++;
    }

    public void decrementar(){
        if (valor > 0){
            valor--;
        }
    }

    public int getValor(){
        return valor;
    }

    public void setValor(int nuevoValor){
        if (nuevoValor >= 0){
            valor = nuevoValor;
        }
    }
}
