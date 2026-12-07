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

**Parte 1:** ¿qué distancia total recorre el programa tal cual?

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

**Parte 2:** los Elfos no pueden escribir instrucciones nuevas, solo reordenar
las que ya hay. La estrategia es que, en cada paso, el robot reciba la
instrucción que le haga avanzar lo máximo posible desde su waypoint actual.

Ejemplo con `rybryb` (dos `r`, dos `y`, dos `b`), que se reordena como `rrbbyy`:

| Paso | Opciones                            | Elegida | Distancia |
|------|-------------------------------------|---------|-----------|
| 1    | `r`→6, `b`→4, `y`→2                 | `r`     | 6 |
| 2    | `r`→6, `b`→4, `y`→2                 | `r`     | 6 |
| 3    | `b`→4, `y`→2                        | `b`     | 4 |
| 4    | `b`→6, `y`→4                        | `b`     | 6 |
| 5    | `y`→4                               | `y`     | 4 |
| 6    | `y`→6                               | `y`     | 6 |
|      |                                     | **Total** | **32** |

Otros ejemplos: `vrvbvg` → `33` (reordenado `rvvvbg`), `groovyyoyo` → `55`
(reordenado `rvgyyyoooo`), `roygbvroygbvroygbv` → `103`.

## Parte 1 — Distancia total

### Solución

Se mantiene el color actual (empezando en `r`) y se recorren los caracteres del
programa. Para cada uno se suma la distancia hasta el siguiente waypoint de ese
color y se actualiza la posición. La aritmética de colores vive en
`Waypoints` (`:Util`): `distance(from, to)` es la diferencia modular de índices y
devuelve `6` cuando `from == to` (vuelta completa).

- Código: [`problem1/src/main/kotlin/aoc2026/day2/problem1/Solution.kt`](problem1/src/main/kotlin/aoc2026/day2/problem1/Solution.kt)
- Tests: [`problem1/src/test/kotlin/aoc2026/day2/problem1/SolutionTest.kt`](problem1/src/test/kotlin/aoc2026/day2/problem1/SolutionTest.kt)
- Complejidad: `O(n)` en tiempo y `O(1)` en memoria adicional, con `n` la
  longitud del programa.

```bash
./gradlew :Day2:problem1:run
```

**Resultado del ejemplo:** `16`

**Resultado con mi input:** `3270`

## Parte 2 — Reordenar para maximizar la distancia

### Solución

Algoritmo voraz (greedy) que sigue la estrategia del enunciado:

1. Contar cuántas instrucciones quedan de cada color (`IntArray` de tamaño 6).
2. Repetir `n` veces (una por instrucción):
   - Para cada color con instrucciones restantes, calcular la distancia desde el
     waypoint actual.
   - Elegir el color que dé la distancia máxima, sumarla y descontar una
     instrucción de ese color.
   - Avanzar el waypoint actual a ese color.

Desde cualquier posición las seis distancias posibles son `1..6` y todas
distintas, así que **nunca hay empate** y la elección es determinista.

- Código: [`problem2/src/main/kotlin/aoc2026/day2/problem2/Solution.kt`](problem2/src/main/kotlin/aoc2026/day2/problem2/Solution.kt)
- Tests: [`problem2/src/test/kotlin/aoc2026/day2/problem2/SolutionTest.kt`](problem2/src/test/kotlin/aoc2026/day2/problem2/SolutionTest.kt)
- Complejidad: `O(n)` en tiempo (`6` comparaciones por paso, constante) y
  `O(1)` en memoria adicional.

```bash
./gradlew :Day2:problem2:run
```

**Resultado del ejemplo:** `32`

**Resultado con mi input:** `5431`

## Resumen

| Parte | Respuesta (input real) |
|-------|------------------------|
| 1     | `3270`                 |
| 2     | `5431`                 |
