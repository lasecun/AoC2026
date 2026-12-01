# Día 1 — Dusty Shed

## Enunciado (resumen)

Los Elfos tienen un tren cargado de cajas, tanques y contenedores, cada uno
etiquetado con el ID del tipo de objeto que contiene. Necesitan los IDs de los
tres tipos de contenedor **más comunes** para localizar los aparatos,
cachivaches y artefactos que faltan.

El input es una lista con un ID por línea.

## Parte 1

**Objetivo:** multiplicar entre sí los tres IDs que más veces aparecen.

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

Frecuencias: `57` → 6, `43` → 5, `76` → 4. Producto: `76 × 57 × 43 = 186276`.

### Solución

1. Agrupar los IDs y contar cuántas veces aparece cada uno
   (`Iterable.frequencies()` de `:Util`).
2. Ordenar por frecuencia descendente y quedarse con los tres primeros
   (`Iterable.mostCommon(3)`).
3. Multiplicarlos (`Iterable.product()`).

En caso de empate en la frecuencia, se mantiene el orden de primera aparición en
la lista, de modo que el resultado es determinista.

- Código: [`problem1/src/main/kotlin/aoc2026/day1/problem1/Solution.kt`](problem1/src/main/kotlin/aoc2026/day1/problem1/Solution.kt)
- Tests: [`problem1/src/test/kotlin/aoc2026/day1/problem1/SolutionTest.kt`](problem1/src/test/kotlin/aoc2026/day1/problem1/SolutionTest.kt)
- Complejidad: `O(n log d)` por el ordenado, con `n` IDs y `d` IDs distintos
  (`O(n)` para contar).
- Resultado del ejemplo: `186276`.

```bash
./gradlew :Day1:problem1:run
```

## Parte 2

Pendiente de enunciado.
