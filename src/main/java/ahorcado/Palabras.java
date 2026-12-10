package ahorcado;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class Palabras {
    private final List<String> lista = new ArrayList<>();
    private final Random random = new Random();

    public Palabras() throws IOException {
        InputStream in = Palabras.class.getResourceAsStream("/palabras.txt");
        BufferedReader br = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8));
        String linea;
        while ((linea = br.readLine()) != null) {
            if (!linea.isBlank()) lista.add(linea.trim().toLowerCase());
        }
    }

    public String elegirAleatoria() {
        return lista.get(random.nextInt(lista.size()));
    }
}