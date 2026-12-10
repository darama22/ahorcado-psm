# Tamaño de la v1.0

Medido sobre `src/main/java` en el commit f8cf61d (último de la v1.0, el que se etiqueta como v1.0).

## LOC (cloc 2.12)

Salida completa en `cloc.txt`. Líneas de código sin blancos ni comentarios.

| Clase | LOC |
| --- | --- |
| Partida | 44 |
| Main | 33 |
| Palabras | 19 |
| Dibujo | 15 |
| **Total** | **111** |

## Clases y métodos

CK no se ha podido usar porque la descarga desde Maven Central estaba bloqueada en el equipo. Se han contado con `javap -p` sobre las clases compiladas, contando solo los métodos y constructores declarados en el código (no el constructor por defecto que añade el compilador). En la v1.1 se usará el mismo criterio.

| Clase | Métodos |
| --- | --- |
| Partida | 9 (incluye constructor) |
| Palabras | 2 (incluye constructor) |
| Dibujo | 1 |
| Main | 1 |
| **Total** | **4 clases, 13 métodos** |

WMC no se ha calculado (era opcional en el plan).
