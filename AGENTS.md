# AGENTS.md — Convenciones del proyecto AoC2026

Instrucciones persistentes para cualquier agente que trabaje en este repositorio.
Léelas antes de implementar un día nuevo.

## Objetivo

Resolver los puzles de [Advent of Code 2026](https://adventofcode.com/2026) en
**Kotlin**. Cada día tiene dos puzles (`problem1` y `problem2`) y cada puzle se
implementa, testea y commitea por separado.

## Stack

- Kotlin 2.2.21, JDK 17 (toolchain de Gradle), Gradle 8.14.3 (wrapper incluido).
- Tests con JUnit 5 + `kotlin.test`.
- Módulos descubiertos automáticamente por `settings.gradle.kts`: cualquier
  carpeta `Day<N>/problem<M>` se registra como `:Day<N>:problem<M>`. **No** hay
  que tocar `settings.gradle.kts` al añadir un día.

## Estructura

```
Day<N>/
├── README.md                  # explicación del día (en español)
└── problem<M>/
    ├── src/main/kotlin/aoc2026/day<N>/problem<M>/Solution.kt
    ├── src/main/resources/input.example.txt   # ejemplo del enunciado (sí se commitea)
    ├── input.txt                              # input real (IGNORADO por git)
    └── src/test/kotlin/aoc2026/day<N>/problem<M>/SolutionTest.kt
Util/                          # helpers compartidos (:Util)
```

## Convenciones de código

- Paquete: `aoc2026.day<N>.problem<M>`.
- Cada solución es un `object Solution` con:
  - `fun parse(lines: List<String>): ...` — parsea el input.
  - `fun solve(...): Long` — lógica pura, testeable sin ficheros.
  - `fun main(args: Array<String>)` que use `Inputs.load(day = N, problem = M, args = args)`
    e imprima el resultado con `println`.
- Reutilizar `:Util` antes de duplicar lógica (`Inputs`, `frequencies`,
  `mostCommon`, `leastCommon`, `product`...). Si aparece algo nuevo y genérico,
  añadirlo a `:Util` **con sus tests**.
- Comentarios de código en inglés; READMEs y documentación en español.
- Documentar en el README del día cualquier decisión de desempate (el orden de
  primera aparición se usa como criterio determinista).

## Inputs

- `input.txt` es personal y **nunca** se commitea (está en `.gitignore`).
- Sí se commitea `input.example.txt` con el ejemplo del enunciado.
- `Inputs.load(...)` resuelve: argumento CLI → `Day<N>/problem<M>/input.txt`
  (buscando hacia arriba desde el working dir) → recurso `input.txt` → recurso
  `input.example.txt`.

## Tests

- Todo puzle debe tener tests unitarios que como mínimo:
  1. Resuelvan el ejemplo del enunciado con el resultado esperado.
  2. Cubran el parseo (líneas vacías, espacios, etc.).
  3. Cubran algún caso límite o de desempate.
- Antes de commitear: `./gradlew test` en verde.

## Comandos

```bash
./gradlew test                              # todos los tests
./gradlew :Day1:problem1:test               # tests de un problema
./gradlew :Day1:problem1:run                # ejecutar con input.txt o el ejemplo
./gradlew :Day1:problem1:run -Pinput=/ruta/input.txt
```

## Flujo de trabajo por puzle

1. Implementar `Solution.kt`.
2. Añadir `input.example.txt` y `SolutionTest.kt`.
3. Ejecutar `./gradlew :Day<N>:problem<M>:test` y `:run` con el input real.
4. Actualizar `Day<N>/README.md` (enunciado resumido, enfoque, complejidad,
   resultado del ejemplo y resultado real).
5. Actualizar la tabla de progreso de `README.md` (raíz).
6. Un commit por puzle, mensaje `Day<N>-<M>: <descripción breve>`.
7. `git push` a `origin main`.

## Notas

- El enunciado de la parte 2 solo se ve tras resolver la parte 1 con sesión
  iniciada: si falta, pedírselo al usuario (texto y/o `input.txt`).
- El repositorio es público: no subir inputs reales ni credenciales.
