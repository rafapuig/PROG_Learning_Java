# Ejercicios: Funciones y modularización en Java

**Java 26 — 1.º DAW**

Los ejercicios de esta colección permiten practicar la definición y utilización de funciones, los parámetros, la pila de llamadas, la recursividad, la sobrecarga y la programación procedural y modular.

En todos los ejercicios se utilizará:

- Java 26.
- `void main()` como punto de entrada.
- `IO.print()` e `IO.println()` para mostrar información.
- Métodos estáticos para las funciones auxiliares cuando sea necesario.

No se permite utilizar bibliotecas externas.

---

# Bloque 1. Definición e invocación de funciones

## Ejercicio 1. Operaciones matemáticas

Crea las siguientes funciones:

1. `sum`, que reciba dos números enteros y devuelva su suma.
2. `subtract`, que reciba dos números enteros y devuelva su diferencia.
3. `multiply`, que reciba dos números enteros y devuelva su producto.
4. `divide`, que reciba dos números reales y devuelva su división.

En el programa principal:

- Solicita dos números al usuario.
- Invoca las cuatro funciones.
- Muestra los resultados.

**Importante:** comprueba que el divisor no sea cero antes de realizar la división.

## Ejercicio 2. Conversor de unidades

Crea las siguientes funciones:

- `celsiusToFahrenheit`: convierte grados Celsius a Fahrenheit.
- `fahrenheitToCelsius`: convierte grados Fahrenheit a Celsius.
- `kilometersToMiles`: convierte kilómetros a millas.
- `milesToKilometers`: convierte millas a kilómetros.

Utiliza las siguientes fórmulas:

$$F = C \cdot \frac{9}{5} + 32$$

$$C = (F - 32) \cdot \frac{5}{9}$$

$$millas = kilómetros \cdot 0.621371$$

$$kilómetros = millas \cdot 1.609344$$

En el programa principal, solicita los datos necesarios y muestra las conversiones.

## Ejercicio 3. Números primos

Crea una función `isPrime` que reciba un número entero y devuelva `true` si es primo y `false` en caso contrario.

Un número primo es aquel que solamente es divisible entre uno y él mismo.

En el programa principal:

1. Solicita un número al usuario.
2. Comprueba si es primo.
3. Muestra el resultado.
4. Muestra todos los números primos comprendidos entre 1 y el número introducido.

Para resolver el último apartado, reutiliza la función `isPrime`.

## Ejercicio 4. Estadísticas de un array

Crea las siguientes funciones:

- `calculateSum`: devuelve la suma de los elementos de un array de enteros.
- `findMinimum`: devuelve el menor elemento.
- `findMaximum`: devuelve el mayor elemento.
- `calculateAverage`: devuelve la media aritmética.
- `countEven`: devuelve cuántos elementos son pares.
- `countOdd`: devuelve cuántos elementos son impares.

En el programa principal:

1. Crea un array de veinte números enteros.
2. Inicializa sus elementos con valores aleatorios entre 1 y 100.
3. Muestra el contenido del array.
4. Invoca todas las funciones.
5. Muestra los resultados.

---

# Bloque 2. Pila de llamadas y paso de parámetros

## Ejercicio 5. Seguimiento de la pila de llamadas

Observa el siguiente programa:

```java
void functionC() {
    IO.println("Inicio C");
    IO.println("Fin C");
}

void functionB() {
    IO.println("Inicio B");
    functionC();
    IO.println("Fin B");
}

void functionA() {
    IO.println("Inicio A");
    functionB();
    IO.println("Fin A");
}

void main() {
    IO.println("Inicio principal");
    functionA();
    IO.println("Fin principal");
}
```

Responde:

1. ¿Qué función se ejecuta primero?
2. ¿Qué función invoca a `functionA()`?
3. ¿Qué función invoca a `functionC()`?
4. ¿En qué orden se muestran los mensajes?
5. ¿Cuándo se elimina el marco de activación de `functionC()`?
6. ¿Qué función se encuentra en la parte superior de la pila cuando se está ejecutando `functionC()`?

Representa mediante dibujos la evolución de la pila de llamadas durante la ejecución.

## Ejercicio 6. Analizando los marcos de activación

Analiza el siguiente programa:

```java
void showNumber(int number) {
    int result = number * 2;

    IO.println("Resultado: " + result);
}

void process(int number) {
    showNumber(number);
    showNumber(number + 1);
}

void main() {
    int value = 5;

    process(value);
}
```

