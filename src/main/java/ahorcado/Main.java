package ahorcado;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Palabras palabras = new Palabras();
        Partida partida = new Partida(palabras.elegirAleatoria());
        Scanner sc = new Scanner(System.in);

        while (!partida.haGanado() && !partida.haPerdido()) {
            System.out.println();
            System.out.println("Palabra: " + partida.getPalabraConGuiones());
            System.out.println(Dibujo.getDibujo(partida.getFallos()));
            System.out.println("Intentos restantes: " + partida.getIntentosRestantes());
            System.out.print("Introduce una letra: ");
            String entrada = sc.nextLine().trim().toLowerCase();

            if (entrada.length() != 1 || !Character.isLetter(entrada.charAt(0))) {
                System.out.println("Error: introduce solo una letra.");
                continue;
            }
            if (partida.yaProbada(entrada.charAt(0))) {
                System.out.println("Ya has probado esa letra.");
                continue;
            }

            if (partida.probarLetra(entrada.charAt(0))) {
                System.out.println("¡Bien! La letra está en la palabra.");
            } else {
                System.out.println("La letra no está.");
            }
        }
        System.out.println();
        System.out.println(Dibujo.getDibujo(partida.getFallos()));
        if (partida.haGanado()) {
            System.out.println("¡Has ganado! La palabra era: " + partida.getPalabra());
        } else {
            System.out.println("Has perdido. La palabra era: " + partida.getPalabra());
        }
    }
}