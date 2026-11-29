# Utilización de la clase Random en Java

Java proporciona la clase `Random`, que permite generar valores pseudoaleatorios. Podemos utilizarla para simular dados, realizar sorteos, crear contraseñas, generar datos de prueba o desarrollar pequeños juegos.

Los valores generados son pseudoaleatorios porque se obtienen mediante un algoritmo matemático. Aunque parecen aleatorios, se calculan a partir de un valor inicial llamado *semilla*.

## 1. Importar la clase Random

La clase `Random` pertenece al paquete `java.util`.

Para utilizarla, debemos importarla al principio del programa:

```java
import java.util.Random;
```

Después, creamos un objeto de tipo `Random`:

```java
Random random = new Random();
```

A partir de ese momento podemos utilizarlo para generar valores aleatorios.

```java
import java.util.Random;

void main() {
    Random random = new Random();

    int number = random.nextInt();

    IO.println(number);
}
```

Cada vez que ejecutemos el programa, normalmente obtendremos un valor diferente.

## 2. Generar números enteros

El método `nextInt()` genera un número entero aleatorio dentro del rango de valores que puede representar un `int`.

```java
int number = random.nextInt();
```

El resultado puede ser positivo, negativo o cero.

### 2.1. Generar un entero dentro de un límite

También podemos indicar un límite superior utilizando `nextInt(bound)`.

```java
int number = random.nextInt(10);
```

En este caso, el resultado estará comprendido entre 0 y 9.

**Importante:** el límite superior no está incluido.

La expresión:

```java
random.nextInt(10)
```

puede generar cualquiera de estos valores:

```text
0, 1, 2, 3, 4, 5, 6, 7, 8, 9
```

### 2.2. Generar un entero entre dos valores

Para generar un número entre un mínimo y un máximo, ambos incluidos, podemos utilizar esta expresión:

```java
int number = random.nextInt(max - min + 1) + min;
```

Por ejemplo, para generar un número entre 5 y 15:

```java
int number = random.nextInt(15 - 5 + 1) + 5;
```

También podemos escribirlo directamente:

```java
int number = random.nextInt(11) + 5;
```

El resultado estará comprendido entre 5 y 15.

La fórmula general es:

```java
random.nextInt(max - min + 1) + min
```

Donde:

- `min` es el valor mínimo que queremos obtener.
- `max` es el valor máximo que queremos obtener.
- Ambos límites están incluidos.

## 3. Generar números decimales

El método `nextDouble()` genera un número decimal de tipo `double` comprendido entre 0.0 (incluido) y 1.0 (excluido).

```java
double number = random.nextDouble();
```

Algunos resultados posibles:

```text
0.125478
0.873421
0.005612
0.999231
```

### 3.1. Generar un decimal dentro de un rango

Podemos adaptar el resultado para obtener un número entre dos límites:

```java
double number = min + random.nextDouble() * (max - min);
```

Por ejemplo, para generar un número entre 10.0 y 20.0:

```java
double number = 10.0 + random.nextDouble() * 10.0;
```

El resultado estará comprendido entre 10.0 (incluido) y 20.0 (excluido).

Si queremos mostrar dos decimales, podemos utilizar el formateo de texto:

```java
IO.println(String.format("%.2f", number));
```

**Importante:** el formateo solamente controla cómo se muestra el número. No modifica su valor original.

## 4. Generar valores booleanos

El método `nextBoolean()` genera aleatoriamente un valor `true` o `false`.

```java
boolean result = random.nextBoolean();
```

Podemos utilizarlo directamente en una condición:

```java
if (random.nextBoolean()) {
    IO.println("Heads");
} else {
    IO.println("Tails");
}
```

Este ejemplo simula el lanzamiento de una moneda.

## 5. Generar números long

El método `nextLong()` genera un número entero de tipo `long`.

```java
long number = random.nextLong();
```

También podemos indicar un límite superior:

```java
long number = random.nextLong(1000);
```

En este caso, el resultado estará comprendido entre 0 y 999.

Para generar un valor entre dos límites, ambos incluidos:

```java
long number = random.nextLong(max - min + 1) + min;
```

## 6. Generar caracteres aleatorios

La clase `Random` no dispone de un método específico para generar caracteres, pero podemos utilizar `nextInt()` para seleccionar una posición dentro de una secuencia de caracteres.

Por ejemplo, para generar una letra minúscula:

```java
char letter = (char) ('a' + random.nextInt(26));
```

El resultado será una letra comprendida entre `'a'` y `'z'`.

Para generar una letra mayúscula:

```java
char letter = (char) ('A' + random.nextInt(26));
```

También podemos seleccionar un carácter de una cadena:

