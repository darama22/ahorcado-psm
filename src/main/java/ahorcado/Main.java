package ahorcado;

public class Main {
    public static void main(String[] args) throws Exception {
        Palabras palabras = new Palabras();
        Partida partida = new Partida(palabras.elegirAleatoria());
        System.out.println("Palabra: " + partida.getPalabraConGuiones());
    }
}