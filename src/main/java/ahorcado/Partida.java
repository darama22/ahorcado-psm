package ahorcado;

import java.util.*;

public class Partida {
    private final String palabra;
    private final Set<Character> acertadas = new HashSet<>();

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
}