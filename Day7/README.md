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

## Parte 2

Pendiente de enunciado.
