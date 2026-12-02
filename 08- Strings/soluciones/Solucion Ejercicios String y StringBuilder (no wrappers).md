# Soluciones: Cadenas de caracteres en Java

Las soluciones utilizan Java 26 y archivos de código fuente compacto, con el método `void main()`.

Para leer datos se utiliza `IO.readln("mensaje")`, que muestra el mensaje y devuelve una cadena con el texto introducido.

Cuando necesitamos un número entero, convertimos esa cadena mediante `Integer.parseInt()`.

---

## Ejercicio 1. Longitud de un texto

El método `length()` devuelve el número de caracteres de una cadena.

```java
void main() {
    String text = IO.readln("Introduce un texto: ");

    IO.println("Longitud: " + text.length());
}
```

## Ejercicio 2. Primera y última letra

Antes de acceder a los caracteres, comprobamos que la cadena no esté vacía.

```java
void main() {
    String word = IO.readln("Introduce una palabra: ");

    if (word.length() == 0) {
        IO.println("La palabra está vacía.");
    } else {
        char first = word.charAt(0);
        char last = word.charAt(word.length() - 1);

        IO.println("Primer carácter: " + first);
        IO.println("Último carácter: " + last);
    }
}
```

El primer carácter está en la posición `0`. El último está en la posición `length() - 1`.

## Ejercicio 3. Contar una letra

Convertimos la frase y el carácter buscado a minúsculas para que la comparación no distinga entre mayúsculas y minúsculas.

```java
void main() {
    String text = IO.readln("Introduce una frase: ").toLowerCase();
    String letter = IO.readln("Introduce un carácter: ").toLowerCase();

    char target = letter.charAt(0);
    int count = 0;

    for (int i = 0; i < text.length(); i++) {
        if (text.charAt(i) == target) {
            count++;
        }
    }

    IO.println("Ocurrencias: " + count);
}
```

## Ejercicio 4. Contar vocales y consonantes

Recorremos la cadena y analizamos cada carácter.

Para distinguir las letras de otros caracteres, comprobamos si pertenecen a los intervalos de letras minúsculas y tenemos en cuenta la letra `ñ`.

```java
void main() {
    String text = IO.readln("Introduce una frase: ").toLowerCase();

    int vowels = 0;
    int consonants = 0;

    for (int i = 0; i < text.length(); i++) {
        char current = text.charAt(i);

        if ("aeiouáéíóúü".indexOf(current) >= 0) {
            vowels++;
        } else if ((current >= 'a' && current <= 'z') || current == 'ñ') {
            consonants++;
        }
    }

    IO.println("Vocales: " + vowels);
    IO.println("Consonantes: " + consonants);
}
```

Los espacios, números y signos de puntuación no pertenecen a ninguno de los dos grupos y, por tanto, no se cuentan.

## Ejercicio 5. Invertir una cadena

### Primera solución: recorriendo la cadena original

Comenzamos por el último carácter y avanzamos hacia el primero.

```java
void main() {
    String text = IO.readln("Introduce un texto: ");

    String reversed = "";

    for (int i = text.length() - 1; i >= 0; i--) {
        reversed += text.charAt(i);
    }

    IO.println("Texto invertido: " + reversed);
}
```

### Segunda solución: utilizando StringBuilder

El método `reverse()` invierte el contenido del `StringBuilder`.

```java
void main() {
    String text = IO.readln("Introduce un texto: ");

    StringBuilder reversed = new StringBuilder(text);

    reversed.reverse();

    IO.println("Texto invertido: " + reversed);
}
```

## Ejercicio 6. Comprobar si contiene una palabra

Convertimos ambas cadenas a minúsculas y utilizamos `contains()`.

```java
void main() {
    String sentence = IO.readln("Introduce una frase: ").toLowerCase();
    String word = IO.readln("Introduce una palabra: ").toLowerCase();

    if (sentence.contains(word)) {
        IO.println("La palabra aparece en la frase.");
    } else {
        IO.println("La palabra no aparece en la frase.");
    }
}
```

## Ejercicio 7. Sustituir caracteres

### Primera solución: concatenando cadenas

Recorremos la cadena original y construimos otra añadiendo cada carácter. Si encontramos el carácter que queremos sustituir, añadimos el nuevo.

```java
void main() {
    String text = IO.readln("Introduce una frase: ");

    char oldChar = IO.readln("Carácter que quieres sustituir: ").charAt(0);
    char newChar = IO.readln("Nuevo carácter: ").charAt(0);

    String result = "";

    for (int i = 0; i < text.length(); i++) {
        char current = text.charAt(i);

        if (current == oldChar) {
            result += newChar;
        } else {
            result += current;
        }
    }

    IO.println("Resultado: " + result);
}
```

