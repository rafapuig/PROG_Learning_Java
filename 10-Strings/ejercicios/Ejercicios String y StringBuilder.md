# Ejercicios: Cadenas de caracteres en Java

## Ejercicio 1. Longitud de un texto

Solicitar al usuario una cadena de caracteres y mostrar su longitud.

Ejemplo:

```text
Introduce un texto: Programación

Longitud: 12
```

## Ejercicio 2. Primera y última letra

Solicitar una palabra y mostrar su primera y última letra.

Si la palabra está vacía, mostrar un mensaje indicando que no se puede realizar la operación.

Ejemplo:

```text
Introduce una palabra: Java

Primer caracter: J
Ultimo caracter: a
```

## Ejercicio 3. Contar una letra

Solicitar una frase y una letra. Contar cuántas veces aparece esa letra en la frase, sin distinguir entre mayúsculas y minúsculas.

Ejemplo:

```text
Introduce una frase: Programar es interesante
Introduce un caracter: a

Ocurrencias: 3
```

## Ejercicio 4. Contar vocales y consonantes

Solicitar una frase y contar cuántas vocales y consonantes contiene.

No se deben contar los espacios, los números ni los signos de puntuación.

Ejemplo:

```text
Introduce una frase: Hola Java 26!

Vocales: 4
Consonantes: 4
```

## Ejercicio 5. Invertir una cadena

Solicitar una cadena y mostrarla en orden inverso.

Ejemplo:

```text
Introduce un texto: Programacion

Texto invertido: noicamargorP
```

Resolver el ejercicio de dos formas:

1. Recorriendo la cadena original desde el último carácter hasta el primero.
2. Utilizando un `StringBuilder` y su método `reverse()`.

## Ejercicio 6. Comprobar si contiene una palabra

Solicitar una frase y una palabra. Comprobar si la palabra aparece en la frase.

La comprobación debe ignorar las diferencias entre mayúsculas y minúsculas.

Ejemplo:

```text
Enter a sentence: I am learning Java programming
Enter a word: JAVA

The word appears in the sentence.
```

## Ejercicio 7. Sustituir caracteres

Solicitar una frase y dos caracteres: el carácter que se quiere sustituir y el nuevo carácter.

Mostrar la frase resultante después de sustituir todas las apariciones del primer carácter.

Ejemplo:

```text
Enter a sentence: banana
Character to replace: a
New character: o

Result: bonono
```

Resolverlo utilizando dos procedimientos:

1. Recorriendo la cadena y construyendo el resultado mediante concatenaciones de `String`.
2. Utilizando `StringBuilder` y `setCharAt()`.

## Ejercicio 8. Nombre completo

Solicitar el nombre y los apellidos de una persona.

Mostrar el nombre completo con el siguiente formato:

```text
SURNAME, NAME
```

Los apellidos deben aparecer en mayúsculas y el nombre en minúsculas.

Ejemplo:

```text
Enter your name: Alice
Enter your surname: Smith

SMITH, alice
```

## Ejercicio 9. Comprobar un palíndromo

Una palabra es un palíndromo si se lee igual de izquierda a derecha que de derecha a izquierda.

Por ejemplo:

- radar
- level
- reconocer
- salas

Solicitar una palabra y comprobar si es un palíndromo.

La comparación debe ignorar las diferencias entre mayúsculas y minúsculas.

Ejemplo:

```text
Enter a word: Radar

The word is a palindrome.
```

## Ejercicio 10. Analizar una frase

Solicitar una frase y mostrar la siguiente información:

- Su longitud.
- El número de espacios.
- El número de vocales.
- El número de veces que aparece la letra `e`.
- La primera posición en la que aparece la letra `a`.
- La última posición en la que aparece la letra `a`.

Las búsquedas deben ignorar las diferencias entre mayúsculas y minúsculas.

Si la letra `a` no aparece, se debe mostrar un mensaje indicándolo.

Ejemplo:

```text
Enter a sentence: Java programming

Length: 16
Spaces: 1
Vowels: 6
Occurrences of e: 0
First position of a: 1
Last position of a: 10
```

## Ejercicio 11. Validar una contraseña

Solicitar una contraseña y comprobar si cumple todas estas condiciones:

