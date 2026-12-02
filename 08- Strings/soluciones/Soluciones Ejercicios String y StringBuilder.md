# Soluciones: Cadenas de caracteres en Java

Las soluciones utilizan Java 26 y su API de entrada y salida (`IO.print()`, `IO.println()` e `IO.readln()`).

Cada ejercicio se resuelve de forma independiente. No se utilizan métodos propios, tal como indican las recomendaciones del documento.

---

## Ejercicio 1. Longitud de un texto

Utilizamos el método `length()` para obtener el número de caracteres de una cadena.

```java
void main() {
    IO.print("Introduce un texto: ");
    String text = IO.readln();

    IO.println();
    IO.println("Longitud: " + text.length());
}
```

## Ejercicio 2. Primera y última letra

Antes de acceder a los caracteres, comprobamos que la cadena no esté vacía.

Utilizamos `charAt(0)` para obtener el primer carácter y `charAt(length() - 1)` para obtener el último.

```java
void main() {
    IO.print("Introduce una palabra: ");
    String word = IO.readln();

    if (word.isEmpty()) {
        IO.println("No se puede realizar la operación: la palabra está vacía.");
    } else {
        char first = word.charAt(0);
        char last = word.charAt(word.length() - 1);

        IO.println();
        IO.println("Primer carácter: " + first);
        IO.println("Último carácter: " + last);
    }
}
```

## Ejercicio 3. Contar una letra

Recorremos la cadena y comparamos cada carácter con la letra buscada.

Para ignorar las diferencias entre mayúsculas y minúsculas, convertimos ambos caracteres a minúsculas mediante `Character.toLowerCase()`.

```java
void main() {
    IO.print("Introduce una frase: ");
    String text = IO.readln();

    IO.print("Introduce un carácter: ");
    char letter = IO.readln().charAt(0);

    int count = 0;

    for (int i = 0; i < text.length(); i++) {
        char current = Character.toLowerCase(text.charAt(i));

        if (current == Character.toLowerCase(letter)) {
            count++;
        }
    }

    IO.println();
    IO.println("Ocurrencias: " + count);
}
```

## Ejercicio 4. Contar vocales y consonantes

Recorremos la cadena y comprobamos si cada carácter es una letra.

Si es una vocal, incrementamos el contador de vocales. En caso contrario, incrementamos el contador de consonantes.

Utilizamos `Character.isLetter()` para descartar espacios, números y signos de puntuación.

```java
void main() {
    IO.print("Introduce una frase: ");
    String text = IO.readln();

    int vowels = 0;
    int consonants = 0;

    for (int i = 0; i < text.length(); i++) {
        char current = Character.toLowerCase(text.charAt(i));

        if (Character.isLetter(current)) {
            if ("aeiouáéíóúü".indexOf(current) >= 0) {
                vowels++;
            } else {
                consonants++;
            }
        }
    }

    IO.println();
    IO.println("Vocales: " + vowels);
    IO.println("Consonantes: " + consonants);
}
```

## Ejercicio 5. Invertir una cadena

### Solución 1. Recorriendo la cadena original

Comenzamos por el último carácter y avanzamos hacia el primero.

Vamos concatenando cada carácter al resultado.

```java
void main() {
    IO.print("Introduce un texto: ");
    String text = IO.readln();

    String reversed = "";

    for (int i = text.length() - 1; i >= 0; i--) {
        reversed += text.charAt(i);
    }

    IO.println();
    IO.println("Texto invertido: " + reversed);
}
```

### Solución 2. Utilizando StringBuilder

La clase `StringBuilder` dispone del método `reverse()`, que invierte el contenido.

```java
void main() {
    IO.print("Introduce un texto: ");
    String text = IO.readln();

    StringBuilder reversed = new StringBuilder(text);

    reversed.reverse();

    IO.println();
    IO.println("Texto invertido: " + reversed);
}
```

