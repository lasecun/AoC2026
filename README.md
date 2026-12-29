# Advent of Code 2026 — Kotlin

Repositorio con mis soluciones a [Advent of Code 2026](https://adventofcode.com/2026),
escritas en **Kotlin** y con tests unitarios para cada problema.

Cada día consta de dos puzles (`problem1` y `problem2`) y cada puzle se resuelve
en su propio módulo, con un commit dedicado.

## Estructura

```
AoC2026/
├── Day1/
│   ├── README.md              # Explicación del día
│   ├── problem1/              # Módulo Gradle :Day1:problem1
│   │   ├── src/main/kotlin/aoc2026/day1/problem1/Solution.kt
│   │   ├── src/main/resources/input.example.txt
│   │   └── src/test/kotlin/aoc2026/day1/problem1/SolutionTest.kt
│   └── problem2/
├── Day2/
│   └── ...
├── Util/                      # Utilidades compartidas (:Util)
│   └── src/main/kotlin/aoc2026/util/
├── build.gradle.kts
├── settings.gradle.kts
└── gradlew
```

Los módulos se descubren automáticamente: cualquier carpeta `Day<N>/problem<M>`
se registra como subproyecto de Gradle, así que para añadir un día nuevo solo hay
que crear las carpetas con su código.

## Requisitos

- JDK 17 o superior.
- No hace falta instalar Gradle: el wrapper (`./gradlew`) se encarga.

## Cómo ejecutar

Ejecutar un problema concreto:

```bash
./gradlew :Day1:problem1:run
```

Ejecutar todos los tests:

```bash
./gradlew test
```

Ejecutar los tests de un problema:

```bash
./gradlew :Day1:problem1:test
```

### Input del puzle

Los inputs de Advent of Code son personales, así que **no se suben al
repositorio** (están en `.gitignore`). Para ejecutar un problema con tu input:

1. Crea el fichero `Day1/problem1/input.txt` con el contenido de tu puzle, o
2. Pásale una ruta explícita:

```bash
./gradlew :Day1:problem1:run -Pinput=/ruta/a/mi/input.txt
```

Si no existe `input.txt`, el programa usa `input.example.txt` (el ejemplo del
enunciado) y avisa por consola.

## Progreso

| Día | Parte 1 | Parte 2 | Explicación |
|-----|:-------:|:-------:|-------------|
| [Día 1](Day1/README.md) | ⭐ | ⭐ | [Day1/README.md](Day1/README.md) |
| [Día 2](Day2/README.md) | ⭐ | ⭐ | [Day2/README.md](Day2/README.md) |
| [Día 3](Day3/README.md) | ⭐ | ⭐ | [Day3/README.md](Day3/README.md) |
| [Día 4](Day4/README.md) | ⭐ | ⭐ | [Day4/README.md](Day4/README.md) |
| [Día 5](Day5/README.md) | ⭐ | ⭐ | [Day5/README.md](Day5/README.md) |
| [Día 6](Day6/README.md) | ⭐ | ⭐ | [Day6/README.md](Day6/README.md) |
| [Día 7](Day7/README.md) | ⭐ | ⭐ | [Day7/README.md](Day7/README.md) |
| [Día 8](Day8/README.md) | ⭐ | ⭐ | [Day8/README.md](Day8/README.md) |

## Utilidades compartidas (`:Util`)

- `Inputs.load(day, problem)`: localiza y lee el input del puzle.
- `Iterable<T>.frequencies()`: cuenta apariciones de cada valor.
- `Iterable<T>.mostCommon(n)`: devuelve los `n` valores más frecuentes.
- `Iterable<T>.leastCommon(n)`: devuelve los `n` valores menos frecuentes.
- `Iterable<Long>.product()` / `Iterable<Int>.product()`: producto de los valores.
- `Waypoints.distance(from, to)`: distancia hacia delante entre dos colores del
  patrón `roygbv` del Día 2 (ciclo completo si son el mismo).
- `Microwave.parse(lines)` / `Microwave.applyCapped(...)`: botones del microondas
  del Día 5 y aplicación respetando el límite de cuatro dígitos.
- `GridGraph.parse(lines)` / `GridGraph.coordinates` / `GridGraph.middleId()`:
  grafo de cuadrícula sin coordenadas del Día 6, reconstrucción de posiciones y
  localización de la luz central.
- `Point`: coordenadas 2D en `Long` con suma, resta, escala y punto medio exacto
  (`midpoint` / `midpointOrNull`).
