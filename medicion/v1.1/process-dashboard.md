# Exportación de Process Dashboard - v1.1

Proyecto `/Proyecto/Ahorcado v1.1`, plantilla PSP1. Iniciado el 17 dic 2026 a las 09:48 y completado el 17 dic 2026 a las 15:29. El respaldo completo de Process Dashboard está en este mismo directorio (`pdash-*.zip`).

## Resumen del plan (Plan Summary)

| Medida | Plan | Real |
| --- | --- | --- |
| Base (B) | 111 | 111 |
| Borradas (D) | 0 | 0 |
| Modificadas (M) | 10 | 3 |
| Añadidas (A) | 73 | 91 |
| Añadidas y modificadas (A+M) | 83 | 94 |
| Tamaño total (T) | 184 | 202 |
| Productividad (LOC/h) | 52,5 | 94 |
| Tiempo total | 1:35 (95 min) | 1:00 (60 min) |

Estimación hecha con PROBE método D en tamaño (83 LOC, estimadas clase por clase) y en tiempo (1,58 h). El método C3 proponía 1,36 h a partir de la productividad de la v1.0; se añadieron unos 15 minutos para las pruebas de regresión de la #19.

## Tiempo por fase (minutos)

| Fase | Plan | Real |
| --- | --- | --- |
| Planificación | 9 | 4 |
| Diseño | 17 | 11 |
| Codificación | 44 | 23 |
| Compilación | 0 | 0 |
| Pruebas | 17 | 16 |
| Postmortem | 8 | 6 |
| **Total** | **95** | **60** |

El plan por fases es el reparto que calculó Process Dashboard al terminar la planificación, con los porcentajes reales de la v1.0. Al cerrar la v1.1, Process Dashboard recalcula ese reparto con los porcentajes acumulados de las dos versiones y en su pantalla aparece algo distinto (8, 17, 42, 0, 20, 8). El total planificado (95 min) no cambia.

## Bitácora de tiempo

| Fase | Inicio | Minutos |
| --- | --- | --- |
| Planificación | 17 dic 09:48 | 4 |
| Diseño | 17 dic 09:52 | 11 |
| Codificación | 17 dic 10:03 | 11 |
| Pruebas | 17 dic 10:14 | 7 |
| Codificación | 17 dic 10:22 | 12 |
| Pruebas | 17 dic 10:35 | 5 |
| Pruebas | 17 dic 15:19 | 4 |
| Postmortem | 17 dic 15:23 | 6 |

Entre las 10:40 y las 15:19 el cronómetro estuvo parado (trabajo en dos sesiones).

## Bitácora de defectos

| ID | Fecha | Tipo | Inyectado | Eliminado | Arreglo (min) | Descripción |
| --- | --- | --- | --- | --- | --- | --- |
| 1 | 17 dic 2026 | Interface | Codificación | Pruebas | 2 | Faltaba el método `yaProbada` en `Partida`; `Main` lo llamaba y no compilaba. Lo detectó el compilador al ejecutar las pruebas de la #18. |

Defectos inyectados: 1 (codificación). Defectos eliminados: 1 (pruebas).