## Ejercicio 6. Comprobar si contiene una palabra

Convertimos ambas cadenas a minúsculas y utilizamos `contains()` para comprobar si la palabra aparece en la frase.

```java
void main() {
    IO.print("Introduce una frase: ");
    String sentence = IO.readln();

    IO.print("Introduce una palabra: ");
    String word = IO.readln();

    if (sentence.toLowerCase().contains(word.toLowerCase())) {
        IO.println("La palabra aparece en la frase.");
    } else {
        IO.println("La palabra no aparece en la frase.");
    }
}
```

## Ejercicio 7. Sustituir caracteres

### Solución 1. Utilizando concatenaciones de String

Recorremos la cadena original y construimos otra.

En cada posición comprobamos si el carácter coincide con el que queremos sustituir.

```java
void main() {
    IO.print("Introduce una frase: ");
    String text = IO.readln();

    IO.print("Carácter que quieres sustituir: ");
    char oldChar = IO.readln().charAt(0);

    IO.print("Nuevo carácter: ");
    char newChar = IO.readln().charAt(0);

    String result = "";

    for (int i = 0; i < text.length(); i++) {
        char current = text.charAt(i);

        if (current == oldChar) {
            result += newChar;
        } else {
            result += current;
        }
    }

    IO.println();
    IO.println("Resultado: " + result);
}
```

### Solución 2. Utilizando StringBuilder y setCharAt()

Creamos un `StringBuilder` a partir de la cadena original.

El método `setCharAt()` permite modificar el carácter situado en una posición determinada.

```java
void main() {
    IO.print("Introduce una frase: ");
    String text = IO.readln();

    IO.print("Carácter que quieres sustituir: ");
    char oldChar = IO.readln().charAt(0);

    IO.print("Nuevo carácter: ");
    char newChar = IO.readln().charAt(0);

    StringBuilder result = new StringBuilder(text);

    for (int i = 0; i < result.length(); i++) {
        if (result.charAt(i) == oldChar) {
            result.setCharAt(i, newChar);
        }
    }

    IO.println();
    IO.println("Resultado: " + result);
}
```

## Ejercicio 8. Nombre completo

Utilizamos `toUpperCase()` para convertir los apellidos a mayúsculas y `toLowerCase()` para convertir el nombre a minúsculas.

```java
void main() {
    IO.print("Introduce tu nombre: ");
    String name = IO.readln();

    IO.print("Introduce tus apellidos: ");
    String surname = IO.readln();

    String result = surname.toUpperCase() + ", " + name.toLowerCase();

    IO.println();
    IO.println(result);
}
```

## Ejercicio 9. Comprobar un palíndromo

Una cadena es un palíndromo si es igual a su versión invertida.

Convertimos primero la palabra a minúsculas y después comparamos la cadena con su versión invertida.

```java
void main() {
    IO.print("Introduce una palabra: ");
    String word = IO.readln().toLowerCase();

    String reversed = new StringBuilder(word).reverse().toString();

    if (word.equals(reversed)) {
        IO.println("La palabra es un palíndromo.");
    } else {
        IO.println("La palabra no es un palíndromo.");
    }
}
```

## Ejercicio 10. Analizar una frase

Recorremos la cadena una sola vez para contar los espacios, las vocales y las apariciones de la letra `e`.

Para obtener la primera y última posición de la letra `a`, utilizamos `indexOf()` y `lastIndexOf()`.

```java
void main() {
    IO.print("Introduce una frase: ");
    String text = IO.readln();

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

    IO.println();
    IO.println("Longitud: " + text.length());
    IO.println("Espacios: " + spaces);
    IO.println("Vocales: " + vowels);
    IO.println("Ocurrencias de e: " + countE);

    if (firstA == -1) {
        IO.println("La letra a no aparece en la frase.");
    } else {
        IO.println("Primera posición de a: " + firstA);
        IO.println("Última posición de a: " + lastA);
    }
}
```

