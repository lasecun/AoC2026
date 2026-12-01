# Día 1 — Dusty Shed

## Enunciado (resumen)

Los Elfos tienen un tren cargado de cajas, tanques y contenedores, cada uno
etiquetado con el ID del tipo de objeto que contiene. El input es una lista con
un ID por línea.

- **Parte 1:** los tres tipos de contenedor **más comunes** (aparatos, cachivaches
  y artefactos) son los que más aparecen.
- **Parte 2:** los tres tipos **menos comunes** (thingamabobs, thingamajigs y
  tornillos) son los que menos aparecen.

En ambos casos la respuesta es el producto de esos tres IDs.

Ejemplo del enunciado:

```
57
57
55
57
76
78
57
45
43
78
43
76
43
78
57
45
57
76
43
43
76
```

Frecuencias: `57` → 6, `43` → 5, `76` → 4, `78` → 3, `45` → 2, `55` → 1.

## Parte 1 — IDs más frecuentes

Los tres IDs más comunes del ejemplo son `76`, `57` y `43`:

```
76 × 57 × 43 = 186276
```

### Solución

1. Agrupar los IDs y contar cuántas veces aparece cada uno
   (`Iterable.frequencies()` de `:Util`).
2. Ordenar por frecuencia descendente y quedarse con los tres primeros
   (`Iterable.mostCommon(3)`).
3. Multiplicarlos (`Iterable.product()`).

En caso de empate en la frecuencia se mantiene el orden de primera aparición en
la lista, de modo que el resultado es determinista.

- Código: [`problem1/src/main/kotlin/aoc2026/day1/problem1/Solution.kt`](problem1/src/main/kotlin/aoc2026/day1/problem1/Solution.kt)
- Tests: [`problem1/src/test/kotlin/aoc2026/day1/problem1/SolutionTest.kt`](problem1/src/test/kotlin/aoc2026/day1/problem1/SolutionTest.kt)
- Complejidad: `O(n log d)` por el ordenado, con `n` IDs y `d` IDs distintos
  (`O(n)` para contar).

```bash
./gradlew :Day1:problem1:run
```

**Resultado del ejemplo:** `186276`

**Resultado con mi input:** `114404778`

## Parte 2 — IDs menos frecuentes

Los tres IDs menos comunes del ejemplo son `55` (1 vez), `45` (2 veces) y
`78` (3 veces):

```
55 × 45 × 78 = 193050
```

### Solución

Es el mismo razonamiento que en la parte 1, pero ordenando por frecuencia
ascendente (`Iterable.leastCommon(3)` de `:Util`) y multiplicando los tres
primeros.

- Código: [`problem2/src/main/kotlin/aoc2026/day1/problem2/Solution.kt`](problem2/src/main/kotlin/aoc2026/day1/problem2/Solution.kt)
- Tests: [`problem2/src/test/kotlin/aoc2026/day1/problem2/SolutionTest.kt`](problem2/src/test/kotlin/aoc2026/day1/problem2/SolutionTest.kt)
- Complejidad: `O(n log d)`, igual que la parte 1.

```bash
./gradlew :Day1:problem2:run
```

**Resultado del ejemplo:** `193050`

**Resultado con mi input:** `301848182`

## Resumen

| Parte | Respuesta (input real) |
|-------|------------------------|
| 1     | `114404778`            |
| 2     | `301848182`            |
