# Ahorcado PSM

Práctica de medición del software con PSM y PSM-CID (CMEPPS, Grado en Ingeniería Informática, Universidad de Huelva, curso 2026/2027).

Autor: Daniel Ramírez Atienza

El proyecto es el juego del ahorcado en Java para consola, desarrollado en dos incrementos mientras se mide el proceso con Process Dashboard (PSP1) y GitHub.

- **v1.0**: partida contra el ordenador con una palabra de una lista fija y hasta seis fallos.
- **v1.1**: modo de dos jugadores al mejor de cinco partidas, con roles alternos y sin penalizar las letras repetidas.

## Estructura

```
docs/        Plan de medición (E1), informe intermedio (E2) e informe final (E4)
medicion/    Exportaciones de Process Dashboard y medidas de tamaño de cada versión
  v1.0/
  v1.1/
  datos/     Archivo CSV/JSON de la entrega E3 (plantilla oficial)
src/         Código fuente y pruebas (a partir del incremento 1)
```

## Compilación y ejecución

Requiere JDK 21 o superior y Maven.

```
mvn package
java -jar target/ahorcado-psm-1.1.jar
```

Al arrancar se elige el modo: 1 (un jugador) o 2 (dos jugadores al mejor de cinco). Las pruebas se ejecutan con `mvn test`.

## Entregas

| Entrega | Fecha | Contenido |
| --- | --- | --- |
| E1 | 6 dic 2026 | Plan de medición PSM |
| E2 | 15 dic 2026 | Release v1.0, registros PSP e informe intermedio |
| E3 | 20 dic 2026 | Release v1.1 y archivo de medidas de ambas versiones |
| E4 | 11 ene 2027 | Informe individual final |