**Importante:** las posiciones de los caracteres comienzan en cero. Por eso, la primera `a` de una cadena puede encontrarse en la posición 0.

## Ejercicio 11. Validar una contraseña

Utilizamos tres variables booleanas para recordar si hemos encontrado una letra mayúscula, una minúscula y un número.

Recorremos la contraseña y comprobamos cada carácter mediante los métodos de la clase `Character`.

```java
void main() {
    IO.print("Introduce una contraseña: ");
    String password = IO.readln();

    boolean hasUppercase = false;
    boolean hasLowercase = false;
    boolean hasDigit = false;

    for (int i = 0; i < password.length(); i++) {
        char current = password.charAt(i);

        if (Character.isUpperCase(current)) {
            hasUppercase = true;
        }

        if (Character.isLowerCase(current)) {
            hasLowercase = true;
        }

        if (Character.isDigit(current)) {
            hasDigit = true;
        }
    }

    boolean valid = password.length() >= 8
            && hasUppercase
            && hasLowercase
            && hasDigit;

    IO.println();

    if (valid) {
        IO.println("Contraseña válida.");
    } else {
        IO.println("Contraseña no válida.");
    }
}
```

## Ejercicio 12. Formatear un nombre

Utilizamos `indexOf()` para localizar el espacio que separa las dos palabras.

Después extraemos cada parte mediante `substring()`.

Para cada palabra, convertimos su primera letra a mayúsculas y el resto a minúsculas.

```java
void main() {
    IO.print("Introduce tu nombre completo: ");
    String fullName = IO.readln();

    int space = fullName.indexOf(' ');

    String firstName = fullName.substring(0, space);
    String surname = fullName.substring(space + 1);

    String formattedName =
            firstName.substring(0, 1).toUpperCase()
            + firstName.substring(1).toLowerCase();

    String formattedSurname =
            surname.substring(0, 1).toUpperCase()
            + surname.substring(1).toLowerCase();

    IO.println();
    IO.println(formattedName + " " + formattedSurname);
}
```

**Observación:** esta solución presupone que el usuario introduce exactamente dos palabras separadas por un espacio, tal como indica el enunciado.

## Ejercicio 13. Eliminar los espacios de una frase

Recorremos la cadena y añadimos al `StringBuilder` únicamente los caracteres que no sean espacios.

```java
void main() {
    IO.print("Introduce una frase: ");
    String text = IO.readln();

    StringBuilder result = new StringBuilder();

    for (int i = 0; i < text.length(); i++) {
        char current = text.charAt(i);

        if (current != ' ') {
            result.append(current);
        }
    }

    IO.println();
    IO.println("Resultado: " + result);
}
```

## Ejercicio 14. Eliminar las vocales

Recorremos la cadena y comprobamos si cada carácter es una vocal.

Si no lo es, lo añadimos al resultado.

```java
void main() {
    IO.print("Introduce una frase: ");
    String text = IO.readln();

    StringBuilder result = new StringBuilder();

    for (int i = 0; i < text.length(); i++) {
        char current = Character.toLowerCase(text.charAt(i));

        if ("aeiouáéíóúü".indexOf(current) == -1) {
            result.append(text.charAt(i));
        }
    }

    IO.println();
    IO.println("Resultado: " + result);
}
```

## Ejercicio 15. Contar palabras

Una palabra comienza cuando encontramos un carácter distinto de un espacio y anteriormente no estábamos dentro de una palabra.

Utilizamos una variable booleana para recordar si estamos dentro de una palabra.

```java
void main() {
    IO.print("Introduce una frase: ");
    String text = IO.readln();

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

    IO.println();
    IO.println("Número de palabras: " + words);
}
```

La variable `insideWord` permite detectar el comienzo de cada palabra sin necesidad de dividir la cadena en un array.

Por ejemplo, cuando encontramos varios espacios consecutivos, no incrementamos el contador varias veces.

