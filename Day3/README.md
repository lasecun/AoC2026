# Día 3 — Foggy Forest

## Enunciado (resumen)

El input es un mapa en forma de cuadrícula donde cada celda es un árbol (`#`) o
suelo (`.`). Hay que contar cuántas veces cuatro árboles ocupan exactamente las
cuatro esquinas de un cuadrado alineado con la cuadrícula, de **cualquier
tamaño** (los lados pueden medir 1, 2, 3… celdas).

Ejemplos del enunciado:

- Este mapa contiene **5** cuadrados (cuatro pequeños y uno grande):

  ```
  #.#.#
  .....
  #.#.#
  .....
  #.#.#
  ```

- Un mapa `5×5` lleno de árboles contiene **30** cuadrados:

  ```
  #####
  #####
  #####
  #####
  #####
  ```

  (1 de lado 1, 4 de lado 2, 9 de lado 3 y 16 de lado 4).

## Parte 1 — Contar cuadrados

### Solución

La idea es fijar dos filas (`top` y `bottom`) y buscar columnas que formen el
cuadrado. Si la distancia entre filas es `d`, las dos columnas deben estar
también a distancia `d`.

1. Cada fila se representa como un **bitmask** (`BigInteger`): el bit `c` está a
   `1` si la columna `c` tiene árbol.
2. Para cada par de filas se calcula `common = fila[top] AND fila[bottom]`, es
   decir, las columnas con árbol en ambas filas.
3. `common AND (common >> d)` deja a `1` las columnas `c` tales que `c` y `c+d`
   están ambas en `common`. Contar esos bits da los cuadrados de lado `d` entre
   esas dos filas.

Para que el bucle `O(n²)` sea barato se itera sobre la dimensión **menor**
(transponiendo el mapa si hace falta) y las operaciones de bits se hacen en
bloques de 64 bits.

El parser descarta líneas vacías y **rellena con suelo** las filas más cortas
que el máximo, de modo que un recorte accidental de puntos finales al copiar el
input no rompa el mapa.

- Código: [`problem1/src/main/kotlin/aoc2026/day3/problem1/Solution.kt`](problem1/src/main/kotlin/aoc2026/day3/problem1/Solution.kt)
- Tests: [`problem1/src/test/kotlin/aoc2026/day3/problem1/SolutionTest.kt`](problem1/src/test/kotlin/aoc2026/day3/problem1/SolutionTest.kt)
- Complejidad: `O(min(R,C)² · max(R,C) / 64)` en tiempo y `O(R · C / 64)` en
  memoria, con `R` filas y `C` columnas.

```bash
./gradlew :Day3:problem1:run
```

**Resultado del ejemplo:** `5`

**Resultado con mi input:** `322`

## Parte 2 — Cuadrados rotados

Ahora los cuadrados pueden estar **rotados**: solo importa que cuatro árboles
formen las esquinas de un cuadrado, sin exigir que los lados sean horizontales o
verticales.

### Solución

Se enumeran todos los pares ordenados de árboles `(A, B)` como si fueran un lado
del cuadrado. Con el vector `v = B - A`, los otros dos vértices se obtienen
girando 90°:

```
rot90(v) = (-vy, vx)
C = A + rot90(v)
D = B + rot90(v)
```

Si `C` y `D` caen dentro del mapa y también son árboles, hay un cuadrado. Como
cada cuadrado aparece una vez por cada lado dirigido, el total se divide entre 4.

- Código: [`problem2/src/main/kotlin/aoc2026/day3/problem2/Solution.kt`](problem2/src/main/kotlin/aoc2026/day3/problem2/Solution.kt)
- Tests: [`problem2/src/test/kotlin/aoc2026/day3/problem2/SolutionTest.kt`](problem2/src/test/kotlin/aoc2026/day3/problem2/SolutionTest.kt)
- Complejidad: `O(T²)` en tiempo y `O(T)` en memoria, con `T` el número de
  árboles (en mi input `T = 1371`, unas 1,9 millones de parejas).

Ejemplos verificados: mapa de esquinas → `1`, rombo girado 45° → `1`, rejilla
`3×3` de árboles separados → `6`, mapa asimétrico del enunciado → `5`, y
`7×7` lleno → `196`.

```bash
./gradlew :Day3:problem2:run
```

**Resultado del ejemplo:** `6`

**Resultado con mi input:** `1281`

## Resumen

| Parte | Respuesta (input real) |
|-------|------------------------|
| 1     | `322`                  |
| 2     | `1281`                 |
