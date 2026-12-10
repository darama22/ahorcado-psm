# Diseño de la v1.0

Partida de un jugador contra el ordenador. El programa elige una palabra al azar y el jugador va diciendo letras hasta adivinarla o llegar a 6 fallos.

## Clases

Todas en el paquete `ahorcado`, dentro de `src/main/java`.

### Palabras
- Lee las palabras de `src/main/resources/palabras.txt` (una por línea) y las guarda en una lista.
- Las líneas vacías se ignoran y todas las palabras se pasan a minúsculas al cargarlas.
- `elegirAleatoria()` devuelve una palabra al azar de la lista.

### Partida
Guarda el estado de una partida:
- la palabra a adivinar,
- un `Set<Character>` con las letras acertadas,
- el número de fallos (máximo 6).

Métodos:
- `probarLetra(char letra)`: si la letra está en la palabra la añade al set; si no, suma un fallo. Devuelve si ha acertado.
- `getPalabraConGuiones()`: devuelve la palabra con las letras acertadas en su sitio y `_` en las que faltan (por ejemplo `_ a _ a _ a`).
- `getFallos()`
- `haGanado()`: todas las letras de la palabra están en el set.
- `haPerdido()`: se ha llegado a 6 fallos.

### Dibujo
- Un array de 7 `String` con el ahorcado en ASCII, del 0 (solo la horca) al 6 (muñeco completo).
- `getDibujo(int fallos)` devuelve el que toca. Es la forma más sencilla y no hace falta construirlo por partes.

### Main
El bucle de la partida:
1. Carga las palabras y crea la `Partida`.
2. Muestra el dibujo, la palabra con guiones y los fallos que lleva.
3. Pide una letra por consola.
4. Comprueba la entrada (ver abajo) y llama a `probarLetra`.
5. Repite hasta que `haGanado()` o `haPerdido()`, y al final dice si ha ganado o perdido y cuál era la palabra.

## Entrada del jugador
- Da igual mayúscula o minúscula: la entrada se pasa a minúscula antes de probarla.
- Si mete un número, un símbolo o más de una letra, se muestra un error ("Introduce solo una letra") y se vuelve a pedir. No cuenta como fallo.
- En la v1.0 repetir una letra ya dicha sí cuenta como intento normal. Que no gaste intento es un requisito de la v1.1 (#18).

## Relación con las issues
| Issue | Dónde |
| --- | --- |
| #12 Palabra con guiones | `Palabras`, `Partida.getPalabraConGuiones()` |
| #13 Introducir letras | `Main` (entrada) y `Partida.probarLetra()` |
| #14 Fallos y dibujo | `Partida.getFallos()`, `Dibujo` |
| #15 Victoria o derrota | `Partida.haGanado()`, `haPerdido()`, final del bucle en `Main` |