## Ejercicio 16. Comprobar si dos palabras son anagramas

Dos palabras son anagramas si tienen las mismas letras y cada letra aparece el mismo número de veces.

Para comprobarlo, contamos cuántas veces aparece cada carácter de la primera palabra en ambas cadenas.

No necesitamos ordenar las cadenas ni utilizar arrays o colecciones.

```java
void main() {
    IO.print("Introduce la primera palabra: ");
    String first = IO.readln().toLowerCase();

    IO.print("Introduce la segunda palabra: ");
    String second = IO.readln().toLowerCase();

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

    IO.println();

    if (anagrams) {
        IO.println("Las palabras son anagramas.");
    } else {
        IO.println("Las palabras no son anagramas.");
    }
}
```

**¿Por qué funciona?**

- Primero comprobamos que ambas palabras tengan la misma longitud.
- Después, para cada carácter de la primera palabra, contamos sus apariciones en ambas.
- Si encontramos alguna diferencia, sabemos que no son anagramas.

Por ejemplo, `ROMA` y `AMOR` contienen exactamente las mismas letras.

## Ejercicio 17. Construir una tabla de multiplicar

Utilizamos `StringBuilder` para construir todo el texto de la tabla.

El método `append()` permite añadir tanto texto como números.

El método `append("\n")` añade un salto de línea.

```java
void main() {
    IO.print("Introduce un número: ");
    int number = Integer.parseInt(IO.readln());

    StringBuilder result = new StringBuilder();

    for (int i = 1; i <= 10; i++) {
        result.append(number)
                .append(" x ")
                .append(i)
                .append(" = ")
                .append(number * i)
                .append("\n");
    }

    IO.println();
    IO.println(result);
}
```

## Ejercicio 18. Comprobar paréntesis

Utilizamos un contador para controlar los paréntesis pendientes de cerrar.

- Cuando encontramos `(`, incrementamos el contador.
- Cuando encontramos `)`, lo decrementamos.
- Si el contador es negativo, significa que hemos encontrado un cierre sin una apertura previa.
- Al finalizar, el contador debe ser cero.

```java
void main() {
    IO.print("Introduce una expresión matemática: ");
    String expression = IO.readln();

    int balance = 0;
    boolean valid = true;

    for (int i = 0; i < expression.length(); i++) {
        char current = expression.charAt(i);

        if (current == '(') {
            balance++;
        } else if (current == ')') {
            balance--;
        }

        if (balance < 0) {
            valid = false;
            break;
        }
    }

    if (balance != 0) {
        valid = false;
    }

    IO.println();

    if (valid) {
        IO.println("Los paréntesis están equilibrados.");
    } else {
        IO.println("Los paréntesis no están equilibrados.");
    }
}
```

## Ejercicio 19. Eliminar caracteres repetidos consecutivos

Recorremos la cadena y añadimos un carácter al resultado únicamente cuando sea distinto del anterior.

Para la primera posición no existe un carácter anterior, por lo que debemos añadirla siempre.

```java
void main() {
    IO.print("Introduce un texto: ");
    String text = IO.readln();

    StringBuilder result = new StringBuilder();

    for (int i = 0; i < text.length(); i++) {
        char current = text.charAt(i);

        if (i == 0 || current != text.charAt(i - 1)) {
            result.append(current);
        }
    }

    IO.println();
    IO.println("Resultado: " + result);
}
```

Por ejemplo:

- `aaabbbccdaa` se transforma en `abcda`.
- `Hellooooo` se transforma en `Helo`.

**Observación:** solamente eliminamos repeticiones consecutivas. Si una letra aparece en otra posición posterior, se conserva.

## Ejercicio 20. Comprimir una cadena

Recorremos la cadena agrupando los caracteres consecutivos que sean iguales.

Cada vez que termina un grupo, añadimos al resultado el carácter y el número de repeticiones.

