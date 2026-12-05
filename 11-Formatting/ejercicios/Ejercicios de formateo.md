# Ejercicios: Formateo de texto en Java

## Ejercicio 1. Ficha personal

Solicita al usuario su nombre, edad y ciudad. Muestra los datos en una única línea utilizando `String.format()`.

Ejemplo:

```text
Nombre: Laura, Edad: 25, Ciudad: Valencia
```

Utiliza los especificadores adecuados para cada tipo de dato.

## Ejercicio 2. Precio de un producto

Solicita el nombre de un producto y su precio.

Muestra el resultado con dos decimales.

Ejemplo:

```text
Producto: Keyboard
Precio: 29.99 €
```

Utiliza `String.format()` para construir ambas líneas.

## Ejercicio 3. Conversión de temperaturas

Solicita una temperatura en grados Celsius y muestra su equivalencia en Fahrenheit.

La fórmula es:

$$F = C \times 1.8 + 32$$

Muestra ambas temperaturas con un decimal.

Ejemplo:

```text
Celsius:    25.0 ºC
Fahrenheit: 77.0 ºF
```

Utiliza anchuras para alinear los valores.

## Ejercicio 4. Factura simplificada

Solicita el nombre de un producto, su precio unitario y la cantidad comprada.

Calcula el importe total y muestra una factura con el siguiente formato:

```text
PRODUCTO: Raton
PRECIO UNITARIO:  15.50 €
CANTIDAD:             3
------------------------
TOTAL:            46.50 €
```

Los importes deben mostrarse con dos decimales y los valores numéricos deben quedar alineados a la derecha.

## Ejercicio 5. Tabla de multiplicar

Solicita un número entero y muestra su tabla de multiplicar desde el 1 hasta el 10.

Los resultados deben aparecer alineados en columnas.

Ejemplo para el número 7:

```text
 7 x  1 =  7
 7 x  2 = 14
 7 x  3 = 21
 7 x  4 = 28
 7 x  5 = 35
 7 x  6 = 42
 7 x  7 = 49
 7 x  8 = 56
 7 x  9 = 63
 7 x 10 = 70
```

Utiliza especificadores de anchura para que todos los números queden alineados.

## Ejercicio 6. Informe de notas

Solicita el nombre de tres alumnos y sus respectivas notas.

Muestra una tabla con las siguientes columnas:

- Nombre: 15 caracteres, alineado a la izquierda.
- Nota: 8 caracteres, alineada a la derecha y con dos decimales.
- Resultado: indica si ha aprobado (nota igual o superior a 5).

Ejemplo:

```text
ESTUDIANTE      NOTA    RESULTADO
---------------------------------
Laura           7.50    PASS
Pedro           4.25    FAIL
Marta           9.00    PASS
```

Utiliza `String.format()` para construir las filas de la tabla.

## Ejercicio 7. Estadísticas de un array

Crea un array de cinco números decimales e inicialízalo con valores.

Calcula su suma y su media.

Muestra un informe como el siguiente:

```text
ESTADISTICAS
------------------------
Numero de valores:     5
Suma:              42.50
Media:              8.50
```

Utiliza especificadores de anchura y precisión para alinear los resultados.

## Ejercicio 8. Porcentaje de aciertos

Solicita al usuario el número de respuestas correctas y el número total de preguntas de un examen.

Calcula el porcentaje de aciertos y muestra el resultado con dos decimales.

Ejemplo:

```text
Correct answers: 18
Total questions: 20
Success rate:    90.00%
```

Recuerda que para mostrar el carácter `%` en una cadena de formato debes utilizar `%%`.

## Ejercicio 9. Tabla de productos

Crea tres arrays:

- Un array de nombres de productos.
- Un array de precios.
- Un array de cantidades disponibles.

Inicializa los arrays con al menos cinco productos.

Muestra todos los productos en una tabla con las siguientes columnas:

- Código: 5 caracteres, alineado a la derecha.
- Producto: 15 caracteres, alineado a la izquierda.
- Precio: 10 caracteres, dos decimales y alineado a la derecha.
- Stock: 8 caracteres, alineado a la derecha.

