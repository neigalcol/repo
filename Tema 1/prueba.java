import java.util.Scanner;
public class prueba {
    public static void main(String[] args) {
        int n = 5;
        int[] tabla = llenar(n); // ← punto de ruptura aquí
        int suma = sumar(tabla);
        System.out.println("La suma es: " + suma);
    }

    private static int[] llenar(int n) {
        int[] tabla = new int[n];
        for (int i = 0; i < n; i++) {
            tabla[i] = i * 10;
        }
        return tabla;
    }

    private static int sumar(int[] tabla) {
        int suma = 0;
        int n = tabla.length;
        ;
        for (int i = 0; i < n; i++) {
            suma += tabla[i];
        }
        return suma;
    }
}