# Ejercicios: La clase Math en Java

## Ejercicio 1. Valor absoluto

Solicita al usuario un número entero y muestra su valor absoluto utilizando `Math.abs()`.

Ejemplo:

```text
Introduce un número: -25
Valor absoluto: 25
```

## Ejercicio 2. Mayor y menor

Solicita dos números enteros y muestra cuál es el mayor y cuál es el menor utilizando `Math.max()` y `Math.min()`.

Ejemplo:

```text
Introduce el primer número: 15
Introduce el segundo número: 28

Mayor: 28
Menor: 15
```

## Ejercicio 3. Diferencia entre dos números

Solicita dos números enteros y calcula la distancia que existe entre ellos, independientemente de cuál sea mayor.

Utiliza `Math.abs()`.

Ejemplo:

```text
Introduce el primer número: 25
Introduce el segundo número: 40
Diferencia: 15
```

## Ejercicio 4. Potencia de un número

Solicita al usuario una base y un exponente.

Calcula la potencia utilizando `Math.pow()`.

Ejemplo:

```text
Introduce la base: 2
Introduce el exponente: 8
Resultado: 256.0
```

**Ampliación:** permite introducir exponentes negativos y comprueba qué sucede cuando la base es cero.

## Ejercicio 5. Raíz cuadrada

Solicita un número al usuario y calcula su raíz cuadrada utilizando `Math.sqrt()`.

Si el número es negativo, muestra un mensaje indicando que no se puede calcular su raíz cuadrada dentro de los números reales.

Ejemplo:

```text
Introduce un número: 144
Raíz cuadrada: 12.0
```

## Ejercicio 6. Redondeo de números

Solicita un número decimal y muestra tres resultados:

- Su redondeo al entero más próximo mediante `Math.round()`.
- Su redondeo hacia abajo mediante `Math.floor()`.
- Su redondeo hacia arriba mediante `Math.ceil()`.

Ejemplo:

```text
Introduce un número decimal: 7.35

Redondeo normal: 7
Redondeo hacia abajo: 7.0
Redondeo hacia arriba: 8.0
```

**Ampliación:** prueba también con números negativos y explica las diferencias entre los tres resultados.

## Ejercicio 7. Redondear a dos decimales

Solicita un número decimal y redondéalo a dos cifras decimales utilizando `Math.round()`.

Pista: multiplica el número por 100, redondéalo y divide el resultado entre 100.0.

Ejemplo:

```text
Introduce un número: 12.3456
Resultado: 12.35
```

## Ejercicio 8. Área y perímetro de un círculo

Solicita el radio de un círculo y calcula:

- Su diámetro.
- Su perímetro.
- Su área.

Utiliza `Math.PI`.

Las fórmulas son:

$$d = 2r$$

$$P = 2\pi r$$

$$A = \pi r^2$$

Ejemplo:

```text
Introduce el radio: 5

Diámetro: 10.0
Perímetro: 31.42
Área: 78.54
```

Muestra los resultados con dos decimales.

## Ejercicio 9. Hipotenusa de un triángulo

Solicita los dos catetos de un triángulo rectángulo y calcula su hipotenusa utilizando el teorema de Pitágoras.

$$h = \sqrt{a^2 + b^2}$$

Utiliza `Math.pow()` y `Math.sqrt()`.

Ejemplo:

```text
Introduce el primer cateto: 3
Introduce el segundo cateto: 4
Hipotenusa: 5.0
```

## Ejercicio 10. Distancia entre dos puntos

Solicita las coordenadas de dos puntos del plano cartesiano:

- Punto A: (x1, y1).
- Punto B: (x2, y2).

Calcula la distancia entre ambos puntos utilizando:

$$d = \sqrt{(x_2-x_1)^2+(y_2-y_1)^2}$$

Ejemplo:

```text
Introduce x1: 2
Introduce y1: 3
Introduce x2: 5
Introduce y2: 7

Distancia: 5.0
```

## Ejercicio 11. Conversión de grados a radianes

Solicita un ángulo expresado en grados y conviértelo a radianes utilizando `Math.toRadians()`.

Muestra el resultado con cuatro decimales.

Ejemplo:

```text
Introduce un ángulo en grados: 90
Ángulo en radianes: 1.5708
```

## Ejercicio 12. Funciones trigonométricas

Solicita un ángulo en grados y calcula su seno, coseno y tangente.

Utiliza:

- `Math.toRadians()`.
- `Math.sin()`.
- `Math.cos()`.
- `Math.tan()`.

Muestra los resultados con cuatro decimales.

Ejemplo:

```text
Introduce un ángulo en grados: 45

Seno: 0.7071
Coseno: 0.7071
Tangente: 1.0000
```

**Importante:** las funciones trigonométricas reciben los ángulos en radianes.

## Ejercicio 13. Número más cercano a cero

Solicita tres números enteros y determina cuál de ellos está más cerca de cero.

