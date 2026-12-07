# Día 5 — Rhythmic Factory

## Enunciado (resumen)

Un microondas «fancy» empieza mostrando `0` y tiene botones poco habituales.
Cada pulsación transforma el número mostrado:

| Botón      | Efecto |
|------------|--------|
| `[A]`      | Añade el dígito `A` a la derecha (si el valor es `0`, lo sustituye). |
| `[*A]`     | Multiplica por `A`. |
| `[/A]`     | Divide por `A` con redondeo hacia abajo. |
| `[A->B]`   | Sustituye **todas** las apariciones del dígito `A` por `B`. |
| `[oct]`    | Sustituye el valor por los dígitos de su representación octal. |
| `[bksp]`   | Borra el dígito de la derecha; si solo queda uno, pasa a `0`. |

**Parte 1:** sumar todos los números distintos alcanzables con **como mucho tres
pulsaciones**, partiendo de `0`.

Ejemplo con los botones `[9] [*9] [/2] [1->9] [oct] [bksp]`:

```
0:   (ninguna pulsación)
1:   [9][oct][bksp]
2:   [9][/2][/2]
4:   [9][/2]
5:   [9][oct][/2]
8:   [9][*9][bksp]
9:   [9]
11:  [9][oct]
13:  [9][oct][oct]
36:  [9][/2][*9]
40:  [9][*9][/2]
49:  [9][9][/2]
81:  [9][*9]
89:  [9][*9][1->9]
99:  [9][9]
119: [9][oct][9]
121: [9][*9][oct]
143: [9][9][oct]
729: [9][*9][*9]
819: [9][*9][9]
891: [9][9][*9]
999: [9][9][9]
```

La suma es `4268`.

## Parte 1 — Suma de valores alcanzables

### Solución

Búsqueda en anchura (BFS) por niveles:

1. Nivel 0: `{0}`.
2. Para cada nivel hasta 3, aplicar **todos** los botones a **todos** los valores
   del nivel anterior.
3. Acumular los resultados en un conjunto (sin repetidos).
4. Al final, sumar el conjunto completo.

- Código: [`problem1/src/main/kotlin/aoc2026/day5/problem1/Solution.kt`](problem1/src/main/kotlin/aoc2026/day5/problem1/Solution.kt)
- Tests: [`problem1/src/test/kotlin/aoc2026/day5/problem1/SolutionTest.kt`](problem1/src/test/kotlin/aoc2026/day5/problem1/SolutionTest.kt)
- Complejidad: `O(b³)` pulsaciones como mucho (`b` botones), con conjuntos para
  deduplicar; en mi input son 78 valores distintos.

```bash
./gradlew :Day5:problem1:run
```

**Resultado del ejemplo:** `4268`

**Resultado con mi input:** `21037`

## Parte 2 — Sin límite de pulsaciones

Ahora se pueden pulsar los botones sin límite, pero la pantalla solo admite
**cuatro dígitos**: si una pulsación fuese a superar `9999`, el botón no hace
nada y el valor se queda como estaba.

### Solución

Es la **clausura** de `0` bajo los botones, restringida a `0..9999`:

1. Cola con `0` y un array de visitados de tamaño 10 000.
2. Sacar un valor, aplicar todos los botones con `Microwave.applyCapped` (si el
   resultado supera `9999`, se descarta y se mantiene el valor).
3. Encolar los resultados no visitados.
4. Sumar todos los visitados.

Como el espacio de estados es finito y pequeño, el recorrido termina siempre.
La lógica de los botones y el parseo viven ahora en `Microwave` (`:Util`) y las
comparten las dos partes.

- Código: [`problem2/src/main/kotlin/aoc2026/day5/problem2/Solution.kt`](problem2/src/main/kotlin/aoc2026/day5/problem2/Solution.kt)
- Tests: [`problem2/src/test/kotlin/aoc2026/day5/problem2/SolutionTest.kt`](problem2/src/test/kotlin/aoc2026/day5/problem2/SolutionTest.kt)
- Complejidad: `O(10000 · b)` en tiempo y `O(10000)` en memoria, con `b`
  botones. En mi input se alcanzan 8739 valores distintos.

```bash
./gradlew :Day5:problem2:run
```

**Resultado del ejemplo:** `35332647`

**Resultado con mi input:** `40146633`

## Resumen

| Parte | Respuesta (input real) |
|-------|------------------------|
| 1     | `21037`                |
| 2     | `40146633`             |
