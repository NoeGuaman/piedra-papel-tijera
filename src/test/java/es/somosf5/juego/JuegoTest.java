package es.somosf5.juego;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** Tests automaticos: GitHub los ejecuta en cada Pull Request. */
class JuegoTest {

    @Test
    void piedraGanaATijera() {
        assertEquals("jugador", Juego.ganador("piedra", "tijera"));
    }

    @Test
    void tijeraGanaAPapel() {
        assertEquals("jugador", Juego.ganador("tijera", "papel"));
    }

    @Test
    void papelGanaAPiedra() {
        assertEquals("jugador", Juego.ganador("papel", "piedra"));
    }

    @Test
    void laMaquinaTambienPuedeGanar() {
        assertEquals("maquina", Juego.ganador("piedra", "papel"));
    }

    @Test
    void mismaJugadaEsEmpate() {
        assertEquals("empate", Juego.ganador("tijera", "tijera"));
    }
}
