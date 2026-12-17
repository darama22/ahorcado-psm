package ahorcado;

import java.util.*;

public class Partida {
    private final String palabra;
    private final Set<Character> acertadas = new HashSet<>();
    private final Set<Character> probadas = new HashSet<>();

    private int fallos = 0;

    public static final int MAX_FALLOS = 6;

    public Partida(String palabra) {
        this.palabra = palabra;
    }

    public String getPalabraConGuiones() {
        StringBuilder sb = new StringBuilder();
        for (char c : palabra.toCharArray()) {
            sb.append(acertadas.contains(c) ? c : '_').append(' ');
        }
        return sb.toString().trim();
    }

    public boolean probarLetra(char letra) {
        probadas.add(letra);
        if (palabra.indexOf(letra) >= 0) {
            acertadas.add(letra);
            return true;
        }
        fallos++;
        return false;
    }

    public boolean yaProbada(char letra) {
        return probadas.contains(letra);
    }

    public int getFallos() {
        return fallos;
    }

    public boolean palabraCompleta() {
        return !getPalabraConGuiones().contains("_");
    }

    public int getIntentosRestantes() {
        return MAX_FALLOS - fallos;
    }

    public boolean haGanado() {
        return palabraCompleta();
    }

    public boolean haPerdido() {
        return fallos >= MAX_FALLOS;
    }

    public String getPalabra() {
        return palabra;
    }
}