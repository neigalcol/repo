public class EJERCICIO_2 {

    private double saldo;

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

    public boolean transefericia(EJERCICIO_2 cuentaDestino, double cantidad){
        if (saldo >= cantidad){
            saldo -= cantidad;
            cuentaDestino.ingreso(cantidad);
            return true;
        }
        return false;
    }
}
