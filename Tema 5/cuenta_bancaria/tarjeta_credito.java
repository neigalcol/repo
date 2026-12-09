package cuenta_bancaria;

public class tarjeta_credito {
    private cuenta cuenta;

    private double limite;
    private double gastado;
    private double creditoDispo;
    private String numero;

    public String getNumero(){
        return numero;
    }
    public void setCuenta(cuenta cuenta){
        this.cuenta = cuenta;
    }
    public cuenta getCuenta(cuenta cuenta){
        return cuenta;
    }
    public double getCreditoDispo(){
        return creditoDispo;
    }
    public void setCreditoDispo(){

    }

    public boolean pagarCredito(double importe){
        limite = 1000;
        creditoDispo = limite - gastado;

        if (importe <= 0 || importe > getCreditoDispo()){
            return false;
        }else if (creditoDispo >= importe){
            gastado += importe;
            return true;
        }
        return false;
    }

    public boolean pagarDebito(double importe){
        if (importe <= 0 || importe > cuenta.getSaldo()){
            return false;
        }
        cuenta.reintegro(importe);
        return true;
    }
    public boolean liquidar(){
        if (gastado == 0){
            return true;
        }
        if (cuenta.reintegro(gastado) == 0){
            return false;
        }
        gastado = 0;
        return true;
    }
}
