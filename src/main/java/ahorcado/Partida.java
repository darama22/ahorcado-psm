package ahorcado;

import java.util.*;

public class Partida {
    private final String palabra;
    private final Set<Character> acertadas = new HashSet<>();

    private int fallos = 0;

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
        if (palabra.indexOf(letra) >= 0) {
            acertadas.add(letra);
            return true;
        }
        fallos++;
        return false;
    }

    public int getFallos() {
        return fallos;
    }

    public boolean palabraCompleta() {
        return !getPalabraConGuiones().contains("_");
    }
}