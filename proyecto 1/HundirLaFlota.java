import java.util.Scanner;
public class HundirLaFlota {
    private static Scanner teclado = new Scanner(System.in);

    // ===== COLORES =====

    private static final String RESET = "\u001B[0m";
    private static final String AZUL = "\u001B[94m";
    private static final String VERDE = "\u001B[92m";
    private static final String ROJO = "\u001B[91m";
    private static final String AMARILLO = "\u001B[93m";
    private static final String CIAN = "\u001B[96m";

    public static void main(String[] args) {

        System.out.println("""
            =======================
                Hundir La Flota
               Neizan Gálvez Coll
                DAW 2026/2027
            =======================
            """);

        // CREAR TABLEROS
        char[][] tableroJugador = new char[10][10];
        char[][] tableroDisparos = new char[10][10];
        char[][] tableroPC = new char[10][10];
        char[][] tableroDisparosPc = new char[10][10];

        int[] longitudBarco = {4, 3, 3, 2, 2, 1};

        String jugador = leerNombre();

        // INICIALIZAR TABLEROS
        inicializarTablero(tableroJugador);
        inicializarTablero(tableroDisparos);
        inicializarTablero(tableroPC);
        inicializarTablero(tableroDisparosPc);

        // COLOCAR BARCOS
        visualizarTablero(tableroJugador, tableroDisparos);
        System.out.println();

        colocarBarcosJugador(tableroJugador, tableroDisparos, longitudBarco);
        colocarBarcosPC(tableroPC, longitudBarco);

        // PREPARAR PARTIDA
        int totalCeldas = sumaCeldas(longitudBarco);
        int aciertosJugador = 0;
        int aciertosPC = 0;

        borrarPantalla();

        System.out.println(CIAN + "¡COMIENZA LA PARTIDA!" + RESET);

        System.out.println(
                AZUL + "~ agua" + RESET + "  " +
                        VERDE + "B barco" + RESET + "  " +
                        ROJO + "T tocado" + RESET + "  " +
                        AMARILLO + "* fallo" + RESET
        );

        visualizarTablero(tableroJugador, tableroDisparos);
        System.out.println();

        // BUCLE PRINCIPAL
        while (aciertosJugador < totalCeldas && aciertosPC < totalCeldas) {

            // TURNO DEL JUGADOR
            System.out.println("\n" + VERDE + "===== TU TURNO =====" + RESET);

            if (disparoJugador(tableroDisparos, tableroPC, jugador)) {
                aciertosJugador++;
            }

            // MOSTRAR TABLEROS TRAS EL DISPARO DEL JUGADOR
            visualizarTablero(tableroJugador, tableroDisparos);
            System.out.println();

            // COMPROBAR VICTORIA
            if (aciertosJugador == totalCeldas) {
                break;
            }

            // TURNO DEL ORDENADOR
            System.out.println("\n" + CIAN + "===== TURNO DEL ORDENADOR =====" + RESET);

            if (disparoPC(tableroDisparosPc, tableroJugador)) {
                aciertosPC++;
            } else {
                System.out.println(
                        "\n" + AMARILLO +
                                "El ordenador ha disparado y ha fallado." + RESET
                );
            }

            // MOSTRAR TABLEROS DESPUES DEL DISPARO DEL PC
            visualizarTablero(tableroJugador, tableroDisparos);
            System.out.println();

            // COMPROBAR VICTORIA
            if (aciertosPC == totalCeldas) {
                break;
            }
        }

        // FINAL DE LA PARTIDA
        System.out.println("\n" + CIAN + "===== FIN DE LA PARTIDA =====" + RESET);

        if (aciertosJugador == totalCeldas) {
            System.out.println(
                    VERDE + "¡ENHORABUENA " + jugador + ", HAS GANADO!" + RESET
            );
        } else if (aciertosPC == totalCeldas) {
            System.out.println(
                    ROJO + "Has perdido, suerte la próxima..." + RESET
            );
        }
    }

    // ===== ENTRADA =====

    public static String leerNombre() {

        String jugador;

        do {
            System.out.println("Introduce tu nombre: ");
            jugador = teclado.nextLine();
        } while (jugador.length() == 0);

        return jugador;
    }