Responde:

1. ¿Cuántas veces se invoca `showNumber()`?
2. ¿Cuántos marcos de activación de `showNumber()` se crean?
3. ¿Qué valor recibe el parámetro `number` en cada llamada?
4. ¿Qué valor tiene la variable local `result` en cada llamada?
5. ¿Las dos llamadas comparten la misma variable local `result`?
6. Representa la pila de llamadas cuando se está ejecutando la primera llamada a `showNumber()`.

## Ejercicio 7. Paso por valor

Analiza el siguiente programa:

```java
void changeNumber(int number) {
    number = 50;
}

void main() {
    int value = 10;

    IO.println("Antes: " + value);

    changeNumber(value);

    IO.println("Después: " + value);
}
```

Responde:

1. ¿Qué valor se muestra antes de invocar la función?
2. ¿Qué valor recibe el parámetro `number`?
3. ¿Qué sucede cuando se ejecuta `number = 50`?
4. ¿Qué valor conserva `value` después de la llamada?
5. ¿Por qué la modificación no afecta a la variable original?

A continuación, modifica la función para que devuelva el nuevo valor y consigue que el programa principal muestre 50.

## Ejercicio 8. Modificación de arrays

Analiza el siguiente programa:

```java
void modifyArray(int[] numbers) {
    numbers[0] = 100;
    numbers[1] = 200;
}

void main() {
    int[] values = {10, 20, 30};

    modifyArray(values);

    for (int number : values) {
        IO.println(number);
    }
}
```

Responde:

1. ¿Qué resultado produce el programa?
2. ¿Por qué se modifican los elementos del array original?
3. ¿Java está utilizando paso por referencia?
4. ¿Qué es exactamente lo que recibe el parámetro `numbers`?
5. ¿Qué sucedería si dentro de la función se ejecutase esta instrucción?

```java
numbers = new int[]{1, 2, 3};
```

Modifica el programa para comprobar experimentalmente la diferencia entre modificar los elementos y asignar un array nuevo al parámetro.

## Ejercicio 9. Intercambiar dos valores

Queremos crear una función `swap` que intercambie los valores de dos variables enteras.

Por ejemplo:

```java
int first = 10;
int second = 20;
```

Después de invocar la función, queremos que:

```text
first = 20
second = 10
```

1. Intenta implementar una función `swap` que reciba dos parámetros de tipo `int`.
2. Comprueba si consigue modificar las variables originales.
3. Explica por qué no funciona.
4. Diseña una solución que utilice un array de dos elementos para intercambiar los valores.
5. Comprueba que la solución funciona desde el programa principal.

Explica qué diferencia existe entre pasar dos variables enteras y pasar un array que contiene dos enteros.

## Ejercicio 10. Devolver varios resultados

Una función solamente puede devolver un resultado mediante `return`.

Sin embargo, a veces necesitamos obtener varios resultados relacionados.

Crea una función que reciba un array de enteros y devuelva un registro `Statistics` con los siguientes componentes:

- Suma.
- Mínimo.
- Máximo.
- Media.

Declara el registro:

```java
record Statistics(int sum, int minimum, int maximum, double average) {}
```

La función debe calcular todos los valores y construir el registro correspondiente.

En el programa principal:

1. Crea un array de números.
2. Invoca la función.
3. Recibe el registro devuelto.
4. Muestra sus componentes.

---

# Bloque 3. Recursividad

## Ejercicio 11. Cuenta atrás recursiva

Crea una función recursiva `countdown` que reciba un número entero positivo y muestre una cuenta atrás hasta cero.

Por ejemplo, para el valor 5:

```text
5
4
3
2
1
0
```

La función debe finalizar cuando alcance el caso base.

A continuación:

1. Explica cuál es el caso base.
2. Explica cuál es el caso recursivo.
3. Dibuja la pila de llamadas cuando se ejecuta `countdown(3)`.
4. Indica en qué orden se crean y eliminan los marcos de activación.

## Ejercicio 12. Cuenta progresiva

Crea una función recursiva `countUp` que reciba dos números enteros: un valor inicial y un valor final.

La función debe mostrar todos los números comprendidos entre ambos, incluyendo los extremos.

Por ejemplo:

```java
countUp(3, 7);
```

Resultado:

```text
3
4
5
6
7
```

No utilices bucles dentro de la función.

¿Qué debería suceder si el valor inicial es mayor que el final?

## Ejercicio 13. Suma de los primeros N números

