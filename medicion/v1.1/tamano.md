# Tamaño de la v1.1

Medido sobre `src/main/java` en el commit 9ae4e98 (último commit de la v1.1 antes de la release), con el mismo criterio que la v1.0.

## LOC (cloc 2.12)

Salida completa en `cloc.txt`. Líneas de código sin blancos ni comentarios.

| Clase | LOC v1.0 | LOC v1.1 |
| --- | --- | --- |
| Partida | 44 | 49 |
| Main | 33 | 80 |
| Torneo (nueva) | — | 39 |
| Palabras | 19 | 19 |
| Dibujo | 15 | 15 |
| **Total** | **111** | **202** |

Desglose PSP: base 111, borradas 0, modificadas 3, añadidas 91 (Torneo 39, Partida 5, Main 47). Añadidas y modificadas: 94 (estimadas: 83).

## Clases y métodos

Contados con `javap -p` sobre las clases compiladas, solo métodos y constructores declarados en el código (sin el constructor por defecto que añade el compilador), igual que en la v1.0.

| Clase | Métodos v1.0 | Métodos v1.1 |
| --- | --- | --- |
| Partida | 9 | 10 (se añade `yaProbada`) |
| Torneo | — | 10 (incluye constructor) |
| Main | 1 | 4 (`main`, `jugarTorneo`, `pedirPalabraOculta`, `jugarPartida`) |
| Palabras | 2 | 2 |
| Dibujo | 1 | 1 |
| **Total** | **4 clases, 13 métodos** | **5 clases, 27 métodos** |

Las pruebas JUnit (`src/test/java`, 10 tests) no se cuentan en el tamaño, igual que en el plan.

WMC no se ha calculado (era opcional en el plan).