- Tiene al menos 8 caracteres.
- Contiene al menos una letra mayúscula.
- Contiene al menos una letra minúscula.
- Contiene al menos un número.

Mostrar si la contraseña es válida o no.

Ejemplo:

```text
Introduce una constraseña: Java2026

Contraseña valida
```

Para resolverlo, recorrer la cadena y utilizar variables booleanas que indiquen si se ha encontrado cada tipo de carácter.

## Ejercicio 12. Formatear un nombre

Solicitar un nombre completo formado por exactamente dos palabras separadas por un espacio.

Mostrarlo con la primera letra de cada palabra en mayúscula y el resto en minúsculas.

Ejemplo:

```text
Enter your full name: jOHN sMITH

John Smith
```

Para resolverlo:

1. Localizar el espacio mediante `indexOf()`.
2. Extraer cada palabra mediante `substring()`.
3. Transformar cada parte utilizando `toUpperCase()` y `toLowerCase()`.

## Ejercicio 13. Eliminar los espacios de una frase

Solicitar una frase y construir otra cadena que no contenga ningún espacio.

No se deben eliminar otros caracteres.

Ejemplo:

```text
Enter a sentence: Java is a programming language

Result: Javaisaprogramminglanguage
```

Resolverlo utilizando `StringBuilder`.

## Ejercicio 14. Eliminar las vocales

Solicitar una frase y construir otra cadena eliminando todas sus vocales.

Se deben eliminar tanto las vocales mayúsculas como las minúsculas.

Ejemplo:

```text
Enter a sentence: Programming in Java

Result: Prgrmmng n Jv
```

Utilizar `StringBuilder` para construir el resultado.

## Ejercicio 15. Contar palabras

Solicitar una frase y contar cuántas palabras contiene.

Se considerará que las palabras están separadas por uno o varios espacios. También se deben ignorar los espacios al principio y al final.

Ejemplo:

```text
Enter a sentence:    Java   is   interesting   

Number of words: 3
```

No se deben utilizar métodos que dividan automáticamente la cadena en un array de palabras.

Resolverlo recorriendo la cadena y detectando cuándo comienza una palabra.

## Ejercicio 16. Comprobar si dos palabras son anagramas

Dos palabras son anagramas cuando contienen exactamente las mismas letras, aunque estén en distinto orden.

Por ejemplo:

- ROMA y AMOR.
- LISTEN y SILENT.
- RIESGO y SORGEI.

Solicitar dos palabras y comprobar si son anagramas.

Para simplificar:

- Ignorar las diferencias entre mayúsculas y minúsculas.
- Suponer que las palabras no contienen espacios.
- Tener en cuenta que cada letra debe aparecer el mismo número de veces.

Ejemplo:

```text
Enter the first word: Listen
Enter the second word: Silent

The words are anagrams.
```

No se deben utilizar métodos de ordenación ni colecciones.

## Ejercicio 17. Construir una tabla de multiplicar

Solicitar un número entero y construir una cadena que contenga su tabla de multiplicar del 1 al 10.

Cada operación debe aparecer en una línea diferente.

Utilizar `StringBuilder` para construir el resultado y mostrarlo al finalizar.

Ejemplo:

```text
Enter a number: 5

5 x 1 = 5
5 x 2 = 10
5 x 3 = 15
5 x 4 = 20
5 x 5 = 25
5 x 6 = 30
5 x 7 = 35
5 x 8 = 40
5 x 9 = 45
5 x 10 = 50
```

## Ejercicio 18. Comprobar paréntesis

Solicitar una expresión matemática y comprobar si los paréntesis están correctamente equilibrados.

Una expresión está equilibrada si:

- Cada paréntesis de apertura tiene un paréntesis de cierre.
- Nunca aparece un paréntesis de cierre antes de su correspondiente apertura.
- Al finalizar, no quedan paréntesis de apertura pendientes.

Ejemplos:

```text
(3 + 5) * 2

Balanced
```

```text
((3 + 5) * 2)

Balanced
```

```text
(3 + 5)) * 2

Not balanced
```

```text
((3 + 5) * 2

Not balanced
```

Resolverlo recorriendo la cadena y utilizando un contador.

