package num_racionales;

import java.util.Scanner;

public class Racionales {

    private int denominador;
    private int numerador;

    public Racionales(){
        numerador = 0;
        denominador = 1;
    }

    public Racionales(int numerador, int denominador){
        this.numerador = numerador;

        if (denominador == 0){
            this.denominador = 1;
            //Sout: Debes incluir un valor que no sea 0
        } else {
            this.denominador = denominador;
        }
    }

    public int getNumerador(){
        return numerador;
    }

    public int getDenominador(){
        return denominador;
    }

    public void leer(){
        Scanner sc = new Scanner(System.in);
        numerador = sc.nextInt();
        denominador = sc.nextInt();

        if (denominador == 0){
            denominador = 1;
        }
    }

    public Racionales suma(Racionales otro){
        int numerador2 = otro.getNumerador();
        int denominador2 = otro.getDenominador();

        int numResultado = (this.numerador * denominador2) + (numerador2 * this.denominador);
        int denResultado = this.denominador + denominador2;

        return new Racionales(numResultado, denResultado);
    }

    public Racionales resta(Racionales otro){
        int numerador2 = otro.getNumerador();
        int denominador2 = otro.getDenominador();

        int numResultado = (this.numerador * denominador2) - (this.denominador * numerador2);
        int denResultado = this.denominador * denominador2;

        return new Racionales(numResultado, denResultado);
    }
}