Ejemplo:

```text
 CODE PRODUCT             PRICE    STOCK
----------------------------------------
    1 Keyboard           29.99       15
    2 Mouse              15.50       32
    3 Monitor           189.95        8
```

Utiliza un bucle para recorrer los arrays y `String.format()` para construir cada fila.

## Ejercicio 10. Reloj digital

Solicita al usuario las horas, los minutos y los segundos.

Muestra la hora utilizando siempre dos cifras para cada componente.

Ejemplo:

```text
Hours: 9
Minutes: 5
Seconds: 3

Time: 09:05:03
```

Investiga qué especificador permite completar con ceros por la izquierda.

## Ejercicio 11. Conversor de monedas

Solicita una cantidad en euros y calcula su equivalencia en dólares y libras.

Utiliza tipos `double` para las cantidades y establece estos cambios:

- 1 euro = 1.15 dólares.
- 1 euro = 0.86 libras.

Muestra el resultado con dos decimales y una presentación alineada:

```text
CURRENCY CONVERTER
----------------------------
Euros:             100.00 €
Dollars:           115.00 $
Pounds:             86.00 £
```

## Ejercicio 12. Ticket de compra

Crea un programa que solicite tres productos, sus precios y sus cantidades.

Calcula el importe de cada línea y el total de la compra.

Muestra un ticket con el siguiente formato:

```text
              MY STORE
========================================
PRODUCT          PRICE   QTY      TOTAL
----------------------------------------
Keyboard        29.99     1      29.99 €
Mouse           15.50     2      31.00 €
Monitor        189.95     1     189.95 €
----------------------------------------
TOTAL:                         250.94 €
========================================
```

Requisitos:

- Utiliza anchuras para alinear las columnas.
- Muestra todos los importes con dos decimales.
- Utiliza `String.format()` para construir las líneas del ticket.
- Utiliza `%%` si necesitas mostrar porcentajes en algún mensaje adicional.

## Ejercicio 13. Generador de informes

Crea un programa que genere un informe a partir de los datos de un array bidimensional de números decimales.

Cada fila representa a un alumno y contiene sus notas de tres evaluaciones.

El programa debe:

1. Mostrar una tabla con el nombre de cada alumno y sus tres notas.
2. Calcular la media de cada alumno.
3. Mostrar la media con dos decimales.
4. Indicar si ha aprobado o suspendido.
5. Calcular y mostrar la media general de la clase.

Ejemplo:

```text
STUDENT       TEST 1   TEST 2   TEST 3   AVERAGE   RESULT
---------------------------------------------------------
Laura          7.50     8.00     6.50      7.33    PASS
Pedro          4.00     5.00     3.50      4.17    FAIL
Marta          9.00     8.50     9.50      9.00    PASS
---------------------------------------------------------
CLASS AVERAGE: 6.83
```

Utiliza `String.format()` para construir todas las filas de la tabla.

## Ejercicio 14. Menú de consola

Construye un menú de consola utilizando `String.format()`.

El menú debe presentar cinco opciones, cada una con un número y una descripción.

Ejemplo:

```text
================================
          MAIN MENU
================================
  1. Create new file
  2. Open file
  3. Save file
  4. Close file
  5. Exit
================================
Select an option:
```

Requisitos:

- Utiliza `%-30s` para alinear las descripciones a la izquierda.
- Utiliza `%d` para mostrar los números de las opciones.
- Construye el menú completo en una variable `String`.
- Muestra el resultado con `IO.println()`.

## Ejercicio 15. Informe de estadísticas

Genera un informe a partir de un array de diez números enteros.

Calcula:

- El número de elementos.
- El valor mínimo.
- El valor máximo.
- La suma.
- La media.
- El porcentaje de números pares.

Presenta el informe con una estructura similar a esta:

```text
================================
       ARRAY STATISTICS
================================
Elements:                 10
Minimum:                   3
Maximum:                  98
Sum:                     425
Average:               42.50
Even numbers:             60.00%
================================
```

Utiliza `String.format()` para controlar la anchura, la alineación y la precisión de los valores.