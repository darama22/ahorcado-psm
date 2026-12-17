package ahorcado;

public class Torneo {
    public static final int RONDAS_PARA_GANAR = 3;

    private final String[] jugadores;
    private final int[] victorias = new int[2];
    private int ronda = 1;

    public Torneo(String jugador1, String jugador2) {
        jugadores = new String[] { jugador1, jugador2 };
    }

    // En las rondas impares propone el jugador 1 y en las pares el jugador 2
    public int getQuienPropone() {
        return (ronda % 2 == 1) ? 0 : 1;
    }

    public int getQuienAdivina() {
        return 1 - getQuienPropone();
    }

    public String getNombre(int jugador) {
        return jugadores[jugador];
    }

    public void registrarRonda(boolean adivinoLaPalabra) {
        int ganador = adivinoLaPalabra ? getQuienAdivina() : getQuienPropone();
        victorias[ganador]++;
        ronda++;
    }

    public int getRonda() {
        return ronda;
    }

    public int getVictorias(int jugador) {
        return victorias[jugador];
    }

    public boolean haTerminado() {
        return victorias[0] == RONDAS_PARA_GANAR || victorias[1] == RONDAS_PARA_GANAR;
    }

    public String getGanador() {
        return victorias[0] > victorias[1] ? jugadores[0] : jugadores[1];
    }

    public String getMarcador() {
        return jugadores[0] + " " + victorias[0] + " - " + victorias[1] + " " + jugadores[1];
    }
}