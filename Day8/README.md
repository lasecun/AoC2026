# Día 8 — Word Pass

## Enunciado (resumen)

La contraseña del paso de montaña se genera "anticriptográficamente" a partir de
una semilla y unos parámetros (el input):

```
Seed: qsjdpkmv
Password start: 1457
Password length: 16
```

El algoritmo extiende la semilla paso a paso. En el paso `N` (empezando en 1) se
toman las `N` letras que empiezan en la posición `N` de la cadena actual y se
copian **en orden inverso** al final de la cadena. Cuando la cadena es lo bastante
larga, la contraseña son `length` letras empezando en `start` (posiciones
1-based).

Con el ejemplo del enunciado (`abcde`, 60, 8) la contraseña es `dceacbed`.

## Solución

1. **Parseo** de los tres campos `clave: valor`.
2. **Extensión** con un `StringBuilder`: en cada paso se añaden las `N` letras en
   orden inverso (`builder[fin-1]` hasta `builder[inicio]`).
3. Se extiende hasta alcanzar `start + length - 1` letras.
4. **Lectura** de la ventana `[start-1, start-1+length)`.

Para este input hacen falta **54 pasos** y la cadena final tiene **1493 letras**.

- Complejidad: `O(L)` en tiempo y memoria, con `L = start + length - 1` (el
  número de pasos es `O(√L)` y cada paso añade como mucho `N` letras).
- Código: [`problem1/src/main/kotlin/aoc2026/day8/problem1/Solution.kt`](problem1/src/main/kotlin/aoc2026/day8/problem1/Solution.kt)
- Tests: [`problem1/src/test/kotlin/aoc2026/day8/problem1/SolutionTest.kt`](problem1/src/test/kotlin/aoc2026/day8/problem1/SolutionTest.kt)

## Resultados

| | |
|---|---|
| Ejemplo | `dceacbed` |
| Input real | `kpsjpdjmkpdqvmkp` |

```bash
./gradlew :Day8:problem1:run
```

## Parte 2 — El salto de 10¹⁴

El protocolo de seguridad cambia: hay que sumar `100000000000000` (10¹⁴) a
`Password start`. La cadena extendida tendría del orden de 10¹⁴ letras (unos 14
millones de pasos), así que es imposible construirla en memoria.

La solución es calcular **cada letra por su posición**, descendiendo por los
pasos sin materializar la cadena:

```
S(n) = S(n-1) + reverse(S(n-1)[n-1 .. 2n-2])
```

- Si la posición cae en `S(n-1)`, se reduce el paso; además se salta directamente
  al **menor paso cuya cadena cubre esa posición**, evitando retroceder paso a
  paso (se saltan millones de pasos de golpe).
- Si la posición cae en el bloque añadido en el paso `n`, se refleja:
  `bloque[j] = S(n-1)[2n-2-j]`, y se sigue con `n-1`.

Cada letra toca solo un puñado de pasos, así que la contraseña completa se
calcula prácticamente al instante (`O(length × h)`, con `h` el número de saltos,
muy pequeño; memoria `O(1)`).

### Resultados

| | |
|---|---|
| Ejemplo (`abcde`, 60) | `edebcaac` |
| Input real | `vmmjdpsjqvpkmjds` |

```bash
./gradlew :Day8:problem2:run
```

- Código: [`problem2/src/main/kotlin/aoc2026/day8/problem2/Solution.kt`](problem2/src/main/kotlin/aoc2026/day8/problem2/Solution.kt)
- Tests: [`problem2/src/test/kotlin/aoc2026/day8/problem2/SolutionTest.kt`](problem2/src/test/kotlin/aoc2026/day8/problem2/SolutionTest.kt)

## Resumen

| Parte | Respuesta (input real) |
|-------|------------------------|
| 1     | `kpsjpdjmkpdqvmkp`     |
| 2     | `vmmjdpsjqvpkmjds`     |
