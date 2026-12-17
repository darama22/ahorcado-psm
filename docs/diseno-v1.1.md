# Diseño de la v1.1

## Qué cambia respecto a la v1.0

- Al arrancar se elige el modo: **1 jugador** (el juego de la v1.0, sin cambios) o **2 jugadores**.
- En el modo de 2 jugadores se juega un torneo **al mejor de 5**: termina en cuanto uno llega a 3 rondas ganadas.
- Los roles se **alternan** en cada ronda: uno escribe la palabra oculta y el otro la adivina.
- Una **letra repetida** (ya probada, acertada o fallada) no consume intento: se avisa con "Ya has probado esa letra".

## Clases

| Clase | Cambio | Issue |
|---|---|---|
| `Partida` | Guarda todas las letras probadas (`Set<Character> probadas`). `probarLetra` devuelve si la letra era nueva; si estaba repetida no suma fallo. | #18 |
| `Torneo` (nueva) | Nombres de los dos jugadores, victorias de cada uno, ronda actual, quién propone la palabra en cada ronda, si el torneo ha terminado y quién lo ha ganado. | #16, #17 |
| `Main` | Menú de modo. Se saca a un método el bucle de una partida para usarlo en los dos modos. En modo 2 jugadores: pide nombres, pide la palabra oculta (solo letras), la tapa con líneas en blanco, juega la ronda, actualiza el marcador y lo muestra. | #16, #17, #18 |
| `Palabras`, `Dibujo` | Sin cambios. | — |

## Reglas

- Gana la ronda quien adivina si acierta la palabra; si se ahorca, gana quien la propuso.
- La palabra oculta solo admite letras; se pasa a minúsculas igual que en la v1.0.
- Las entradas inválidas siguen dando "Error: introduce solo una letra." sin penalizar.

## Pruebas (#19)

Pruebas JUnit de `Partida` (regresión de la v1.0 y letra repetida) y de `Torneo` (alternancia de roles y fin al llegar a 3), en `src/test/java/ahorcado`.
