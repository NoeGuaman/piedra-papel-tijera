package es.somosf5.juego;

import java.util.Random;
import java.util.Scanner;

/** Menu de consola para jugar contra el ordenador. */
public class App {

    private static final String[] JUGADAS = {Juego.PIEDRA, Juego.PAPEL, Juego.TIJERA};

    public static void main(String[] args) {
        // La clave NUNCA se escribe en el codigo: se lee de una variable de entorno.
        String apiKey = System.getenv("API_KEY");
        if (apiKey == null || apiKey.isBlank()) {
            System.out.println("[modo offline] Sin API_KEY: las puntuaciones no se guardan online.");
        } else {
            System.out.println("[modo online] API_KEY encontrada. Conectado al servidor de puntuaciones.");
        }

        Scanner teclado = new Scanner(System.in);
        Random azar = new Random();

        System.out.println("=== PIEDRA, PAPEL O TIJERA ===");
        while (true) {
            System.out.print("Elige piedra, papel o tijera (o 'salir'): ");
            if (!teclado.hasNextLine()) {
                break;
            }
            String jugador = teclado.nextLine().trim().toLowerCase();
            if (jugador.equals("salir")) {
                break;
            }
            String maquina = JUGADAS[azar.nextInt(JUGADAS.length)];
            System.out.println("La maquina elige: " + maquina);
            System.out.println("Resultado: " + Juego.ganador(jugador, maquina));
        }
        System.out.println("Gracias por jugar!");
    }
}
