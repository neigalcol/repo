package cuenta_bancaria;

public class cuenta {

    private double saldo;

    public double getSaldo(){
        return saldo;
    }
    public void ingreso(double ingreso){
        saldo += ingreso;

    }
    public double reintegro(double reintegro){
        if (saldo >= reintegro){
            saldo -= reintegro;
            return reintegro;
        }
        return 0;
    }

    public boolean transefericia(cuenta cuentaDestino, double cantidad){
        if (saldo >= cantidad){
            saldo -= cantidad;
            cuentaDestino.ingreso(cantidad);
            return true;
        }
        return false;
    }
}
