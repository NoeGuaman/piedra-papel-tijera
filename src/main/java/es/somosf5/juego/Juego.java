package es.somosf5.juego;

/**
 * Logica del juego Piedra, Papel o Tijera.
 * Aqui no se lee ni se escribe nada por pantalla: solo reglas.
 * Por eso es facil de probar con tests.
 */
public class Juego {

    public static final String PIEDRA = "piedra";
    public static final String PAPEL = "papel";
    public static final String TIJERA = "tijera";

    /**
     * Decide quien gana una ronda.
     *
     * @param jugador jugada de la persona
     * @param maquina jugada del ordenador
     * @return "jugador", "maquina" o "empate"
     */
    public static String ganador(String jugador, String maquina) {
        if (jugador.equals(maquina)) {
            return "empate!";
        }
        if (gana(jugador, maquina)) {
            return "jugador";
        }
        return "maquina";
    }

    /** Devuelve true si la jugada a vence a la jugada b. */
    private static boolean gana(String a, String b) {
        return (a.equals(PIEDRA) && b.equals(TIJERA))
                || (a.equals(TIJERA) && b.equals(PAPEL))
                || (a.equals(PAPEL) && b.equals(PIEDRA));
    }
}
