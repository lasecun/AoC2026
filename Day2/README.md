# Día 2 — Fulminating Farmland

## Enunciado (resumen)

La granja recoge el trueno de las tormentas y los Elfos están probando un robot
que recorre una larga serie de waypoints de colores. Los waypoints se repiten en
el orden fijo:

```
roygbvroygbvroygbvroygbv...
```

El robot **empieza en un waypoint rojo** (`r`). El programa (el input) es una
cadena de letras: cada letra indica el color del siguiente waypoint al que debe
ir, y el robot siempre avanza hasta el **siguiente** waypoint de ese color (nunca
retrocede).

- Si el color pedido es el siguiente en el ciclo, avanza 1.
- Si el color pedido es el mismo en el que está, da una vuelta completa: avanza 6.
- En general, la distancia es la diferencia modular entre los índices de color.

**Parte 1:** ¿qué distancia total recorre el programa?

Ejemplo del enunciado, con el programa `obbvb`:

| Paso | Color | Posición | Distancia |
|------|-------|----------|-----------|
| 1    | `o`   | rojo → naranja   | 1 |
| 2    | `b`   | naranja → azul   | 3 |
| 3    | `b`   | azul → azul      | 6 |
| 4    | `v`   | azul → violeta   | 1 |
| 5    | `b`   | violeta → azul   | 5 |
|      |       | **Total**        | **16** |

Otros ejemplos del enunciado: `roygbv` → `11`, `vbgyor` → `30`,
`vvvvvv` → `35`.

## Parte 1 — Distancia total

### Solución

Se mantiene el índice del color actual (empezando en `0`, el rojo) y se recorren
los caracteres del programa. Para cada uno:

1. Se busca el índice del color pedido en `roygbv`.
2. `distancia = (destino - actual) mod 6`; si sale `0` se usa `6` (vuelta
   completa).
3. Se suma y el color actual pasa a ser el destino.

- Código: [`problem1/src/main/kotlin/aoc2026/day2/problem1/Solution.kt`](problem1/src/main/kotlin/aoc2026/day2/problem1/Solution.kt)
- Tests: [`problem1/src/test/kotlin/aoc2026/day2/problem1/SolutionTest.kt`](problem1/src/test/kotlin/aoc2026/day2/problem1/SolutionTest.kt)
- Complejidad: `O(n)` en tiempo y `O(1)` en memoria adicional, con `n` la
  longitud del programa.

```bash
./gradlew :Day2:problem1:run
```

**Resultado del ejemplo:** `16`

**Resultado con mi input:** `3270`

## Parte 2 — Pendiente

El enunciado de la parte 2 se desbloquea al resolver la parte 1 en la web de
Advent of Code; se añadirá en cuanto esté disponible.

## Resumen

| Parte | Respuesta (input real) |
|-------|------------------------|
| 1     | `3270`                 |