Crea una función recursiva `sumNumbers` que calcule la suma de los primeros N números naturales.

Por ejemplo:

$$S(5) = 1 + 2 + 3 + 4 + 5 = 15$$

La función debe cumplir:

$$S(0) = 0$$

$$S(n) = n + S(n-1)$$

En el programa principal, solicita un número y muestra la suma correspondiente.

Después, implementa una segunda versión utilizando un bucle y compara ambas soluciones.

## Ejercicio 14. Factorial

Implementa una función recursiva `factorial` que calcule el factorial de un número entero no negativo.

Recuerda:

$$0! = 1$$

$$n! = n \cdot (n-1)!$$

En el programa principal:

1. Solicita un número.
2. Calcula su factorial.
3. Muestra el resultado.

Utiliza `long` para almacenar el resultado y limita la entrada a valores cuyo factorial pueda representarse correctamente.

## Ejercicio 15. Potencia recursiva

Crea una función recursiva `power` que calcule una potencia entera.

La función recibirá dos parámetros:

- La base.
- El exponente, que será un entero no negativo.

Por ejemplo:

$$2^5 = 2 \cdot 2 \cdot 2 \cdot 2 \cdot 2 = 32$$

La función debe cumplir:

$$power(base, 0) = 1$$

$$power(base, exponent) = base \cdot power(base, exponent-1)$$

No utilices `Math.pow()`.

## Ejercicio 16. Suma de los dígitos

Crea una función recursiva `sumDigits` que calcule la suma de los dígitos de un número entero positivo.

Por ejemplo:

$$sumDigits(5832) = 5 + 8 + 3 + 2 = 18$$

Pistas:

- El último dígito se obtiene mediante el operador `% 10`.
- El número sin su último dígito se obtiene mediante una división entera entre 10.

No utilices cadenas ni arrays para resolverlo.

## Ejercicio 17. Máximo de un array mediante recursividad

Crea una función recursiva que encuentre el mayor elemento de un array de enteros.

La función recibirá:

- El array.
- La posición desde la que debe comenzar la búsqueda.

Por ejemplo:

```java
int[] numbers = {8, 3, 12, 5, 9};
```

La función debe devolver `12`.

No utilices bucles.

Debes definir claramente:

- El caso base.
- El caso recursivo.
- Cómo se conserva el mayor valor encontrado durante la búsqueda.

## Ejercicio 18. Desbordamiento de pila

Analiza los siguientes programas.

**Programa A:**

```java
void repeat(int number) {
    IO.println(number);
    repeat(number + 1);
}

void main() {
    repeat(1);
}
```

**Programa B:**

```java
void repeat(int number) {
    if (number == 0) {
        return;
    }

    IO.println(number);
    repeat(number - 1);
}

void main() {
    repeat(5);
}
```

Responde:

1. ¿Cuál de los dos programas termina correctamente?
2. ¿Cuál puede producir un `StackOverflowError`?
3. ¿Por qué?
4. ¿Qué función desempeña la condición `number == 0`?
5. ¿Qué sucedería si eliminásemos esa condición del programa B?

Modifica el programa A para que termine correctamente.

---

# Bloque 4. Sobrecarga de funciones

## Ejercicio 19. Sobrecarga de operaciones

Crea varias versiones sobrecargadas de una función denominada `sum`.

Debe permitir:

1. Sumar dos números enteros.
2. Sumar tres números enteros.
3. Sumar dos números reales.
4. Sumar todos los elementos de un array de enteros.

En el programa principal, invoca las cuatro versiones.

Explica cómo determina Java qué versión debe ejecutar en cada llamada.

## Ejercicio 20. Sobrecarga de áreas

Crea diferentes versiones sobrecargadas de una función `calculateArea`.

Debe permitir calcular:

- El área de un cuadrado, recibiendo un único lado.
- El área de un rectángulo, recibiendo anchura y altura.
- El área de un círculo, recibiendo el radio.
- El área de un triángulo, recibiendo base y altura.

En el programa principal, solicita los datos necesarios y muestra los resultados.

Ten cuidado: las funciones que reciben dos valores reales no pueden distinguirse únicamente por el significado que les damos a esos valores.

Por tanto, tendrás que diseñar las sobrecargas de manera que sus listas de parámetros sean diferentes.

## Ejercicio 21. ¿Es válida esta sobrecarga?

Indica si cada uno de los siguientes grupos de funciones constituye una sobrecarga válida.