    public static int[] leerCoordenada(String mensaje) {

        int fila = -1;
        int columna = -1;

        boolean valida = false;

        do {
            System.out.println(mensaje);

            String coordenada = teclado.nextLine();
            coordenada = coordenada.toUpperCase();

            if (coordenada.length() == 2) {
                if (coordenada.charAt(0) >= 'A' &&
                        coordenada.charAt(0) <= 'J') {

                    if (coordenada.charAt(1) >= '0' &&
                            coordenada.charAt(1) <= '9') {

                        fila = coordenada.charAt(0) - 'A';
                        columna = coordenada.charAt(1) - '0';

                        valida = true;
                    }
                }
            }

            if (!valida) {
                System.out.println(
                        "Coordenadas no detectadas, vuelve a introducirlas"
                );
            }

        } while (!valida);

        return new int[]{fila, columna};
    }

    public static int leerOrientacion() {

        int orientacion = 0;
        boolean orient = false;

        do {
            System.out.println(
                    "¿Hacia dónde quieres orientar el barco? (H, V)"
            );

            String elegirOrientacion = teclado.nextLine();
            elegirOrientacion = elegirOrientacion.toUpperCase();

            if (elegirOrientacion.equals("H")) {
                orientacion = 1;
                orient = true;

            } else if (elegirOrientacion.equals("V")) {
                orientacion = 0;
                orient = true;

            } else {
                System.out.println(
                        "Dirección no válida, introdúcela de nuevo"
                );
            }

        } while (!orient);

        return orientacion;
    }

    // ===== TABLERO =====

