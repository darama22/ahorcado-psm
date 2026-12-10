package ahorcado;

public class Dibujo {
    private static final String[] ETAPAS = {
            "  +---+\n  |   |\n      |\n      |\n      |\n=========",
            "  +---+\n  |   |\n  O   |\n      |\n      |\n=========",
            "  +---+\n  |   |\n  O   |\n  |   |\n      |\n=========",
            "  +---+\n  |   |\n  O   |\n /|   |\n      |\n=========",
            "  +---+\n  |   |\n  O   |\n /|\\  |\n      |\n=========",
            "  +---+\n  |   |\n  O   |\n /|\\  |\n /    |\n=========",
            "  +---+\n  |   |\n  O   |\n /|\\  |\n / \\  |\n========="
    };

    public static String getDibujo(int fallos) {
        return ETAPAS[fallos];
    }
}