## Ejercicio 19. Eliminar caracteres repetidos consecutivos

Solicitar una cadena y construir otra eliminando los caracteres repetidos que aparecen consecutivamente.

Se conservará una única aparición de cada grupo de caracteres iguales.

Ejemplo:

```text
Enter a text: aaabbbccdaa

Result: abcda
```

Otro ejemplo:

```text
Enter a text: Hellooooo

Result: Helo
```

Utilizar `StringBuilder` para construir el resultado.

## Ejercicio 20. Comprimir una cadena

Diseñar un programa que comprima una cadena sustituyendo cada secuencia de caracteres iguales consecutivos por el carácter seguido del número de repeticiones.

Por ejemplo:

```text
Enter a text: aaabbccccdaa

Compressed text: a3b2c4d1a2
```

Otro ejemplo:

```text
Enter a text: aaabbb

Compressed text: a3b3
```

Si la cadena está vacía, el resultado también debe estar vacío.

Utilizar `StringBuilder` para construir la cadena comprimida.

## Ejercicio 21. Descomprimir una cadena

Diseñar un programa que realice la operación inversa del ejercicio anterior.

Se recibirá una cadena formada por caracteres seguidos de un número que indica cuántas veces debe repetirse cada carácter.

Ejemplo:

```text
Enter a compressed text: a3b2c4d1a2

Decompressed text: aaabbccccdaa
```

Utilizar `StringBuilder` para construir el resultado.

Para simplificar, se puede suponer que:

- Los caracteres originales no son números.
- Cada número de repeticiones está formado por una sola cifra.
- La cadena de entrada tiene un formato válido.

## Ejercicio 22. Generar un identificador

Solicitar al usuario su nombre y sus dos apellidos.

Generar un identificador formado por:

- Las tres primeras letras del nombre.
- Las tres primeras letras del primer apellido.
- Las tres primeras letras del segundo apellido.
- Un número aleatorio de cuatro cifras.

El identificador debe aparecer en mayúsculas.

Ejemplo:

```text
Enter your name: Alice
Enter your first surname: Smith
Enter your second surname: Johnson

Identifier: ALISMIJOH4827
```

Se puede suponer que cada palabra tiene al menos tres caracteres.

## Ejercicio 23. Comparar dos cadenas

Solicitar dos cadenas y mostrar:

- Si son iguales.
- Si son iguales ignorando mayúsculas y minúsculas.
- Cuál aparece primero en orden lexicográfico.
- Si una contiene a la otra.

Ejemplo:

```text
Enter the first text: Java
Enter the second text: java

Equal: false
Equal ignoring case: true
First in lexicographical order: Java
Contains: false
```

Utilizar `equals()`, `equalsIgnoreCase()`, `compareTo()` y `contains()`.

## Ejercicio 24. Generar una secuencia de caracteres

Solicitar una palabra y generar una nueva cadena en la que cada carácter aparezca tantas veces como su posición en la palabra, empezando por uno.

Ejemplo:

```text
Enter a word: JAVA

Result:
J
AA
VVV
AAAA
```

El resultado debe construirse utilizando `StringBuilder`.

La primera letra aparecerá una vez, la segunda dos veces, la tercera tres veces, etc.

## Ejercicio 25. Construir un menú de texto

Diseñar un programa que genere un menú de opciones utilizando `StringBuilder`.

El menú debe contener las siguientes opciones:

```text
========================
        MAIN MENU
========================
1. New game
2. Load game
3. Settings
4. Exit
========================
Select an option:
```

El programa debe construir el menú mediante varias llamadas a `append()` y mostrarlo al finalizar.

Después, debe solicitar una opción y mostrar un mensaje diferente según la opción seleccionada.

---

## Recomendaciones

- Utilizar `String` para almacenar y consultar textos.
- Utilizar `StringBuilder` cuando sea necesario construir o modificar cadenas mediante varias operaciones.
- Evitar crear métodos propios: los ejercicios están pensados para resolverse con los conocimientos adquiridos hasta ahora.
- Utilizar bucles para recorrer las cadenas cuando sea necesario.
- Comprobar los límites de las cadenas antes de acceder a sus posiciones.
- Tener en cuenta que las posiciones comienzan en cero.