### Segunda solución: utilizando StringBuilder

Creamos un `StringBuilder` a partir de la cadena original y modificamos directamente los caracteres mediante `setCharAt()`.

```java
void main() {
    String text = IO.readln("Introduce una frase: ");

    char oldChar = IO.readln("Carácter que quieres sustituir: ").charAt(0);
    char newChar = IO.readln("Nuevo carácter: ").charAt(0);

    StringBuilder result = new StringBuilder(text);

    for (int i = 0; i < result.length(); i++) {
        if (result.charAt(i) == oldChar) {
            result.setCharAt(i, newChar);
        }
    }

    IO.println("Resultado: " + result);
}
```

## Ejercicio 8. Nombre completo

Utilizamos `toUpperCase()` y `toLowerCase()` para transformar las cadenas.

```java
void main() {
    String name = IO.readln("Introduce tu nombre: ");
    String surname = IO.readln("Introduce tus apellidos: ");

    String result = surname.toUpperCase() + ", " + name.toLowerCase();

    IO.println(result);
}
```

## Ejercicio 9. Comprobar un palíndromo

Un palíndromo se lee igual de izquierda a derecha que de derecha a izquierda.

Podemos comparar los caracteres situados en posiciones simétricas, avanzando desde ambos extremos hacia el centro.

```java
void main() {
    String word = IO.readln("Introduce una palabra: ").toLowerCase();

    boolean palindrome = true;

    int left = 0;
    int right = word.length() - 1;

    while (left < right && palindrome) {
        if (word.charAt(left) != word.charAt(right)) {
            palindrome = false;
        }

        left++;
        right--;
    }

    if (palindrome) {
        IO.println("La palabra es un palíndromo.");
    } else {
        IO.println("La palabra no es un palíndromo.");
    }
}
```

No necesitamos comparar todos los caracteres. Cuando llegamos al centro, ya hemos comprobado todas las parejas.

## Ejercicio 10. Analizar una frase

Recorremos la frase una sola vez para contar los espacios, las vocales y las apariciones de la letra `e`.

Para localizar la primera y la última `a`, podemos utilizar `indexOf()` y `lastIndexOf()`.

```java
void main() {
    String text = IO.readln("Introduce una frase: ");
    String lowerText = text.toLowerCase();

    int spaces = 0;
    int vowels = 0;
    int countE = 0;

    for (int i = 0; i < lowerText.length(); i++) {
        char current = lowerText.charAt(i);

        if (current == ' ') {
            spaces++;
        }

        if ("aeiouáéíóúü".indexOf(current) >= 0) {
            vowels++;
        }

        if (current == 'e') {
            countE++;
        }
    }

    int firstA = lowerText.indexOf('a');
    int lastA = lowerText.lastIndexOf('a');

    IO.println("Longitud: " + text.length());
    IO.println("Espacios: " + spaces);
    IO.println("Vocales: " + vowels);
    IO.println("Apariciones de e: " + countE);

    if (firstA == -1) {
        IO.println("La letra a no aparece en la frase.");
    } else {
        IO.println("Primera posición de a: " + firstA);
        IO.println("Última posición de a: " + lastA);
    }
}
```

Los métodos `indexOf()` y `lastIndexOf()` devuelven `-1` cuando el carácter buscado no aparece.

## Ejercicio 11. Validar una contraseña

Utilizamos cuatro variables booleanas para recordar si hemos encontrado cada tipo de carácter.

Para distinguir letras mayúsculas, minúsculas y números, comparamos los caracteres con sus respectivos intervalos.

```java
void main() {
    String password = IO.readln("Introduce una contraseña: ");

    boolean hasUppercase = false;
    boolean hasLowercase = false;
    boolean hasDigit = false;

    for (int i = 0; i < password.length(); i++) {
        char current = password.charAt(i);

        if ((current >= 'A' && current <= 'Z') ||
                "ÁÉÍÓÚÜ".indexOf(current) >= 0 ||
                current == 'Ñ') {
            hasUppercase = true;
        }

        if ((current >= 'a' && current <= 'z') ||
                "áéíóúü".indexOf(current) >= 0 ||
                current == 'ñ') {
            hasLowercase = true;
        }

        if (current >= '0' && current <= '9') {
            hasDigit = true;
        }
    }

    boolean valid = password.length() >= 8
            && hasUppercase
            && hasLowercase
            && hasDigit;

    if (valid) {
        IO.println("Contraseña válida.");
    } else {
        IO.println("Contraseña no válida.");
    }
}
```