```java
void main() {
    IO.print("Introduce un texto: ");
    String text = IO.readln();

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

    IO.println();
    IO.println("Texto comprimido: " + result);
}
```

**Ejemplo de funcionamiento:**

Para la cadena `aaabbccccdaa`:

1. Encontramos tres letras `a`: añadimos `a3`.
2. Encontramos dos letras `b`: añadimos `b2`.
3. Encontramos cuatro letras `c`: añadimos `c4`.
4. Encontramos una letra `d`: añadimos `d1`.
5. Encontramos dos letras `a`: añadimos `a2`.

El resultado es `a3b2c4d1a2`.

Si la cadena está vacía, el bucle no se ejecuta y el resultado también queda vacío.

## Ejercicio 21. Descomprimir una cadena

Cada carácter va seguido de una cifra que indica cuántas veces debemos repetirlo.

Recorremos la cadena de dos en dos:

- El primer carácter es el que queremos repetir.
- El segundo carácter representa el número de repeticiones.

Convertimos la cifra a número mediante `Character.getNumericValue()`.

```java
void main() {
    IO.print("Introduce un texto comprimido: ");
    String text = IO.readln();

    StringBuilder result = new StringBuilder();

    for (int i = 0; i < text.length(); i += 2) {
        char current = text.charAt(i);
        int count = Character.getNumericValue(text.charAt(i + 1));

        for (int j = 0; j < count; j++) {
            result.append(current);
        }
    }

    IO.println();
    IO.println("Texto descomprimido: " + result);
}
```

**Ejemplo:**

La cadena `a3b2c4d1a2` se procesa de la siguiente manera:

- `a3`: añadimos tres letras `a`.
- `b2`: añadimos dos letras `b`.
- `c4`: añadimos cuatro letras `c`.
- `d1`: añadimos una letra `d`.
- `a2`: añadimos dos letras `a`.

El resultado es `aaabbccccdaa`.

Esta solución presupone que la cadena tiene un formato válido y que cada número está formado por una sola cifra, como indica el enunciado.

## Ejercicio 22. Generar un identificador

Extraemos las tres primeras letras de cada palabra mediante `substring()`.

Después concatenamos las partes y añadimos un número aleatorio de cuatro cifras.

Para generar ese número utilizamos `Math.random()`.

```java
void main() {
    IO.print("Introduce tu nombre: ");
    String name = IO.readln();

    IO.print("Introduce tu primer apellido: ");
    String firstSurname = IO.readln();

    IO.print("Introduce tu segundo apellido: ");
    String secondSurname = IO.readln();

    String identifier = name.substring(0, 3)
            + firstSurname.substring(0, 3)
            + secondSurname.substring(0, 3);

    int randomNumber = 1000 + (int) (Math.random() * 9000);

    identifier = identifier.toUpperCase() + randomNumber;

    IO.println();
    IO.println("Identificador: " + identifier);
}
```

**¿Por qué utilizamos esta expresión?**

```java
1000 + (int) (Math.random() * 9000)
```

`Math.random()` genera un número decimal mayor o igual que 0 y menor que 1.

Al multiplicarlo por 9000 y convertirlo a `int`, obtenemos un entero entre 0 y 8999.

Finalmente, sumamos 1000 y conseguimos un número entre 1000 y 9999, ambos incluidos.

## Ejercicio 23. Comparar dos cadenas

Utilizamos los métodos indicados en el enunciado:

- `equals()` para comparar las cadenas distinguiendo mayúsculas y minúsculas.
- `equalsIgnoreCase()` para comparar ignorando las mayúsculas y minúsculas.
- `compareTo()` para determinar el orden lexicográfico.
- `contains()` para comprobar si una cadena contiene a la otra.

