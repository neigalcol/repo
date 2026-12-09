package complejo;

public class complejo {

    private double imaginario;
    private double real;

    public complejo(){
        this(1,5);
    }

    public complejo(double imaginario, double real){
        this.real = real;
        this.imaginario = imaginario;
    }

    public double getReal(){
        return real;
    }
    public double getImaginario(){
        return imaginario;
    }

    public complejo suma(complejo otro){

    }
}