La contraseña solamente será válida si cumple simultáneamente las cuatro condiciones.

## Ejercicio 12. Formatear un nombre

Utilizamos `indexOf()` para localizar el espacio y `substring()` para extraer las dos palabras.

Después, transformamos cada palabra para que su primera letra esté en mayúscula y el resto en minúsculas.

```java
void main() {
    String fullName = IO.readln("Introduce tu nombre completo: ");

    int separator = fullName.indexOf(' ');

    String firstName = fullName.substring(0, separator);
    String surname = fullName.substring(separator + 1);

    firstName = firstName.substring(0, 1).toUpperCase()
            + firstName.substring(1).toLowerCase();

    surname = surname.substring(0, 1).toUpperCase()
            + surname.substring(1).toLowerCase();

    IO.println(firstName + " " + surname);
}
```

Se supone que la entrada contiene exactamente dos palabras separadas por un espacio y que ambas tienen al menos un carácter.

## Ejercicio 13. Eliminar los espacios de una frase

Recorremos la cadena original y añadimos al `StringBuilder` todos los caracteres excepto los espacios.

```java
void main() {
    String text = IO.readln("Introduce una frase: ");

    StringBuilder result = new StringBuilder();

    for (int i = 0; i < text.length(); i++) {
        char current = text.charAt(i);

        if (current != ' ') {
            result.append(current);
        }
    }

    IO.println("Resultado: " + result);
}
```

## Ejercicio 14. Eliminar las vocales

Recorremos la cadena y añadimos al resultado solamente los caracteres que no sean vocales.

Convertimos previamente la cadena a minúsculas para poder reconocer las vocales sin distinguir entre mayúsculas y minúsculas.

```java
void main() {
    String text = IO.readln("Introduce una frase: ");
    String lowerText = text.toLowerCase();

    StringBuilder result = new StringBuilder();

    for (int i = 0; i < text.length(); i++) {
        char current = lowerText.charAt(i);

        if ("aeiouáéíóúü".indexOf(current) == -1) {
            result.append(text.charAt(i));
        }
    }

    IO.println("Resultado: " + result);
}
```

## Ejercicio 15. Contar palabras

Utilizamos una variable booleana para saber si estamos dentro de una palabra.

Cada vez que encontramos un carácter distinto de un espacio después de haber estado fuera de una palabra, sabemos que comienza una palabra nueva.

```java
void main() {
    String text = IO.readln("Introduce una frase: ");

    int words = 0;
    boolean insideWord = false;

    for (int i = 0; i < text.length(); i++) {
        char current = text.charAt(i);

        if (current != ' ') {
            if (!insideWord) {
                words++;
                insideWord = true;
            }
        } else {
            insideWord = false;
        }
    }

    IO.println("Número de palabras: " + words);
}
```

Este procedimiento permite contar palabras aunque haya varios espacios consecutivos o espacios al principio y al final.

No necesitamos dividir la cadena en un array.

## Ejercicio 16. Comprobar si dos palabras son anagramas

Dos palabras son anagramas si contienen exactamente las mismas letras con las mismas frecuencias.

Primero comprobamos que tengan la misma longitud.

Después, para cada carácter de la primera palabra, contamos cuántas veces aparece en ambas cadenas. Si las cantidades son diferentes, no pueden ser anagramas.

```java
void main() {
    String first = IO.readln("Introduce la primera palabra: ").toLowerCase();
    String second = IO.readln("Introduce la segunda palabra: ").toLowerCase();

    boolean anagrams = first.length() == second.length();

    for (int i = 0; i < first.length() && anagrams; i++) {
        char current = first.charAt(i);

        int countFirst = 0;
        int countSecond = 0;

        for (int j = 0; j < first.length(); j++) {
            if (first.charAt(j) == current) {
                countFirst++;
            }

            if (second.charAt(j) == current) {
                countSecond++;
            }
        }

        if (countFirst != countSecond) {
            anagrams = false;
        }
    }

    if (anagrams) {
        IO.println("Las palabras son anagramas.");
    } else {
        IO.println("Las palabras no son anagramas.");
    }
}
```

La solución no necesita ordenar las cadenas ni utilizar colecciones.

## Ejercicio 17. Construir una tabla de multiplicar

Utilizamos `Integer.parseInt()` para convertir el texto introducido en un número entero.

Después, construimos toda la tabla mediante llamadas a `append()`.

```java
void main() {
    int number = Integer.parseInt(IO.readln("Introduce un número: "));

    StringBuilder result = new StringBuilder();

    for (int i = 1; i <= 10; i++) {
        result.append(number)
                .append(" x ")
                .append(i)
                .append(" = ")
                .append(number * i)
                .append("\n");
    }

    IO.println(result);
}
```

