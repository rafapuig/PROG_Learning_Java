# Ejercicios: Clases envoltorio (Wrapper Classes)

Los ejercicios están ordenados por dificultad creciente. Lee atentamente cada enunciado y realiza las actividades propuestas.

## 1. Identificar las clases envoltorio

Escribe el nombre de la clase envoltorio correspondiente a cada tipo primitivo:

1. `int`
2. `double`
3. `char`
4. `boolean`
5. `long`
6. `float`
7. `byte`
8. `short`

---

## 2. Reconocer la jerarquía de clases

Indica si las siguientes afirmaciones son verdaderas o falsas. Justifica las respuestas.

1. `Integer` hereda de `Number`.
2. `Double` hereda directamente de `Object`.
3. `Character` hereda de `Number`.
4. `Boolean` hereda de `Object`.
5. `Number` es una clase abstracta.
6. `Long` y `Integer` son clases hermanas dentro de la jerarquía de `Number`.

---

## 3. Consultar constantes de Integer

Escribe un programa que muestre:

- El valor entero mínimo representable por `int`.
- El valor entero máximo representable por `int`.
- El número de bits utilizados para representar un `int`.
- El número de bytes utilizados para representar un `int`.

---

## 4. Utilizar métodos estáticos de Character

Escribe un programa que solicite un carácter y determine:

- Si es una letra.
- Si es un dígito.
- Si es una letra mayúscula.
- Si es una letra minúscula.
- Si es un espacio en blanco.

---

## 5. Convertir cadenas a números

Escribe un programa que solicite dos números enteros y dos números decimales. Los valores se introducirán mediante el teclado y deberán convertirse a sus tipos numéricos correspondientes.

Después, muestra:

- La suma de los dos enteros.
- La suma de los dos decimales.

---

## 6. Diferenciar parseInt() y valueOf()

Observa el siguiente código:

```java
int first = Integer.parseInt("250");
Integer second = Integer.valueOf("250");
```

Responde:

1. ¿Qué tipo tiene `first`?
2. ¿Qué tipo tiene `second`?
3. ¿Qué diferencia existe entre ambos métodos?
4. ¿Se puede utilizar `second` directamente en una operación aritmética? Compruébalo mediante un pequeño programa.

---

## 7. Utilizar los métodos de Number

Escribe un programa que cree un objeto `Double` a partir del valor `125.75`.

Utiliza los métodos heredados de `Number` para obtener su valor como:

- `byte`
- `short`
- `int`
- `long`
- `float`
- `double`

---

## 8. Conversiones entre tipos numéricos

Escribe un programa que solicite un número decimal y muestre su conversión a `int`, `long` y `float`.

---

## 9. Autoboxing y unboxing

Analiza el siguiente código y determina qué valor muestra cada instrucción.

```java
int first = 25;

Integer second = first;

Integer third = 10;

int result = second + third;

IO.println(first);
IO.println(second);
IO.println(result);
```

Explica qué conversiones automáticas se producen y cómo se denominan.

---

## 10. Detectar autoboxing y unboxing

Indica qué conversiones automáticas se producen en cada instrucción. Si no se produce ninguna, indícalo también.

```java
int first = 10;
Integer second = first;
int third = second;
Double fourth = 12.5;
double fifth = fourth;
Number sixth = first;
```

---

## 11. Comparar objetos envoltorio

Analiza el siguiente código:

```java
Integer first = 100;
Integer second = 100;

IO.println(first == second);
IO.println(first.equals(second));
```

Responde:

1. ¿Qué resultado se obtiene en cada instrucción?
2. ¿Qué diferencia existe entre comparar dos referencias con `==` y comparar el contenido de los objetos con `equals()`?
3. ¿Por qué se obtiene ese resultado en este caso?

---

## 12. Comparar valores fuera de la caché

Analiza el siguiente código:

```java
Integer first = 1000;
Integer second = 1000;

IO.println(first == second);
IO.println(first.equals(second));
```

Responde:

1. ¿Qué resultado muestra la segunda instrucción?
2. ¿Qué resultado puede mostrar la primera?
3. ¿Por qué no debemos utilizar `==` para comparar el contenido de dos objetos `Integer`?
4. ¿Qué relación tiene este comportamiento con la caché de objetos `Integer`?

---

## 13. Trabajar con Boolean

Escribe un programa que solicite al usuario una respuesta afirmativa o negativa (`true` o `false`).

Convierte la entrada a un valor `boolean` utilizando `Boolean.parseBoolean()` y muestra el resultado.

---

## 14. El problema del unboxing de null

Analiza el siguiente programa:

```java
Integer number = null;

int result = number;

IO.println(result);
```

Responde:

1. ¿Qué sucede al ejecutarlo?
2. ¿En qué instrucción se produce el problema?
3. ¿Por qué se produce?
4. Modifica el programa para evitar la excepción, comprobando previamente si la referencia contiene `null`.

---

## 15. Programa integrador: análisis de números

Escribe un programa que solicite al usuario un número entero mediante el teclado.

El programa deberá:

1. Convertir la entrada a un objeto `Integer`.
2. Mostrar el valor máximo y mínimo que puede representar un `int`.
3. Indicar si el número es positivo, negativo o cero.
4. Indicar si es par o impar.
5. Mostrar el valor convertido a `double`.
6. Comprobar si el número coincide con el valor máximo de `int`.

---

# Preguntas de comprensión

## 1. Jerarquía de clases

¿Cuál de las siguientes afirmaciones es correcta?

a) `Integer` y `Character` heredan de `Number`.

b) `Number` hereda de `Integer`.

c) `Integer` y `Double` heredan de `Number`.

d) `Boolean` hereda de `Number`.

---

## 2. Métodos estáticos

¿Cuál de las siguientes instrucciones utiliza un método estático?

a) `number.intValue()`

b) `number.doubleValue()`

c) `Integer.parseInt("25")`

d) `number.equals(other)`

---

## 3. Autoboxing

¿Qué sucede al ejecutar la siguiente instrucción?

```java
Integer number = 50;
```

a) Se produce un error porque no se puede asignar un `int` a un `Integer`.

b) Java realiza automáticamente un autoboxing.

c) Java realiza automáticamente un unboxing.

d) Se crea una referencia `null`.

---

## 4. Comparación de objetos

¿Qué compara el operador `==` cuando se utiliza con dos referencias `Integer`?

a) Los valores numéricos.

b) El número de bits de cada objeto.

c) Las referencias, es decir, si apuntan al mismo objeto.

d) El tipo primitivo original.

---

## 5. Null y unboxing

¿Qué sucede al ejecutar el siguiente código?

```java
Integer number = null;
IO.println(number + 10);
```

a) Muestra `10`.

b) Muestra `null10`.

c) Se produce una `NullPointerException`.

d) Se produce un error de compilación.