Justifica todas las respuestas.

**Caso A:**

```java
int calculate(int number) {
    return number * 2;
}

double calculate(double number) {
    return number * 2;
}
```

**Caso B:**

```java
int calculate(int number) {
    return number * 2;
}

int calculate(int number, int factor) {
    return number * factor;
}
```

**Caso C:**

```java
int calculate(int number) {
    return number * 2;
}

double calculate(int number) {
    return number * 2.0;
}
```

**Caso D:**

```java
int calculate(int first, double second) {
    return (int) (first + second);
}

int calculate(double first, int second) {
    return (int) (first + second);
}
```

**Caso E:**

```java
int calculate(int first, int second) {
    return first + second;
}

int calculate(int second, int first) {
    return first - second;
}
```

---

# Bloque 5. Diseño procedural: divide y vencerás

## Ejercicio 22. Analizador de números

Desarrolla un programa que analice un número entero positivo.

El programa debe mostrar:

- Si es par o impar.
- Si es primo.
- La suma de sus dígitos.
- El número de dígitos.
- Su número invertido.
- Su factorial, si está dentro del rango admitido.

Organiza el programa mediante funciones independientes.

Como mínimo, debes implementar:

- `isEven`
- `isPrime`
- `sumDigits`
- `countDigits`
- `reverseNumber`
- `factorial`

El programa principal únicamente debe encargarse de solicitar el número, invocar las funciones y mostrar los resultados.

Evita repetir cálculos que puedan realizarse mediante una función ya implementada.

## Ejercicio 23. Gestión de notas

Desarrolla un programa para gestionar las calificaciones de un grupo de estudiantes.

Utiliza un registro:

```java
record Student(String name, double[] grades) {}
```

Cada estudiante tendrá un nombre y un array con sus calificaciones.

Crea un array con diez estudiantes.

El programa debe permitir:

1. Mostrar todos los estudiantes y sus calificaciones.
2. Calcular la nota media de un estudiante.
3. Calcular la nota media de la clase.
4. Encontrar al estudiante con la mejor media.
5. Encontrar al estudiante con la peor media.
6. Contar cuántos estudiantes han aprobado.
7. Mostrar las asignaturas en las que la media de la clase sea inferior a 5.

Organiza el programa utilizando funciones independientes.

Por ejemplo:

- `calculateStudentAverage`
- `calculateClassAverage`
- `findBestStudent`
- `findWorstStudent`
- `countPassedStudents`
- `calculateSubjectAverages`

El programa principal debe coordinar las operaciones.

## Ejercicio 24. Cajero automático

Desarrolla un programa que simule el funcionamiento de un cajero automático.

El programa debe gestionar una cuenta bancaria con:

- Número de cuenta.
- Titular.
- Saldo disponible.

Puedes utilizar el siguiente registro:

```java
record Account(String number, String owner, double balance) {}
```

El programa debe ofrecer un menú con las siguientes operaciones:

1. Consultar saldo.
2. Ingresar dinero.
3. Retirar dinero.
4. Mostrar los datos de la cuenta.
5. Salir.

Condiciones:

- No se puede ingresar una cantidad negativa o igual a cero.
- No se puede retirar una cantidad negativa o igual a cero.
- No se puede retirar más dinero del disponible.
- El saldo nunca puede ser negativo.

Organiza el programa mediante funciones independientes:

- `showMenu`
- `showBalance`
- `deposit`
- `withdraw`
- `showAccount`

**Importante:** como los registros son inmutables respecto a sus componentes, cuando cambie el saldo tendrás que construir un nuevo registro `Account` y utilizarlo como cuenta actualizada.

No concentres toda la lógica del programa dentro de `main`.

---

# Bloque 6. Acoplamiento, cohesión y modularización

## Ejercicio 25. Refactorización de un programa

El siguiente programa calcula estadísticas de un conjunto de notas, pero está mal organizado:

```java
void main() {
    double[] grades = {7.5, 4.2, 8.0, 3.5, 9.1, 6.0};

    double sum = 0;
    double minimum = grades[0];
    double maximum = grades[0];

    for (int i = 0; i < grades.length; i++) {
        sum += grades[i];

        if (grades[i] < minimum) {
            minimum = grades[i];
        }

        if (grades[i] > maximum) {
            maximum = grades[i];
        }
    }

    double average = sum / grades.length;

    IO.println("Suma: " + sum);
    IO.println("Mínimo: " + minimum);
    IO.println("Máximo: " + maximum);
    IO.println("Media: " + average);

    int passed = 0;

    for (int i = 0; i < grades.length; i++) {
        if (grades[i] >= 5) {
            passed++;
        }
    }

    IO.println("Aprobados: " + passed);

    int failed = 0;

    for (int i = 0; i < grades.length; i++) {
        if (grades[i] < 5) {
            failed++;
        }
    }

    IO.println("Suspensos: " + failed);
}
```