Cada llamada a `append()` añade contenido al final de la cadena.

El carácter `"\n"` introduce un salto de línea.

## Ejercicio 18. Comprobar paréntesis

Utilizamos un contador para registrar cuántos paréntesis de apertura están pendientes de cerrar.

Cada vez que encontramos un paréntesis de apertura, incrementamos el contador.

Cada vez que encontramos uno de cierre, lo decrementamos.

Si el contador se vuelve negativo, significa que hemos encontrado un cierre sin una apertura previa.

```java
void main() {
    String expression = IO.readln("Introduce una expresión matemática: ");

    int counter = 0;
    boolean balanced = true;

    for (int i = 0; i < expression.length() && balanced; i++) {
        char current = expression.charAt(i);

        if (current == '(') {
            counter++;
        } else if (current == ')') {
            counter--;

            if (counter < 0) {
                balanced = false;
            }
        }
    }

    if (counter != 0) {
        balanced = false;
    }

    if (balanced) {
        IO.println("Los paréntesis están equilibrados.");
    } else {
        IO.println("Los paréntesis no están equilibrados.");
    }
}
```

Al finalizar, el contador también debe ser cero. De lo contrario, quedan paréntesis de apertura sin cerrar.

## Ejercicio 19. Eliminar caracteres repetidos consecutivos

Añadimos el primer carácter y, después, solamente aquellos caracteres que sean diferentes del anterior.

```java
void main() {
    String text = IO.readln("Introduce un texto: ");

    StringBuilder result = new StringBuilder();

    for (int i = 0; i < text.length(); i++) {
        char current = text.charAt(i);

        if (i == 0 || current != text.charAt(i - 1)) {
            result.append(current);
        }
    }

    IO.println("Resultado: " + result);
}
```

Por ejemplo, para la cadena `aaabbbccdaa`, conservamos:

- Una `a` del primer grupo.
- Una `b` del segundo grupo.
- Una `c` del tercer grupo.
- Una `d`.
- Las dos `a` finales forman otro grupo, por lo que conservamos una.

El resultado es `abcda`.

## Ejercicio 20. Comprimir una cadena

Recorremos la cadena identificando grupos de caracteres iguales consecutivos.

Para cada grupo, contamos sus repeticiones y añadimos el carácter seguido del contador.

```java
void main() {
    String text = IO.readln("Introduce un texto: ");

    StringBuilder result = new StringBuilder();

    int i = 0;

    while (i < text.length()) {
        char current = text.charAt(i);
        int count = 0;

        while (i < text.length() && text.charAt(i) == current) {
            count++;
            i++;
        }

        result.append(current).append(count);
    }

    IO.println("Texto comprimido: " + result);
}
```

Por ejemplo:

```text
Entrada:    aaabbccccdaa
Resultado:  a3b2c4d1a2
```

Si la cadena está vacía, el bucle no se ejecuta y el resultado también queda vacío.

## Ejercicio 21. Descomprimir una cadena

La cadena está formada por parejas de caracteres:

- El primero representa el carácter que hay que repetir.
- El segundo indica el número de repeticiones.

Como cada número ocupa una sola posición, avanzamos de dos en dos.

```java
void main() {
    String text = IO.readln("Introduce un texto comprimido: ");

    StringBuilder result = new StringBuilder();

    for (int i = 0; i < text.length(); i += 2) {
        char current = text.charAt(i);
        int count = text.charAt(i + 1) - '0';

        for (int j = 0; j < count; j++) {
            result.append(current);
        }
    }

    IO.println("Texto descomprimido: " + result);
}
```

La expresión:

```java
text.charAt(i + 1) - '0'
```

convierte un carácter numérico en su valor entero.

Por ejemplo, si el carácter es `'3'`, al restarle `'0'` obtenemos el número `3`.

La solución presupone que la entrada tiene el formato válido indicado en el enunciado.

## Ejercicio 22. Generar un identificador

Extraemos las tres primeras letras de cada palabra mediante `substring()`.

Después, generamos un número aleatorio de cuatro cifras utilizando `Math.random()`.

```java
void main() {
    String name = IO.readln("Introduce tu nombre: ");
    String firstSurname = IO.readln("Introduce tu primer apellido: ");
    String secondSurname = IO.readln("Introduce tu segundo apellido: ");

    String identifier = name.substring(0, 3)
            + firstSurname.substring(0, 3)
            + secondSurname.substring(0, 3);

    int randomNumber = 1000 + (int) (Math.random() * 9000);

    identifier = identifier.toUpperCase() + randomNumber;

    IO.println("Identificador: " + identifier);
}
```