    public static void inicializarTablero(char[][] tablero) {

        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[i].length; j++) {
                tablero[i][j] = '~';
            }
        }
    }

    public static void visualizarTablero(
            char[][] tableroJugador, char[][] tableroDisparos) {

        char letra = 'A';

        System.out.print(VERDE + "      TU FLOTA " + RESET);
        System.out.print(CIAN + "               TUS DISPAROS" + RESET);
        System.out.println();

        for (int i = 0; i < tableroJugador.length; i++) {

            System.out.print((char) (letra + i) + " ");

            for (int j = 0; j < tableroJugador[i].length; j++) {
                imprimirCasilla(tableroJugador[i][j]);
            }

            System.out.print("    ");
            System.out.print((char) (letra + i) + " ");

            for (int j = 0; j < tableroDisparos[i].length; j++) {
                imprimirCasilla(tableroDisparos[i][j]);
            }

            System.out.println();
        }

        // NÚMEROS MAPA 1
        System.out.print("  ");
        int numeros = 0;

        for (int i = 0; i < 10; i++) {
            System.out.print(numeros + i + " ");
        }

        // NÚMEROS MAPA 2
        System.out.print("      ");

        for (int i = 0; i < 10; i++) {
            System.out.print(numeros + i + " ");
        }

        System.out.println();
    }

    public static void imprimirCasilla(char casilla) {

        String color = RESET;

        switch (casilla) {
            case '~':
                color = AZUL;
                break;

            case 'B':
                color = VERDE;
                break;

            case 'T':
                color = ROJO;
                break;

            case '*':
                color = AMARILLO;
                break;
        }

        System.out.print(color + casilla + RESET + " ");
    }

    // ===== BARCO =====

    public static boolean cabeBarco(
            char[][] tableroJugador,
            int longitudBarco,
            int fila,
            int columna,
            int orientacion) {

        switch (orientacion) {
            case 1:
                if (columna + longitudBarco > tableroJugador[0].length) {
                    return false;
                }
                break;

            case 0:
                if (fila + longitudBarco > tableroJugador.length) {
                    return false;
                }
                break;
        }

        return true;
    }

    public static boolean hayColision(
            char[][] tableroJugador,
            int longitudBarco,
            int fila,
            int columna,
            int orientacion) {

        switch (orientacion) {
            case 1:
                for (int i = 0; i < longitudBarco; i++) {
                    if (tableroJugador[fila][columna + i] == 'B') {
                        return true;
                    }
                }
                break;

            case 0:
                for (int i = 0; i < longitudBarco; i++) {
                    if (tableroJugador[fila + i][columna] == 'B') {
                        return true;
                    }
                }
                break;
        }

        return false;
    }

    public static boolean colocarBarco(
            char[][] tableroJugador,
            int longitudBarco,
            int fila,
            int columna,
            int orientacion,
            boolean jugador) {

        if (!cabeBarco(tableroJugador, longitudBarco, fila, columna, orientacion)) {
            if (jugador) {
                System.out.println("El barco no cabe ");
            }
            return false;
        }

        if (hayColision(tableroJugador, longitudBarco, fila, columna, orientacion)) {
            if (jugador) {
                System.out.println("El barco choca con otro");
            }
            return false;
        }

        switch (orientacion) {
            case 1:
                for (int i = 0; i < longitudBarco; i++) {
                    tableroJugador[fila][columna + i] = 'B';
                }
                break;

            case 0:
                for (int i = 0; i < longitudBarco; i++) {
                    tableroJugador[fila + i][columna] = 'B';
                }
                break;
        }

        return true;
    }

    public static void colocarBarcosJugador(
            char[][] tableroJugador,
            char[][] tableroDisparos,
            int[] longitudBarco) {

        boolean colocado = false;

        for (int i = 0; i < longitudBarco.length; i++) {
            int longitud = longitudBarco[i];

            do {
                int[] coordenadas = leerCoordenada(
                        "\nIntroduce la coordenada (fila (A-J), columna (0-9)):"
                                + " tamaño = " + longitud
                );

                int orientacion = leerOrientacion();

                if (colocarBarco(tableroJugador, longitudBarco[i],
                        coordenadas[0], coordenadas[1], orientacion, true)) {

                    colocado = true;
                    visualizarTablero(tableroJugador, tableroDisparos);

                } else {
                    colocado = false;
                }

            } while (!colocado);
        }
    }

    public static void colocarBarcosPC(
            char[][] tableroJugador, int[] longitudBarco) {

        for (int i = 0; i < longitudBarco.length; i++) {

            boolean resultado = false;

            while (resultado == false) {

                int filaPC = (int) (Math.random() * 10);
                int columnaPC = (int) (Math.random() * 10);
                int orientacionPC = (int) (Math.random() * 2);

                resultado = colocarBarco(
                        tableroJugador,
                        longitudBarco[i],
                        filaPC,
                        columnaPC,
                        orientacionPC,
                        false
                );
            }
        }
    }

    // ===== DISPAROS =====

    public static boolean disparoJugador(
            char[][] tableroDisparos,
            char[][] tableroPC,
            String nombre) {

        boolean resultado = false;
        int[] coordenadas;

        do {
            coordenadas = leerCoordenada(
                    "\nDispara a alguna coordenada contraria (A-J)(0-9)"
            );

        } while (tableroDisparos[coordenadas[0]][coordenadas[1]] == 'T' ||
                tableroDisparos[coordenadas[0]][coordenadas[1]] == '*');

        if (tableroDisparos[coordenadas[0]][coordenadas[1]] == '~') {

            if (tableroPC[coordenadas[0]][coordenadas[1]] == 'B') {

                tableroDisparos[coordenadas[0]][coordenadas[1]] = 'T';
                tableroPC[coordenadas[0]][coordenadas[1]] = 'T';

                System.out.println(ROJO + "¡TOCADO!" + RESET);
                resultado = true;

            } else {

                tableroDisparos[coordenadas[0]][coordenadas[1]] = '*';
                tableroPC[coordenadas[0]][coordenadas[1]] = '*';

                System.out.println(AMARILLO + "¡Agua!" + RESET);
                resultado = false;
            }
        }

        return resultado;
    }

    public static boolean disparoPC(
            char[][] tableroDisparosPC, char[][] tableroJugador) {

        boolean resultado = false;
        int filaPC;
        int columnaPC;

        do {
            filaPC = (int) (Math.random() * 10);
            columnaPC = (int) (Math.random() * 10);

        } while (tableroDisparosPC[filaPC][columnaPC] == 'T' ||
                tableroDisparosPC[filaPC][columnaPC] == '*');

        if (tableroDisparosPC[filaPC][columnaPC] == '~') {

            if (tableroJugador[filaPC][columnaPC] == 'B') {

                tableroJugador[filaPC][columnaPC] = 'T';
                tableroDisparosPC[filaPC][columnaPC] = 'T';

                System.out.println(ROJO + "¡TE HA DADO!" + RESET);
                resultado = true;

            } else {

                tableroJugador[filaPC][columnaPC] = '*';
                tableroDisparosPC[filaPC][columnaPC] = '*';

                resultado = false;
            }
        }
        return resultado;
    }
    public static int sumaCeldas(int[] unVector) {

        int suma = 0;

        for (int i = 0; i < unVector.length; i++) {
            suma += unVector[i];
        }

        return suma;
    }

    // ===== UTILIDADES =====

    public static void borrarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}