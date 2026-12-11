# Día 6 — Airfield Lighting

## Enunciado (resumen)

El sistema de iluminación del aeródromo es una cuadrícula **cuadrada** de luces.
Cada luz está conectada por cables con las luces ortogonalmente adyacentes (no
con las diagonales). El manual del puzle describe las conexiones con líneas del
tipo `ID-conexiones`:

```
7-8
6-9,8
1-4,6
5-7,6,2
9-2,4
3-1
8-3
```

La línea `5-7,6,2` significa que la luz `5` está conectada con `7`, `6` y `2`.
Las conexiones no son dirigidas y una misma conexión puede aparecer descrita
desde cualquiera de sus dos extremos (o repetida), pero no aporta información
nueva.

Al desenredar las conexiones, las luces forman una cuadrícula. Por ejemplo, el
manual anterior corresponde a:

```
4--9--2
|  |  |
1--6--5
|  |  |
3--8--7
```

**Parte 1:** hallar el ID de la luz que queda exactamente en el centro de la
cuadrícula. En el ejemplo es la `6`.

## Parte 1 — Luz central

### Solución

El grafo de entrada es la cuadrícula completa, solo que sin coordenadas. Para
recuperarlas:

1. Parsear las conexiones como un grafo no dirigido, deduplicando aristas.
2. El número de luces es `V = N²`, así que `N = √V`.
3. Las esquinas son los únicos vértices de grado `2` (para `N > 1`).
4. Elegir una esquina y hacer BFS para obtener la distancia a todas las luces.
5. Una de las esquinas adyacentes está a distancia `N - 1` y también tiene grado
   `2`; se elige esa y se hace un segundo BFS desde ella.
6. Para cada luz, con `d0` la distancia a la primera esquina y `d1` la distancia
   a la esquina adyacente:

   ```
   x = (d0 - d1 + N - 1) / 2
   y = d0 - x
   ```

   (si la esquina adyacente elegida es la otra, `x` e `y` salen intercambiadas,
   lo cual no afecta al centro).
7. Devolver el ID de la luz con `x = y = (N - 1) / 2`.

Como el centro es único, no hace falta decidir la orientación de la cuadrícula.

- Código: [`problem1/src/main/kotlin/aoc2026/day6/problem1/Solution.kt`](problem1/src/main/kotlin/aoc2026/day6/problem1/Solution.kt)
- Tests: [`problem1/src/test/kotlin/aoc2026/day6/problem1/SolutionTest.kt`](problem1/src/test/kotlin/aoc2026/day6/problem1/SolutionTest.kt)
- Complejidad: `O(V + E) = O(N²)` en tiempo y memoria, con dos recorridos BFS.
  En mi input hay `1681 = 41²` luces.

```bash
./gradlew :Day6:problem1:run
```

**Resultado del ejemplo:** `6`

**Resultado con mi input:** `922`

## Resumen

| Parte | Respuesta (input real) |
|-------|------------------------|
| 1     | `922`                  |