La expresión:

```java
1000 + (int) (Math.random() * 9000)
```

genera un número entero comprendido entre `1000` y `9999`, ambos incluidos.

## Ejercicio 23. Comparar dos cadenas

Utilizamos los cuatro métodos solicitados:

- `equals()` compara el contenido distinguiendo mayúsculas y minúsculas.
- `equalsIgnoreCase()` compara ignorando mayúsculas y minúsculas.
- `compareTo()` permite establecer el orden lexicográfico.
- `contains()` comprueba si una cadena contiene a otra.

```java
void main() {
    String first = IO.readln("Introduce el primer texto: ");
    String second = IO.readln("Introduce el segundo texto: ");

    boolean equal = first.equals(second);
    boolean equalIgnoringCase = first.equalsIgnoreCase(second);

    int comparison = first.compareTo(second);

    boolean contains = first.contains(second) || second.contains(first);

    IO.println("Son iguales: " + equal);
    IO.println("Son iguales ignorando mayúsculas: " + equalIgnoringCase);

    if (comparison < 0) {
        IO.println("Primero en orden lexicográfico: " + first);
    } else if (comparison > 0) {
        IO.println("Primero en orden lexicográfico: " + second);
    } else {
        IO.println("Las dos cadenas son iguales.");
    }

    IO.println("Una contiene a la otra: " + contains);
}
```

El método `compareTo()` devuelve:

- Un valor negativo si la primera cadena precede a la segunda.
- Cero si ambas cadenas son iguales.
- Un valor positivo si la primera cadena va después de la segunda.

No debemos suponer que los resultados serán exactamente `-1`, `0` o `1`. Lo importante es su signo.

## Ejercicio 24. Generar una secuencia de caracteres

Recorremos la palabra y añadimos cada carácter tantas veces como su posición más uno.

```java
void main() {
    String word = IO.readln("Introduce una palabra: ");

    StringBuilder result = new StringBuilder();

    for (int i = 0; i < word.length(); i++) {
        char current = word.charAt(i);

        for (int j = 0; j <= i; j++) {
            result.append(current);
        }

        result.append("\n");
    }

    IO.println("Resultado:");
    IO.println(result);
}
```

El bucle exterior recorre los caracteres de la palabra.

El bucle interior repite cada carácter. Como `j` comienza en cero y termina en `i`, se realizan `i + 1` repeticiones.

## Ejercicio 25. Construir un menú de texto

Utilizamos `StringBuilder` para construir el menú mediante sucesivas llamadas a `append()`.

Después, solicitamos la opción y utilizamos una expresión `switch` para seleccionar la respuesta correspondiente.

```java
void main() {
    StringBuilder menu = new StringBuilder();

    menu.append("========================\n");
    menu.append("        MENÚ PRINCIPAL\n");
    menu.append("========================\n");
    menu.append("1. Nueva partida\n");
    menu.append("2. Cargar partida\n");
    menu.append("3. Configuración\n");
    menu.append("4. Salir\n");
    menu.append("========================\n");

    IO.println(menu);

    String option = IO.readln("Selecciona una opción: ");

    switch (option) {
        case "1" -> IO.println("Has seleccionado Nueva partida.");
        case "2" -> IO.println("Has seleccionado Cargar partida.");
        case "3" -> IO.println("Has seleccionado Configuración.");
        case "4" -> IO.println("Hasta pronto.");
        default -> IO.println("Opción no válida.");
    }
}
```

En este ejercicio utilizamos `StringBuilder` para generar un texto de varias líneas y `switch` para responder a la opción seleccionada.

---

## Consideraciones finales

- `String` permite almacenar y consultar cadenas de caracteres.
- `StringBuilder` permite construir y modificar secuencias de caracteres.
- `length()` devuelve la longitud de una cadena.
- `charAt()` permite acceder a un carácter mediante su posición.
- `substring()` permite extraer partes de una cadena.
- `indexOf()` y `lastIndexOf()` permiten localizar caracteres o fragmentos.
- `equals()` y `equalsIgnoreCase()` permiten comparar cadenas.
- `contains()` permite comprobar si una cadena contiene otra.
- `toUpperCase()` y `toLowerCase()` permiten cambiar entre mayúsculas y minúsculas.
- `append()` añade contenido a un `StringBuilder`.
- `setCharAt()` modifica un carácter de un `StringBuilder`.
- `reverse()` invierte el contenido de un `StringBuilder`.

Las soluciones están planteadas sin definir métodos propios y utilizando bucles, condicionales, cadenas, `StringBuilder` y tipos primitivos.