```java
void main() {
    IO.print("Introduce el primer texto: ");
    String first = IO.readln();

    IO.print("Introduce el segundo texto: ");
    String second = IO.readln();

    boolean equal = first.equals(second);
    boolean equalIgnoringCase = first.equalsIgnoreCase(second);

    String firstInOrder;

    if (first.compareTo(second) <= 0) {
        firstInOrder = first;
    } else {
        firstInOrder = second;
    }

    boolean contains = first.contains(second) || second.contains(first);

    IO.println();
    IO.println("Iguales: " + equal);
    IO.println("Iguales ignorando mayúsculas: " + equalIgnoringCase);
    IO.println("Primero en orden lexicográfico: " + firstInOrder);
    IO.println("Una contiene a la otra: " + contains);
}
```

**Importante:** `compareTo()` no devuelve necesariamente `-1`, `0` o `1`. Devuelve un valor negativo, cero o positivo según el resultado de la comparación.

Cuando devuelve cero, las cadenas son iguales.

## Ejercicio 24. Generar una secuencia de caracteres

Recorremos la palabra y, para cada posición, añadimos el carácter tantas veces como indique su posición más uno.

Utilizamos un segundo bucle para repetir cada carácter.

```java
void main() {
    IO.print("Introduce una palabra: ");
    String word = IO.readln();

    StringBuilder result = new StringBuilder();

    for (int i = 0; i < word.length(); i++) {
        for (int j = 0; j <= i; j++) {
            result.append(word.charAt(i));
        }

        result.append("\n");
    }

    IO.println();
    IO.println("Resultado:");
    IO.println(result);
}
```

Para la palabra `JAVA`, el funcionamiento es:

- Posición 0: añadimos `J` una vez.
- Posición 1: añadimos `A` dos veces.
- Posición 2: añadimos `V` tres veces.
- Posición 3: añadimos `A` cuatro veces.

## Ejercicio 25. Construir un menú de texto

Utilizamos varias llamadas a `append()` para construir el menú.

Después solicitamos una opción y utilizamos una estructura `switch` para mostrar el mensaje correspondiente.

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
    menu.append("Selecciona una opción: ");

    IO.print(menu);

    int option = Integer.parseInt(IO.readln());

    switch (option) {
        case 1 -> IO.println("Has seleccionado Nueva partida.");
        case 2 -> IO.println("Has seleccionado Cargar partida.");
        case 3 -> IO.println("Has seleccionado Configuración.");
        case 4 -> IO.println("Hasta pronto.");
        default -> IO.println("La opción seleccionada no es válida.");
    }
}
```

---

# Resumen de los métodos utilizados

| Método | Utilidad |
|---|---|
| `length()` | Obtener la longitud de una cadena. |
| `isEmpty()` | Comprobar si una cadena está vacía. |
| `charAt(index)` | Obtener el carácter de una posición. |
| `indexOf()` | Buscar la primera aparición de un carácter o texto. |
| `lastIndexOf()` | Buscar la última aparición de un carácter o texto. |
| `substring()` | Extraer una parte de una cadena. |
| `toUpperCase()` | Convertir una cadena a mayúsculas. |
| `toLowerCase()` | Convertir una cadena a minúsculas. |
| `equals()` | Comparar dos cadenas distinguiendo mayúsculas. |
| `equalsIgnoreCase()` | Comparar dos cadenas sin distinguir mayúsculas. |
| `compareTo()` | Comparar dos cadenas lexicográficamente. |
| `contains()` | Comprobar si una cadena contiene otra. |
| `Character.isLetter()` | Comprobar si un carácter es una letra. |
| `Character.isUpperCase()` | Comprobar si un carácter es una mayúscula. |
| `Character.isLowerCase()` | Comprobar si un carácter es una minúscula. |
| `Character.isDigit()` | Comprobar si un carácter es un dígito. |
| `StringBuilder.append()` | Añadir contenido al final. |
| `StringBuilder.reverse()` | Invertir el contenido. |
| `StringBuilder.setCharAt()` | Modificar un carácter de una posición. |
| `StringBuilder.toString()` | Obtener una cadena `String` con el contenido. |