Realiza las siguientes tareas:

1. Identifica las diferentes responsabilidades que tiene el programa.
2. Explica por qué sería conveniente dividirlo en funciones.
3. Crea una función para calcular la suma.
4. Crea una función para encontrar el mínimo.
5. Crea una función para encontrar el máximo.
6. Crea una función para calcular la media.
7. Crea una función para contar los aprobados.
8. Crea una función para contar los suspensos.
9. Modifica `main` para que se limite a coordinar las llamadas y mostrar los resultados.

Finalmente, responde:

- ¿Ha aumentado o disminuido la cohesión de las funciones?
- ¿Ha disminuido el acoplamiento?
- ¿Qué ventajas tiene ahora el programa?

## Ejercicio 26. Detectar problemas de cohesión

Analiza la siguiente función:

```java
void processStudents(Student[] students) {
    double total = 0;

    for (Student student : students) {
        total += student.average();
    }

    IO.println("Media de la clase: " + total / students.length);

    for (Student student : students) {
        if (student.average() < 5) {
            IO.println("Suspenso: " + student.name());
        }
    }

    IO.println("Número de estudiantes: " + students.length);
}
```

Responde:

1. ¿Qué tareas realiza la función?
2. ¿Todas las tareas están relacionadas?
3. ¿Consideras que tiene una cohesión alta o baja?
4. ¿Cómo dividirías la función en varias funciones más pequeñas?

Reescribe el programa utilizando:

- `calculateClassAverage`
- `showFailedStudents`
- `countStudents`

El programa principal debe invocar estas funciones.

## Ejercicio 27. Detectar problemas de acoplamiento

Analiza el siguiente programa:

```java
int[] numbers = {10, 20, 30, 40, 50};

int calculateSum() {
    int sum = 0;

    for (int number : numbers) {
        sum += number;
    }

    return sum;
}

double calculateAverage() {
    return (double) calculateSum() / numbers.length;
}

void main() {
    IO.println("Suma: " + calculateSum());
    IO.println("Media: " + calculateAverage());
}
```

Las funciones utilizan directamente el array global `numbers`.

Responde:

1. ¿De qué variable depende `calculateSum`?
2. ¿De qué variable depende `calculateAverage`?
3. ¿Qué ocurriría si quisiéramos utilizar estas funciones con otro array?
4. ¿Cómo podríamos reducir las dependencias?

Modifica las funciones para que reciban el array como parámetro.

Compara las dos versiones y explica cuál permite reutilizar mejor las funciones.

---

# Bloque 7. Proyecto de modularización

## Ejercicio 28. Gestión de una tienda

Desarrolla una aplicación de consola para gestionar una pequeña tienda.

La aplicación debe permitir:

- Consultar el catálogo de productos.
- Buscar un producto por su nombre.
- Añadir unidades al inventario.
- Registrar ventas.
- Consultar el valor económico del inventario.
- Mostrar estadísticas de ventas.

Utiliza los siguientes registros:

```java
record Product(String name, double price, int stock) {}

record Sale(String productName, int units, double amount) {}
```

La aplicación debe gestionar:

- Un array de productos.
- Un array de ventas.
- El número de ventas realizadas.

### Organización del programa

Divide el programa en los siguientes módulos conceptuales:

**ProductModule**

Funciones relacionadas con los productos:

- Mostrar el catálogo.
- Buscar un producto.
- Calcular el valor del inventario.
- Actualizar el stock.

**SalesModule**

Funciones relacionadas con las ventas:

- Registrar una venta.
- Calcular el importe de una venta.
- Calcular el importe total vendido.
- Mostrar el historial de ventas.

**ReportModule**

Funciones relacionadas con los informes:

- Mostrar el producto con mayor stock.
- Mostrar el producto más caro.
- Mostrar el producto más vendido.
- Calcular el importe medio de las ventas.

**Main**

Se encargará de:

- Mostrar el menú.
- Solicitar las opciones al usuario.
- Invocar las funciones correspondientes.
- Controlar el funcionamiento general de la aplicación.