```java
String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

char character = characters.charAt(
    random.nextInt(characters.length())
);
```

En este caso, el carácter se selecciona aleatoriamente entre todas las posiciones de la cadena.

## 7. Utilizar Random con bucles

Podemos combinar `Random` con los bucles para generar varios valores aleatorios.

Por ejemplo, para simular diez lanzamientos de un dado:

```java
Random random = new Random();

for (int i = 0; i < 10; i++) {
    int dice = random.nextInt(6) + 1;

    IO.println("Roll " + (i + 1) + ": " + dice);
}
```

Cada lanzamiento genera un número entre 1 y 6.

## 8. Utilizar Random con arrays

También podemos utilizar números aleatorios para rellenar arrays.

Por ejemplo, para generar un array con diez números enteros entre 1 y 100:

```java
Random random = new Random();

int[] numbers = new int[10];

for (int i = 0; i < numbers.length; i++) {
    numbers[i] = random.nextInt(100) + 1;
}
```

Podemos mostrar su contenido:

```java
for (int i = 0; i < numbers.length; i++) {
    IO.println(numbers[i]);
}
```

También podemos generar valores aleatorios para inicializar matrices bidimensionales:

```java
Random random = new Random();

int[][] matrix = new int[3][4];

for (int row = 0; row < matrix.length; row++) {
    for (int col = 0; col < matrix[row].length; col++) {
        matrix[row][col] = random.nextInt(10);
    }
}
```

En este ejemplo, cada posición de la matriz contiene un número entre 0 y 9.

## 9. Utilizar una semilla

Cuando creamos un objeto `Random` sin argumentos:

```java
Random random = new Random();
```

Java utiliza una semilla inicial que normalmente permite obtener secuencias diferentes en distintas ejecuciones.

Sin embargo, también podemos proporcionar nosotros mismos la semilla:

```java
Random random = new Random(12345);
```

La semilla determina la secuencia de valores que se generará.

Si creamos dos objetos `Random` con la misma semilla, ambos producirán la misma secuencia de números.

```java
Random random1 = new Random(12345);
Random random2 = new Random(12345);

for (int i = 0; i < 5; i++) {
    IO.println(random1.nextInt(100));
    IO.println(random2.nextInt(100));
}
```

Los valores aparecerán por parejas porque los dos generadores producen la misma secuencia.

Esto resulta útil cuando queremos repetir una prueba y obtener exactamente los mismos datos aleatorios.

## 10. Resumen de métodos

| Método | Resultado |
|---|---|
| `nextInt()` | Entero de cualquier valor posible. |
| `nextInt(bound)` | Entero entre 0 y `bound - 1`. |
| `nextLong()` | Número de tipo `long`. |
| `nextLong(bound)` | `long` entre 0 y `bound - 1`. |
| `nextDouble()` | Decimal entre 0.0 y 1.0, sin incluir 1.0. |
| `nextFloat()` | Decimal de tipo `float` entre 0.0 y 1.0, sin incluir 1.0. |
| `nextBoolean()` | Valor `true` o `false`. |

## 11. Ejemplo completo: juego de adivinar un número

El programa genera un número aleatorio entre 1 y 100. El usuario debe intentar adivinarlo.

Después de cada intento, el programa indica si el número buscado es mayor o menor.

```java
import java.util.Random;

void main() {
    Random random = new Random();

    int secretNumber = random.nextInt(100) + 1;
    int guess;
    int attempts = 0;

    IO.println("GUESS THE NUMBER");
    IO.println("================");

    do {
        guess = Integer.parseInt(IO.readln("Enter a number: "));
        attempts++;

        if (guess < secretNumber) {
            IO.println("The secret number is greater.");
        } else if (guess > secretNumber) {
            IO.println("The secret number is smaller.");
        } else {
            IO.println("Congratulations! You guessed it.");
            IO.println("Attempts: " + attempts);
        }

    } while (guess != secretNumber);
}
```

## 12. Ideas fundamentales

- `Random` pertenece al paquete `java.util`.
- Para utilizarla, debemos importar la clase y crear un objeto `Random`.
- `nextInt(bound)` genera enteros desde 0 hasta `bound - 1`.
- Para generar un entero entre dos límites incluidos, utilizamos `random.nextInt(max - min + 1) + min`.
- `nextDouble()` genera decimales entre 0.0 y 1.0, sin incluir el 1.0.
- `nextBoolean()` genera aleatoriamente `true` o `false`.
- Podemos utilizar `Random` junto con condiciones, bucles y arrays.
- Si utilizamos siempre la misma semilla, obtenemos siempre la misma secuencia de valores.
- Los valores de `Random` son pseudoaleatorios y no deben utilizarse para contraseñas, claves de seguridad o información criptográfica.