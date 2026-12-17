package ahorcado;

import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws Exception {
        System.out.println("1) Un jugador");
        System.out.println("2) Dos jugadores (al mejor de cinco)");
        System.out.print("Elige modo: ");
        String modo = sc.nextLine().trim();

        if (modo.equals("2")) {
            jugarTorneo();
        } else {
            Palabras palabras = new Palabras();
            jugarPartida(new Partida(palabras.elegirAleatoria()));
        }
    }

    private static void jugarTorneo() {
        System.out.print("Nombre del jugador 1: ");
        String j1 = sc.nextLine().trim();
        System.out.print("Nombre del jugador 2: ");
        String j2 = sc.nextLine().trim();
        Torneo torneo = new Torneo(j1, j2);

        while (!torneo.haTerminado()) {
            String propone = torneo.getNombre(torneo.getQuienPropone());
            String adivina = torneo.getNombre(torneo.getQuienAdivina());
            System.out.println();
            System.out.println("Ronda " + torneo.getRonda() + ": " + propone + " propone y " + adivina + " adivina.");

            String palabra = pedirPalabraOculta(propone);
            boolean adivinada = jugarPartida(new Partida(palabra));
            torneo.registrarRonda(adivinada);
            System.out.println("Marcador: " + torneo.getMarcador());
        }
        System.out.println();
        System.out.println("¡" + torneo.getGanador() + " gana el torneo!");
    }

    private static String pedirPalabraOculta(String nombre) {
        while (true) {
            System.out.print(nombre + ", escribe la palabra oculta: ");
            String palabra = sc.nextLine().trim().toLowerCase();
            if (!palabra.isEmpty() && palabra.chars().allMatch(Character::isLetter)) {
                for (int i = 0; i < 40; i++) {
                    System.out.println();
                }
                return palabra;
            }
            System.out.println("Error: la palabra solo puede tener letras.");
        }
    }

    // Juega una partida completa y devuelve true si se adivina la palabra
    private static boolean jugarPartida(Partida partida) {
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
        return partida.haGanado();
    }
}