### Requisitos

1. Cada módulo debe agrupar funciones relacionadas.
2. Las funciones deben recibir mediante parámetros los datos que necesitan.
3. Evita utilizar variables globales para compartir información.
4. Evita repetir código.
5. Las funciones deben tener una responsabilidad clara.
6. El programa principal no debe contener la lógica interna de las operaciones.

### Ampliación

Organiza los módulos en diferentes archivos Java utilizando clases con métodos estáticos.

Por ejemplo:

```text
Store/
    |
    +-- Main.java
    |
    +-- ProductModule.java
    |
    +-- SalesModule.java
    |
    +-- ReportModule.java
```

---

# Bloque 8. Retos adicionales

## Reto 1. Torres de Hanoi

Las Torres de Hanoi son un problema clásico de recursividad.

Disponemos de tres varillas y varios discos de diferentes tamaños.

Inicialmente, todos los discos están colocados en la primera varilla, ordenados de mayor a menor.

El objetivo es trasladarlos a la tercera varilla siguiendo estas reglas:

1. Solamente se puede mover un disco cada vez.
2. No se puede colocar un disco grande encima de uno más pequeño.
3. Solamente se puede mover el disco que está en la parte superior de una varilla.

Crea una función recursiva:

```java
void hanoi(int disks, char origin, char destination, char auxiliary)
```

La función debe mostrar todos los movimientos necesarios.

Por ejemplo, para tres discos:

```text
Mover disco de A a C
Mover disco de A a B
Mover disco de C a B
Mover disco de A a C
Mover disco de B a A
Mover disco de B a C
Mover disco de A a C
```

¿Cuántos movimientos son necesarios para resolver el problema con 1, 2, 3, 4 y 5 discos?

Investiga la relación entre el número de discos y el número de movimientos.

## Reto 2. Ordenación recursiva

Implementa el algoritmo de ordenación Merge Sort utilizando recursividad.

El algoritmo debe:

1. Dividir el array en dos mitades.
2. Ordenar recursivamente cada mitad.
3. Combinar las dos mitades ordenadas.

No utilices `Arrays.sort()`.

Organiza la solución mediante funciones independientes:

- `mergeSort`
- `merge`

Explica por qué este algoritmo utiliza la estrategia divide y vencerás.

## Reto 3. Laberinto recursivo

Representa un laberinto mediante una matriz de caracteres:

- `#`: pared.
- `.`: camino libre.
- `S`: posición inicial.
- `E`: salida.

Crea una función recursiva que intente encontrar un camino desde `S` hasta `E`.

La función debe:

1. Comprobar si ha llegado a la salida.
2. Marcar las posiciones visitadas.
3. Explorar las cuatro direcciones posibles.
4. Evitar atravesar paredes.
5. Evitar visitar repetidamente una posición.

Cuando encuentre una solución, muestra el recorrido realizado.

---

# Preguntas de repaso

1. ¿Qué información almacena un marco de activación?
2. ¿Por qué una función puede tener varias llamadas pendientes de finalizar?
3. ¿Qué es un desbordamiento de pila?
4. ¿Qué diferencia existe entre un argumento y un parámetro?
5. ¿Qué mecanismo de paso de parámetros utiliza Java?
6. ¿Por qué podemos modificar los elementos de un array desde una función?
7. ¿Por qué no podemos sustituir desde una función el array original asignando otro array al parámetro?
8. ¿Qué diferencia existe entre el paso por valor y el paso por referencia?
9. ¿Qué dos elementos debe tener una función recursiva correctamente diseñada?
10. ¿Por qué las llamadas recursivas consumen espacio en la pila?
11. ¿Qué diferencia existe entre recursividad e iteración?
12. ¿Qué condiciones deben cumplir dos funciones para constituir una sobrecarga?
13. ¿Por qué no podemos sobrecargar funciones cambiando únicamente su tipo de retorno?
14. ¿Qué significa que un programa tenga bajo acoplamiento?
15. ¿Qué significa que una función tenga alta cohesión?
16. ¿Qué relación existe entre la programación procedural y la estrategia divide y vencerás?
17. ¿Qué ventajas tiene agrupar funciones relacionadas en módulos?
18. ¿Qué diferencia existe entre un módulo conceptual y un paquete Java?
19. ¿Por qué es conveniente que una función reciba sus datos mediante parámetros?
20. ¿Qué responsabilidades debería tener el programa principal en una aplicación modular?