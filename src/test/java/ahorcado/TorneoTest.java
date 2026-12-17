package ahorcado;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TorneoTest {

    @Test
    void losRolesSeAlternanCadaRonda() {
        Torneo t = new Torneo("Ana", "Luis");
        assertEquals(0, t.getQuienPropone());
        assertEquals(1, t.getQuienAdivina());
        t.registrarRonda(true);
        assertEquals(1, t.getQuienPropone());
        assertEquals(0, t.getQuienAdivina());
    }

    @Test
    void ganaLaRondaQuienAdivinaSiAcierta() {
        Torneo t = new Torneo("Ana", "Luis");
        t.registrarRonda(true);
        assertEquals(1, t.getVictorias(1));
        assertEquals(0, t.getVictorias(0));
    }

    @Test
    void ganaLaRondaQuienProponeSiNoSeAdivina() {
        Torneo t = new Torneo("Ana", "Luis");
        t.registrarRonda(false);
        assertEquals(1, t.getVictorias(0));
    }

    @Test
    void terminaCuandoAlguienLlegaATres() {
        Torneo t = new Torneo("Ana", "Luis");
        t.registrarRonda(false); // ronda 1: propone Ana y gana Ana
        t.registrarRonda(true);  // ronda 2: adivina Ana y gana Ana
        assertFalse(t.haTerminado());
        t.registrarRonda(false); // ronda 3: propone Ana y gana Ana
        assertTrue(t.haTerminado());
        assertEquals("Ana", t.getGanador());
        assertEquals("Ana 3 - 0 Luis", t.getMarcador());
    }
}