Utiliza `Math.abs()` para calcular sus valores absolutos.

Ejemplo:

```text
Introduce el primer número: -12
Introduce el segundo número: 5
Introduce el tercer número: -3

El número más cercano a cero es: -3
```

Si varios números tienen la misma distancia al cero, muestra cualquiera de ellos.

## Ejercicio 14. Número más próximo

Solicita un número decimal y determina los dos números enteros entre los que se encuentra.

Utiliza `Math.floor()` y `Math.ceil()`.

Ejemplo:

```text
Introduce un número decimal: 8.35

Entero inferior: 8
Entero superior: 9
```

Comprueba también el comportamiento cuando el número introducido es negativo o es exactamente un número entero.

## Ejercicio 15. Aproximación de una raíz cuadrada

Solicita un número entero positivo y calcula su raíz cuadrada.

Muestra:

- La raíz cuadrada exacta aproximada mediante `Math.sqrt()`.
- El entero inferior mediante `Math.floor()`.
- El entero superior mediante `Math.ceil()`.

Ejemplo:

```text
Introduce un número: 30

Raíz cuadrada: 5.4772
Entero inferior: 5
Entero superior: 6
```

## Ejercicio 16. Cálculo de una hipoteca simplificada

Solicita al usuario:

- El capital solicitado.
- El tipo de interés anual en porcentaje.
- El número de años del préstamo.

Calcula la cuota mensual utilizando la fórmula:

$$C = P \cdot \frac{i(1+i)^n}{(1+i)^n-1}$$

Donde:

- $P$ es el capital solicitado.
- $i$ es el interés mensual expresado como número decimal.
- $n$ es el número total de mensualidades.

Para calcularlos:

$$i = \frac{\text{interés anual}}{1200}$$

$$n = \text{años} \times 12$$

Utiliza `Math.pow()` para calcular las potencias.

Ejemplo:

```text
Capital solicitado: 150000
Interés anual (%): 3
Duración en años: 25

Cuota mensual: 711.32 €
```

Muestra la cuota con dos decimales.

## Ejercicio 17. Aproximación del número PI

Calcula una aproximación del número PI utilizando la siguiente serie:

$$\pi \approx 4\left(1-\frac{1}{3}+\frac{1}{5}-\frac{1}{7}+\frac{1}{9}-\cdots\right)$$

Solicita al usuario el número de términos que quiere utilizar.

Cuantos más términos se utilicen, mejor será la aproximación.

Al terminar, muestra:

- El número de términos utilizados.
- El valor aproximado obtenido.
- El valor de `Math.PI`.
- El error absoluto entre ambos valores.

Utiliza `Math.abs()` para calcular el error.

## Ejercicio 18. Cálculo de la distancia de frenado

Solicita la velocidad de un vehículo en kilómetros por hora y calcula su distancia de frenado aproximada.

Utiliza la fórmula:

$$d = \frac{v^2}{2\mu g}$$

Donde:

- $v$ es la velocidad en metros por segundo.
- $\mu$ es el coeficiente de rozamiento, que será 0.7.
- $g$ es la aceleración de la gravedad, que será 9.81 m/s².

Primero convierte la velocidad a metros por segundo:

$$v = \frac{\text{velocidad en km/h}}{3.6}$$

Ejemplo:

```text
Introduce la velocidad (km/h): 90

Velocidad (m/s): 25.00
Distancia de frenado: 45.48 metros
```

Muestra los resultados con dos decimales.

## Ejercicio 19. Aproximación de una raíz mediante Newton-Raphson

Solicita un número positivo y calcula su raíz cuadrada utilizando el método de Newton-Raphson.

Se parte de una aproximación inicial:

$$x_0 = \frac{n}{2}$$

En cada iteración se calcula una nueva aproximación:

$$x_{nuevo} = \frac{1}{2}\left(x+\frac{n}{x}\right)$$

Repite el proceso hasta que la diferencia entre dos aproximaciones consecutivas sea inferior a 0.000001.

Utiliza `Math.abs()` para calcular la diferencia.

Al terminar, muestra:

- La raíz calculada mediante el algoritmo.
- La raíz obtenida con `Math.sqrt()`.
- El número de iteraciones realizadas.
- La diferencia entre ambos resultados.

## Ejercicio 20. Simulador de funciones matemáticas

Crea un programa que solicite dos números y muestre un menú con las siguientes operaciones:

1. Valor absoluto del primer número.
2. Valor máximo de los dos números.
3. Valor mínimo de los dos números.
4. Potencia del primer número elevado al segundo.
5. Raíz cuadrada del primer número.
6. Redondeo del primer número.
7. Salir.

El usuario podrá seleccionar una operación y el programa mostrará el resultado correspondiente.

El menú debe repetirse hasta que el usuario seleccione la opción de salir.

Utiliza `switch` para seleccionar la operación y `Math` para realizar los cálculos.

Comprueba que no se intente calcular la raíz cuadrada de un número negativo.