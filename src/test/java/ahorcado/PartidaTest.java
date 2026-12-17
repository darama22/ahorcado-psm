package ahorcado;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PartidaTest {

    @Test
    void muestraGuionesAlEmpezar() {
        Partida p = new Partida("casa");
        assertEquals("_ _ _ _", p.getPalabraConGuiones());
    }

    @Test
    void letraAcertadaSeMuestraEnTodasSusPosiciones() {
        Partida p = new Partida("casa");
        assertTrue(p.probarLetra('a'));
        assertEquals("_ a _ a", p.getPalabraConGuiones());
        assertEquals(0, p.getFallos());
    }

    @Test
    void letraFalladaSumaUnFallo() {
        Partida p = new Partida("casa");
        assertFalse(p.probarLetra('z'));
        assertEquals(1, p.getFallos());
        assertEquals(5, p.getIntentosRestantes());
    }

    @Test
    void seGanaAlCompletarLaPalabra() {
        Partida p = new Partida("sol");
        p.probarLetra('s');
        p.probarLetra('o');
        p.probarLetra('l');
        assertTrue(p.haGanado());
        assertFalse(p.haPerdido());
    }

    @Test
    void sePierdeConSeisFallos() {
        Partida p = new Partida("sol");
        for (char c : "abcdef".toCharArray()) {
            p.probarLetra(c);
        }
        assertTrue(p.haPerdido());
        assertFalse(p.haGanado());
    }

    @Test
    void letraRepetidaSeDetecta() {
        Partida p = new Partida("casa");
        assertFalse(p.yaProbada('z'));
        p.probarLetra('z');
        assertTrue(p.yaProbada('z'));
        p.probarLetra('a');
        assertTrue(p.yaProbada('a'));
    }
}