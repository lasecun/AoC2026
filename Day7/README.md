# Día 7 — The Emergency Backup Shovel

## Enunciado (resumen)

Los Elfos han enterrado una barrena bajo la ceniza de un volcán, pero nadie trajo
la pala. Hay una pala de emergencia y sus instrucciones de localización (el input)
describen un conjunto de localizaciones 2D, cada una con un nombre único formado
por letras mayúsculas.

Hay tres tipos de instrucción:

| Forma | Significado |
|-------|-------------|
| `X is at 123,456` | Coordenadas absolutas de `X`. |
| `Y is -2,+8 from X` | `Y = X + (-2,+8)`. |
| `Z is between X and Y` | `Z` está exactamente a mitad de camino entre `X` e `Y`. |

El input contiene además muchas instrucciones de relleno que no tienen nada que
ver con la pala: solo importa el componente conectado con `SHOVEL`.

En el ejemplo:

```
A is at 10606,13707
B is +17,-161 from A
C is -91,+60 from D
E is at 10379,13888
G is +0,-0 from H
SHOVEL is between F and C
F is at 9960,13817
D is between E and B
```

`SHOVEL` acaba en `10185,13797`.

## Solución

1. **Parseo** con tres expresiones regulares a un `sealed interface Instruction`
   (`AbsoluteLocation`, `RelativeLocation`, `BetweenLocation`).
2. **Filtrado del componente**: se indexan las instrucciones por nombre y se hace
   un BFS desde `SHOVEL`, de modo que las instrucciones de relleno no afectan.
3. **Propagación de coordenadas** con una cola:
   - `AbsoluteLocation` siembra una posición conocida.
   - `RelativeLocation` funciona en ambos sentidos: si se conoce la referencia se
     calcula el destino (`ref + delta`) y si se conoce el destino se calcula la
     referencia (`destino - delta`).
   - `BetweenLocation` funciona en los tres sentidos: con los dos extremos se
     calcula el punto medio, y con el punto medio y un extremo se calcula el otro
     (`2 * medio - extremo`).
4. Cuando no se aprende ninguna coordenada nueva, la posición de `SHOVEL` está
   resuelta.

Cada instrucción se evalúa un número constante de veces, así que la complejidad
es `O(n)` en tiempo y `O(n)` en memoria.

### Detalles

- Los puntos medios se calculan con `Point.midpointOrNull`; si una instrucción de
  relleno no tiene punto medio entero se ignora en lugar de fallar.
- Si dos instrucciones del componente de la pala dan coordenadas distintas para
  la misma localización, el solver falla con un error de inconsistencia.
- La respuesta se ha contrastado con una segunda implementación independiente.

## Resultados

| | |
|---|---|
| Ejemplo | `10185,13797` |
| Input real | `11800,11207` |

```bash
./gradlew :Day7:problem1:run
```

- Código: [`problem1/src/main/kotlin/aoc2026/day7/problem1/Solution.kt`](problem1/src/main/kotlin/aoc2026/day7/problem1/Solution.kt)
- Tests: [`problem1/src/test/kotlin/aoc2026/day7/problem1/SolutionTest.kt`](problem1/src/test/kotlin/aoc2026/day7/problem1/SolutionTest.kt)

## Parte 2 — La X gigante

Los Elfos no saben dónde está enterrado el barril, pero recuerdan que lo
enterraron **bajo una X gigante**. Al revisar las instrucciones hay una
localización llamada literalmente `X` (aparece en `HF is between WQGKGN and X`):
la "X gigante" es esa localización, y hay que calcular sus coordenadas.

`X` no está en el componente de `SHOVEL`, sino en otro mucho mayor (761
localizaciones), y ahí la propagación de la parte 1 se queda atascada: hay ciclos
de instrucciones `between` que no se pueden resolver aplicando reglas locales
(por ejemplo, tres puntos que son el punto medio de los otros dos solo pueden
resolverse planteando el sistema de ecuaciones).

### Solución

1. Se filtra el componente conectado con `X` (igualmente para evitar el ruido).
2. Las instrucciones `from` (desplazamientos) se fusionan con un **union-find con
   desplazamientos**: cada localización queda como `valor(raíz) + offset`, lo que
   reduce el sistema a un grupo rígido por conexión.
3. Las instrucciones `at` y `between` se convierten en **ecuaciones lineales**
   sobre las coordenadas de cada grupo:
   - `X is at px,py` → `v(X) = p − offset(X)`
   - `Z is between X and Y` → `2·v(Z) − v(X) − v(Y) = off(X) + off(Y) − 2·off(Z)`
4. Se resuelven los dos ejes por separado con **eliminación de Gauss-Jordan** con
   pivoteo parcial.
5. Se comprueba el residuo del sistema y se redondea a entero (las coordenadas
   del puzle son enteras).

Para este input el sistema reducido tiene 484 grupos en lugar de 761
localizaciones. La complejidad es `O(k³)` en tiempo y `O(k²)` en memoria, con `k`
grupos rígidos.

### Resultados

| | |
|---|---|
| Input real | `11310,17924` |

```bash
./gradlew :Day7:problem2:run
```

- Código: [`problem2/src/main/kotlin/aoc2026/day7/problem2/Solution.kt`](problem2/src/main/kotlin/aoc2026/day7/problem2/Solution.kt)
- Tests: [`problem2/src/test/kotlin/aoc2026/day7/problem2/SolutionTest.kt`](problem2/src/test/kotlin/aoc2026/day7/problem2/SolutionTest.kt)

## Resumen

| Parte | Respuesta (input real) |
|-------|------------------------|
| 1     | `11800,11207`          |
| 2     | `11310,17924`          |
