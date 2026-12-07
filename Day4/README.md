# Día 4 — Perilous Pier

## Enunciado (resumen)

Cada línea del input es un **barcode**: una secuencia de colores tomados de
`r`, `o`, `y`, `g`, `b`, `v`, salvo posiciones ilegibles marcadas con `?`.

La impresora recibe una lista de instrucciones (una por color) y la repite
en bucle hasta alcanzar la longitud pedida, cortando el sobrante. Hay que usar
la lista **más corta posible** para cada barcode, pudiendo elegir libremente el
color de las posiciones `?`.

En otras palabras: para cada barcode hay que encontrar el **periodo mínimo**
compatible con los colores conocidos.

Ejemplo del enunciado:

| Barcode     | Mínimo | Una lista válida |
|-------------|:------:|------------------|
| `rgbrgbrgbr`| 3      | `rgb`            |
| `?rv`       | 2      | `vr`             |
| `o??v???y`  | 5      | `ovyvo`          |
| `??bg?v??`  | 4      | `bvbg`           |
| `??b?????`  | 1      | `b`              |
| `???`       | 1      | `r` (cualquiera) |

Total: `3 + 2 + 5 + 4 + 1 + 1 = 16`.

## Parte 1 — Suma de instrucciones mínimas

### Solución

Para cada barcode se prueban longitudes de periodo `p = 1, 2, …` y se comprueba
si es compatible:

- Dos posiciones `i` y `j` con `i ≡ j (mod p)` caen en la misma instrucción, así
  que si ambas son conocidas deben tener el **mismo color**.
- Las posiciones `?` no imponen nada.

El primer `p` que pasa la comprobación es el mínimo; como los periodos se prueban
en orden ascendente el resultado es determinista. Si ningún `p < n` encaja, la
propia longitud del barcode es válida (lista completa), de modo que siempre hay
solución.

- Código: [`problem1/src/main/kotlin/aoc2026/day4/problem1/Solution.kt`](problem1/src/main/kotlin/aoc2026/day4/problem1/Solution.kt)
- Tests: [`problem1/src/test/kotlin/aoc2026/day4/problem1/SolutionTest.kt`](problem1/src/test/kotlin/aoc2026/day4/problem1/SolutionTest.kt)
- Complejidad: `O(L · p)` por barcode (`p` el periodo respuesta), es decir
  `O(L²)` en el peor caso, con `L` la longitud del barcode. En mi input las
  longitudes son como mucho 8, así que es inmediato.

```bash
./gradlew :Day4:problem1:run
```

**Resultado del ejemplo:** `16`

**Resultado con mi input:** `7893`

## Parte 2 — Un único barcode gigante

El documento no era una lista: **quitando los saltos de línea** queda un solo
barcode larguísimo que hay que reimprimir. El problema es el mismo de la parte 1,
solo que sobre la cadena concatenada.

### Solución

`parse` une todas las líneas sin separador (ignorando líneas vacías) y `solve`
busca el periodo mínimo igual que en la parte 1:

1. Probar `p = 1, 2, 3, …`.
2. Comprobar que no haya dos posiciones conocidas con el mismo `i mod p` y
   colores distintos.
3. El primer `p` válido es la respuesta.

Con el documento del ejemplo (70 caracteres tras concatenar) el mínimo es `16`,
p. ej. con `rrovbrgogryybvro`.

- Código: [`problem2/src/main/kotlin/aoc2026/day4/problem2/Solution.kt`](problem2/src/main/kotlin/aoc2026/day4/problem2/Solution.kt)
- Tests: [`problem2/src/test/kotlin/aoc2026/day4/problem2/SolutionTest.kt`](problem2/src/test/kotlin/aoc2026/day4/problem2/SolutionTest.kt)
- Complejidad: `O(L²)` en el peor caso (`L` la longitud concatenada), aunque en
  la práctica cada periodo falla enseguida. En mi input `L = 20000`. La
  minimalidad se comprueba exhaustivamente: se descartan todos los periodos
  menores que `1995` antes de aceptarlo.

```bash
./gradlew :Day4:problem2:run
```

**Resultado del ejemplo:** `16`

**Resultado con mi input:** `1995`

## Resumen

| Parte | Respuesta (input real) |
|-------|------------------------|
| 1     | `7893`                 |
| 2     | `1995`                 |
