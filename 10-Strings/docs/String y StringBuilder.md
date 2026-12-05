# Tema 10. Tratamiento de textos I: String y StringBuilder

## 1. Introducción

Hasta ahora hemos trabajado con datos de distintos tipos, como números, valores booleanos y arrays. Sin embargo, existe otro tipo de información que utilizamos constantemente en nuestros programas: el texto.

Los nombres de personas, las direcciones, los mensajes, las contraseñas o las descripciones son ejemplos de información que necesitamos almacenar y manipular.

En Java utilizamos principalmente dos herramientas para trabajar con texto:

- `String`: permite almacenar cadenas de caracteres inmutables.
- `StringBuilder`: permite construir y modificar secuencias de caracteres de forma eficiente.

En esta unidad aprenderemos a trabajar con ambas herramientas, consultar el contenido de una cadena, compararla, buscar información, extraer fragmentos y realizar transformaciones.

Aunque `String` y `StringBuilder` son clases de Java, podemos utilizarlos sin necesidad de conocer todavía los fundamentos de la programación orientada a objetos.

## 2. El tipo String

Para declarar una variable de tipo `String` utilizamos la palabra `String`, seguida del nombre de la variable.

```java
String name = "Alice";
String message = "Hello, world!";
String city = "Valencia";
```

Las cadenas literales se escriben entre comillas dobles.

También podemos declarar una cadena vacía:

```java
String text = "";
```

Una cadena vacía contiene cero caracteres.

### 2.1. El valor null

Una variable de tipo `String` puede contener el valor especial `null`, que indica que no contiene ninguna cadena.

```java
String name = null;
String surname = "Smith";
```

Es importante distinguir entre una cadena vacía y `null`:

```java
String first = "";
String second = null;
```

- `first` contiene una cadena válida de longitud cero.
- `second` no contiene ninguna cadena.

Intentar utilizar una operación sobre una variable que contiene `null` provoca un error.

## 3. Concatenación de cadenas

El operador `+` permite unir cadenas de caracteres. Esta operación se denomina concatenación.

```java
String firstName = "Alice";
String lastName = "Smith";

String fullName = firstName + " " + lastName;

IO.println(fullName);
```

Resultado:

```text
Alice Smith
```

También podemos concatenar cadenas con valores de otros tipos.

```java
int age = 25;

String message = "Tengo " + age + " años";

IO.println(message);
```

Resultado:

```text
Tengo 25 años
```

Cuando se utiliza `+` con una cadena, los demás valores se convierten automáticamente a texto.

Hay que tener cuidado con el orden de las operaciones:

```java
IO.println("Resultado: " + 5 + 3);
IO.println("Resultado: " + (5 + 3));
```

Resultado:

```text
Resultado: 53
Resultado: 8
```

En el primer caso, la concatenación se realiza de izquierda a derecha. Primero se concatena `"Resultado: "` con `5`, obteniendo una cadena. Después se concatena el `3`.

En el segundo caso, los paréntesis hacen que primero se realice la suma numérica.

## 4. Recorrer una cadena de caracteres

Una cadena puede entenderse como una secuencia ordenada de caracteres.

Esto permite relacionarla con los arrays que ya conocemos.

Recordemos cómo recorríamos un array de caracteres:

```java
char[] letters = {'H', 'o', 'l', 'a'};

for (int i = 0; i < letters.length; i++) {
    IO.println(letters[i]);
}
```

Con una cadena podemos hacer algo parecido:

```java
String text = "Hola";

for (int i = 0; i < text.length(); i++) {
    IO.println(text.charAt(i));
}
```

Resultado:

```text
H
o
l
a
```

Observa las diferencias:

| Arrays de caracteres | Cadenas (`String`) |
|---|---|
| `letters.length` | `text.length()` |
| `letters[i]` | `text.charAt(i)` |
| Se pueden modificar sus posiciones | No se pueden modificar sus caracteres directamente |

Una cadena no es un array de caracteres, aunque podemos recorrerla de una forma similar.

### 4.1. Longitud de una cadena: length()

El método `length()` devuelve el número de caracteres de una cadena.

```java
String text = "Programming";

int size = text.length();

IO.println(size);
```

Resultado:

```text
11
```

Una cadena vacía tiene longitud cero:

```java
String text = "";

IO.println(text.length());
```

Resultado:

```text
0
```

### 4.2. Comprobar si una cadena está vacía: isEmpty() e isBlank()

El método `isEmpty()` devuelve `true` si la cadena no contiene ningún carácter, es decir, si su longitud es cero.

```java
String text = "";

IO.println(text.isEmpty());
```

Resultado:

```text
true
```

El método `isBlank()` devuelve `true` si la cadena está vacía o contiene únicamente espacios en blanco.

```java
String first = "";
String second = "   ";
String third = "Hola";

IO.println(first.isBlank());
IO.println(second.isBlank());
IO.println(third.isBlank());
```

Resultado:

```text
true
true
false
```

Observa la diferencia:

- `isEmpty()` comprueba si la longitud es cero.
- `isBlank()` también considera vacías las cadenas que contienen únicamente espacios en blanco.

Ninguno de estos métodos puede utilizarse si la variable contiene `null`. Si existe esa posibilidad, debemos comprobarlo primero.

```java
String text = null;

if (text != null && text.isEmpty()) {
    IO.println("La cadena está vacía");
}
```

### 4.3. Obtener un carácter: charAt()

El método `charAt()` permite obtener el carácter situado en una posición determinada.

```java
String text = "Programming";

char first = text.charAt(0);
char last = text.charAt(text.length() - 1);

IO.println(first);
IO.println(last);
```

Resultado:

```text
P
g
```

Como sucede con los arrays, las posiciones comienzan en cero.

Si intentamos acceder a una posición que no existe, se producirá un error.

```java
String text = "Hola";

IO.println(text.charAt(4)); // Error
```

Las posiciones válidas van desde `0` hasta `text.length() - 1`.

### 4.4. Recorrer una cadena con un bucle

Podemos utilizar un bucle para procesar cada uno de los caracteres de una cadena.

Por ejemplo, mostrar todos sus caracteres:

```java
String text = "Java";

for (int i = 0; i < text.length(); i++) {
    IO.println(text.charAt(i));
}
```

También podemos contar cuántas veces aparece una determinada letra:

```java
String text = "programming";
int count = 0;

for (int i = 0; i < text.length(); i++) {
    if (text.charAt(i) == 'm') {
        count++;
    }
}

IO.println("Número de m: " + count);
```

Resultado:

```text
Número de m: 2
```

## 5. Comparación de cadenas

Para comparar números podemos utilizar operadores como `==`, `!=`, `<` o `>`.

Sin embargo, para comparar el contenido de dos cadenas debemos utilizar operaciones específicas.

### 5.1. Comparar el contenido: equals()

El método `equals()` permite comprobar si dos cadenas contienen exactamente los mismos caracteres.

```java
String first = "Java";
String second = "Java";

if (first.equals(second)) {
    IO.println("Las cadenas son iguales");
}
```

El resultado será:

```text
Las cadenas son iguales
```

La comparación distingue entre mayúsculas y minúsculas:

```java
String first = "Java";
String second = "JAVA";

IO.println(first.equals(second));
```

Resultado:

```text
false
```

### 5.2. Comparar ignorando mayúsculas: equalsIgnoreCase()

El método `equalsIgnoreCase()` compara dos cadenas sin tener en cuenta las diferencias entre mayúsculas y minúsculas.

```java
String first = "Java";
String second = "JAVA";

IO.println(first.equalsIgnoreCase(second));
```

Resultado:

```text
true
```

### 5.3. ¿Por qué no debemos utilizar ==?

En Java, el operador `==` no compara el contenido de las cadenas, sino si ambas variables hacen referencia al mismo objeto.

Por eso, debemos utilizar `equals()` cuando queremos comparar textos.

```java
String first = new String("Java");
String second = new String("Java");

IO.println(first == second);
IO.println(first.equals(second));
```

Resultado:

```text
false
true
```

Aunque las dos cadenas contienen el mismo texto, son objetos diferentes.

**Regla importante:** para comparar el contenido de dos cadenas utilizaremos `equals()`, no `==`.

### 5.4. Comparación lexicográfica: compareTo()

El método `compareTo()` permite comparar dos cadenas siguiendo un orden lexicográfico.

Devuelve:

- Un número negativo si la primera cadena precede a la segunda.
- Cero si ambas cadenas son iguales.
- Un número positivo si la primera cadena va después de la segunda.

```java
String first = "Apple";
String second = "Banana";

IO.println(first.compareTo(second));
IO.println(second.compareTo(first));
IO.println(first.compareTo("Apple"));
```

Resultado:

```text
-1
1
0
```

Los valores concretos negativos o positivos no tienen por qué ser siempre `-1` o `1`. Lo importante es el signo del resultado.

Esta operación distingue entre mayúsculas y minúsculas.

También existe `compareToIgnoreCase()`, que realiza la misma comparación sin distinguir entre mayúsculas y minúsculas.

```java
String first = "Java";
String second = "JAVA";

IO.println(first.compareToIgnoreCase(second));
```

Resultado:

```text
0
```

### 5.5. Comparar con otras secuencias de caracteres: contentEquals()

El método `contentEquals()` permite comprobar si una cadena contiene los mismos caracteres que otra secuencia de caracteres.

Por ejemplo, podemos comparar un `String` con un `StringBuilder`:

```java
String text = "Java";
StringBuilder builder = new StringBuilder("Java");

IO.println(text.contentEquals(builder));
```

Resultado:

```text
true
```

## 6. Buscar información en una cadena

Java proporciona diferentes operaciones para buscar caracteres o fragmentos de texto.

### 6.1. Comprobar si contiene un texto: contains()

El método `contains()` devuelve `true` si una cadena contiene el fragmento indicado.

```java
String text = "Learning Java programming";

IO.println(text.contains("Java"));
IO.println(text.contains("Python"));
```

Resultado:

```text
true
false
```

La búsqueda distingue entre mayúsculas y minúsculas.

### 6.2. Buscar la posición de un texto: indexOf()

El método `indexOf()` devuelve la posición de la primera aparición de un carácter o fragmento de texto.

```java
String text = "Learning Java";

IO.println(text.indexOf('a'));
IO.println(text.indexOf("Java"));
IO.println(text.indexOf("Python"));
```

Resultado:

```text
2
10
-1
```

Si el elemento buscado no aparece, devuelve `-1`.

También podemos indicar desde qué posición queremos comenzar la búsqueda:

```java
String text = "banana";

IO.println(text.indexOf('a'));
IO.println(text.indexOf('a', 2));
```

Resultado:

```text
1
3
```

### 6.3. Buscar la última aparición: lastIndexOf()

El método `lastIndexOf()` devuelve la posición de la última aparición de un carácter o fragmento de texto.

```java
String text = "banana";

IO.println(text.lastIndexOf('a'));
IO.println(text.lastIndexOf("na"));
```

Resultado:

```text
5
4
```

También podemos indicar una posición desde la que comenzar la búsqueda hacia atrás.

```java
String text = "banana";

IO.println(text.lastIndexOf('a', 3));
```

Resultado:

```text
3
```

Si el elemento buscado no aparece, devuelve `-1`, igual que `indexOf()`.

### 6.4. Comprobar el principio y el final: startsWith() y endsWith()

El método `startsWith()` comprueba si una cadena comienza por un determinado texto.

El método `endsWith()` comprueba si termina por un determinado texto.

```java
String fileName = "document.pdf";

IO.println(fileName.startsWith("doc"));
IO.println(fileName.endsWith(".pdf"));
```

Resultado:

```text
true
true
```

Estas operaciones resultan útiles, por ejemplo, para comprobar extensiones de archivos o prefijos de identificadores.

## 7. Extraer partes de una cadena

### 7.1. Extraer una parte: substring()

El método `substring()` permite obtener una parte de una cadena.

Tiene dos variantes:

- `substring(beginIndex)`: obtiene la cadena desde la posición indicada hasta el final.
- `substring(beginIndex, endIndex)`: obtiene los caracteres desde `beginIndex` hasta `endIndex`, sin incluir esta última posición.

Ejemplo:

```java
String text = "Programming";

IO.println(text.substring(3));
IO.println(text.substring(0, 4));
```

Resultado:

```text
gramming
Prog
```

Recuerda que la posición final no se incluye.

Podemos utilizarlo para extraer partes de una información:

```java
String email = "alice@example.com";

int position = email.indexOf('@');

String user = email.substring(0, position);
String domain = email.substring(position + 1);

IO.println("Usuario: " + user);
IO.println("Dominio: " + domain);
```

Resultado:

```text
Usuario: alice
Dominio: example.com
```

Hay que asegurarse de que las posiciones utilizadas sean válidas. De lo contrario, se producirá un error.

### 7.2. Obtener una secuencia de caracteres: subSequence()

El método `subSequence()` permite obtener una parte de una cadena, de forma similar a `substring()`.

Recibe una posición inicial y otra final, que no se incluye.

```java
String text = "Programming";

CharSequence part = text.subSequence(0, 4);

IO.println(part);
```

Resultado:

```text
Prog
```

Para los usos habituales, `substring()` y `subSequence()` permiten obtener el mismo fragmento de texto.

## 8. Transformar cadenas

Java proporciona diferentes operaciones para transformar el contenido de una cadena.

### 8.1. Convertir a mayúsculas: toUpperCase()

Devuelve una nueva cadena con todos los caracteres convertidos a mayúsculas.

```java
String text = "Hello Java";

String result = text.toUpperCase();

IO.println(result);
```

Resultado:

```text
HELLO JAVA
```

### 8.2. Convertir a minúsculas: toLowerCase()

Devuelve una nueva cadena con todos los caracteres convertidos a minúsculas.

```java
String text = "HELLO JAVA";

String result = text.toLowerCase();

IO.println(result);
```

Resultado:

```text
hello java
```

### 8.3. Eliminar espacios exteriores: trim() y strip()

Los métodos `trim()` y `strip()` eliminan los espacios en blanco situados al principio y al final de una cadena.

```java
String text = "   Hello Java   ";

IO.println(text.trim());
IO.println(text.strip());
```

Ambos métodos eliminan los espacios exteriores habituales.

`strip()` ofrece un tratamiento más completo de los espacios en blanco Unicode.

Ninguno de los dos elimina los espacios que aparecen entre palabras.

También disponemos de dos variantes para eliminar los espacios de un solo extremo:

- `stripLeading()`: elimina los espacios en blanco del principio.
- `stripTrailing()`: elimina los espacios en blanco del final.

```java
String text = "   Hello Java   ";

IO.println(text.stripLeading());
IO.println(text.stripTrailing());
```

Resultado:

```text
Hello Java   
   Hello Java
```

### 8.4. Sustituir caracteres o fragmentos: replace()

El método `replace()` permite sustituir todas las apariciones de un carácter o fragmento de texto.

```java
String text = "I like Python";

String result = text.replace("Python", "Java");

IO.println(result);
```

Resultado:

```text
I like Java
```

También podemos sustituir caracteres:

```java
String text = "banana";

String result = text.replace('a', 'o');

IO.println(result);
```

Resultado:

```text
bonono
```

### 8.5. Repetir una cadena: repeat()

El método `repeat()` devuelve una nueva cadena que contiene el texto original repetido el número de veces indicado.

```java
String text = "Hola ";

String result = text.repeat(3);

IO.println(result);
```

Resultado:

```text
Hola Hola Hola 
```

Si indicamos cero, devuelve una cadena vacía.

## 9. Otras operaciones con String

### 9.1. Concatenar cadenas: concat()

El método `concat()` permite unir una cadena con otra.

```java
String first = "Hola";
String second = " mundo";

String result = first.concat(second);

IO.println(result);
```

Resultado:

```text
Hola mundo
```

Su resultado es equivalente a utilizar el operador `+`:

```java
String result = first + second;
```

Como ocurre con las demás operaciones de `String`, `concat()` no modifica la cadena original.

### 9.2. Unir varias cadenas: String.join()

El método `String.join()` permite unir varias cadenas utilizando un separador.

```java
String result = String.join(" - ", "Java", "Kotlin", "Python");

IO.println(result);
```

Resultado:

```text
Java - Kotlin - Python
```

También podemos utilizarlo con un array de cadenas:

```java
String[] languages = {"Java", "Kotlin", "Python"};

String result = String.join(", ", languages);

IO.println(result);
```

Resultado:

```text
Java, Kotlin, Python
```

### 9.3. Convertir una cadena en un array de caracteres: toCharArray()

El método `toCharArray()` devuelve un array de caracteres con el contenido de la cadena.

```java
String text = "Hola";

char[] letters = text.toCharArray();

for (int i = 0; i < letters.length; i++) {
    IO.println(letters[i]);
}
```

Resultado:

```text
H
o
l
a
```

A diferencia de la cadena original, podemos modificar las posiciones del array:

```java
String text = "Hola";

char[] letters = text.toCharArray();

letters[0] = 'h';

IO.println(letters);
```

Resultado:

```text
hola
```

La cadena original no cambia.

### 9.4. Obtener los bytes de una cadena: getBytes()

El método `getBytes()` permite obtener un array de bytes que representa el contenido de una cadena utilizando una codificación determinada.

Por ejemplo, podemos utilizar UTF-8:

```java
import java.nio.charset.StandardCharsets;

String text = "Hola";

byte[] data = text.getBytes(StandardCharsets.UTF_8);

IO.println(data.length);
```

Resultado:

```text
4
```

Este método resulta útil cuando necesitamos trabajar con el contenido textual en forma de bytes, por ejemplo, al leer o escribir datos.

## 10. Inmutabilidad de String

Una característica muy importante de `String` es que sus cadenas son inmutables.

Esto significa que no podemos modificar directamente los caracteres de una cadena una vez creada.

Recordemos que sí podíamos modificar las posiciones de un array:

```java
char[] letters = {'H', 'o', 'l', 'a'};

letters[0] = 'h';

IO.println(letters);
```

Sin embargo, no podemos hacer lo mismo con una cadena:

```java
String text = "Hola";

// No es posible:
// text[0] = 'h';
```

Las operaciones que aparentemente modifican una cadena realmente devuelven una nueva cadena.

Por ejemplo:

```java
String text = "Hola";

text.toUpperCase();

IO.println(text);
```

Resultado:

```text
Hola
```

La cadena original no ha cambiado.

Para conservar el resultado de la transformación debemos asignarlo:

```java
String text = "Hola";

text = text.toUpperCase();

IO.println(text);
```

Resultado:

```text
HOLA
```

También podríamos guardarlo en otra variable:

```java
String original = "Hola";
String modified = original.toUpperCase();

IO.println(original);
IO.println(modified);
```

Resultado:

```text
Hola
HOLA
```

**Recuerda:** las operaciones de `String` no modifican la cadena original. Devuelven otra cadena con el resultado.

## 11. StringBuilder

Hasta ahora hemos utilizado `String`, que resulta muy cómodo para almacenar y manipular texto.

Sin embargo, su inmutabilidad puede ser poco eficiente cuando necesitamos construir una cadena mediante muchas modificaciones sucesivas.

Imaginemos que queremos construir una frase añadiendo palabras una detrás de otra:

```java
String text = "";

text = text + "Hello ";
text = text + "Java ";
text = text + "programming";
```

Cada operación de concatenación produce una nueva cadena. La variable `text` pasa a referenciar el resultado, pero las cadenas anteriores no se modifican.

Cuando realizamos muchas operaciones de este tipo, podemos generar numerosos objetos temporales.

Para estos casos Java proporciona `StringBuilder`.

### 11.1. Crear un StringBuilder

Podemos crear un `StringBuilder` indicando su contenido inicial:

```java
StringBuilder text = new StringBuilder("Hello");
```

También podemos crear uno vacío:

```java
StringBuilder text = new StringBuilder();
```

A diferencia de `String`, un `StringBuilder` permite modificar su contenido.

### 11.2. Añadir contenido: append()

El método `append()` añade contenido al final de la secuencia.

```java
StringBuilder text = new StringBuilder();

text.append("Hello ");
text.append("Java ");
text.append("programming");

IO.println(text);
```

Resultado:

```text
Hello Java programming
```

Podemos añadir diferentes tipos de datos:

```java
StringBuilder message = new StringBuilder();

message.append("Edad: ");
message.append(25);
message.append(", activo: ");
message.append(true);

IO.println(message);
```

Resultado:

```text
Edad: 25, activo: true
```

Observa que `append()` modifica el mismo `StringBuilder`, en lugar de devolver una nueva cadena independiente.

### 11.3. Insertar contenido: insert()

El método `insert()` permite introducir contenido en una posición determinada.

```java
StringBuilder text = new StringBuilder("Hello World");

text.insert(6, "Java ");

IO.println(text);
```

Resultado:

```text
Hello Java World
```

El contenido que estaba a partir de esa posición se desplaza para dejar espacio al nuevo texto.

### 11.4. Eliminar contenido: delete() y deleteCharAt()

El método `delete()` elimina un fragmento comprendido entre dos posiciones. La posición final no se incluye.

```java
StringBuilder text = new StringBuilder("Hello Java World");

text.delete(5, 10);

IO.println(text);
```

Resultado:

```text
Hello World
```

El método `deleteCharAt()` elimina el carácter situado en una posición concreta.

```java
StringBuilder text = new StringBuilder("Hello");

text.deleteCharAt(1);

IO.println(text);
```

Resultado:

```text
Hllo
```

### 11.5. Reemplazar contenido: replace()

El método `replace()` sustituye el contenido comprendido entre dos posiciones por otro texto.

```java
StringBuilder text = new StringBuilder("Hello Java");

text.replace(6, 10, "World");

IO.println(text);
```

Resultado:

```text
Hello World
```

### 11.6. Modificar un carácter: setCharAt()

El método `setCharAt()` permite modificar directamente el carácter situado en una posición.

```java
StringBuilder text = new StringBuilder("Hello");

text.setCharAt(0, 'h');

IO.println(text);
```

Resultado:

```text
hello
```

Esta operación es especialmente interesante porque, a diferencia de `String`, podemos modificar una posición concreta.

### 11.7. Obtener un carácter y consultar la longitud

Al igual que `String`, `StringBuilder` dispone de los métodos `charAt()` y `length()`.

```java
StringBuilder text = new StringBuilder("Java");

IO.println(text.length());
IO.println(text.charAt(0));
```

Resultado:

```text
4
J
```

También dispone del método `isEmpty()`, que devuelve `true` si su longitud es cero.

```java
StringBuilder text = new StringBuilder();

IO.println(text.isEmpty());

text.append("Java");

IO.println(text.isEmpty());
```

Resultado:

```text
true
false
```

También podemos modificar su longitud mediante `setLength()`.

Si reducimos la longitud, se eliminan los caracteres sobrantes. Si la aumentamos, se añaden caracteres nulos (`'\u0000'`).

```java
StringBuilder text = new StringBuilder("Programming");

text.setLength(4);

IO.println(text);
```

Resultado:

```text
Prog
```

### 11.8. Consultar y modificar la capacidad

Además de la longitud, `StringBuilder` dispone de una capacidad interna.

La longitud (`length()`) indica cuántos caracteres contiene actualmente.

La capacidad (`capacity()`) indica cuánto espacio tiene reservado para almacenar caracteres antes de necesitar ampliar ese espacio.

```java
StringBuilder text = new StringBuilder();

IO.println(text.length());
IO.println(text.capacity());
```

Resultado:

```text
0
16
```

Cuando se crea un `StringBuilder` vacío, su capacidad inicial es normalmente 16 caracteres.

Si indicamos un texto inicial, la capacidad se adapta para poder almacenarlo.

```java
StringBuilder text = new StringBuilder("Hola");

IO.println(text.length());
IO.println(text.capacity());
```

Resultado:

```text
4
20
```

Podemos solicitar una capacidad mínima mediante `ensureCapacity()`:

```java
StringBuilder text = new StringBuilder();

text.ensureCapacity(100);

IO.println(text.capacity());
```

La capacidad será como mínimo de 100 caracteres.

También podemos ajustar la capacidad para que se aproxime a la longitud actual mediante `trimToSize()`:

```java
StringBuilder text = new StringBuilder("Hola mundo");

text.trimToSize();

IO.println(text.length());
IO.println(text.capacity());
```

Estos métodos permiten controlar el espacio reservado cuando construimos cadenas de gran tamaño.

### 11.9. Buscar contenido: indexOf() y lastIndexOf()

Al igual que `String`, `StringBuilder` dispone de métodos para buscar caracteres y fragmentos de texto.

`indexOf()` devuelve la posición de la primera aparición.

`lastIndexOf()` devuelve la posición de la última aparición.

```java
StringBuilder text = new StringBuilder("banana");

IO.println(text.indexOf("na"));
IO.println(text.lastIndexOf("na"));
```

Resultado:

```text
2
4
```

Si el texto buscado no aparece, ambos métodos devuelven `-1`.

También podemos indicar una posición desde la que comenzar la búsqueda.

### 11.10. Extraer una parte: substring() y subSequence()

`StringBuilder` también dispone de `substring()`, que permite obtener una parte de su contenido.

```java
StringBuilder text = new StringBuilder("Programming");

String part = text.substring(0, 4);

IO.println(part);
```

Resultado:

```text
Prog
```

La posición final no se incluye.

También dispone de `subSequence()`, que funciona de forma similar:

```java
StringBuilder text = new StringBuilder("Programming");

CharSequence part = text.subSequence(0, 4);

IO.println(part);
```

Resultado:

```text
Prog
```

Estos métodos devuelven el fragmento solicitado, pero no modifican el contenido del `StringBuilder` original.

### 11.11. Invertir una secuencia: reverse()

El método `reverse()` invierte el orden de los caracteres.

```java
StringBuilder text = new StringBuilder("Java");

text.reverse();

IO.println(text);
```

Resultado:

```text
avaJ
```

Esta operación modifica el propio `StringBuilder`.

### 11.12. Convertir StringBuilder en String: toString()

Cuando hemos terminado de construir o modificar un texto, podemos obtener una cadena `String` mediante `toString()`.

```java
StringBuilder builder = new StringBuilder();

builder.append("Hello ");
builder.append("Java");

String text = builder.toString();

IO.println(text);
```

Resultado:

```text
Hello Java
```

El resultado es una cadena `String` independiente del `StringBuilder`.

## 12. Diferencias entre String y StringBuilder

Ambos permiten trabajar con texto, pero su comportamiento es diferente.

| Característica | String | StringBuilder |
|---|---|---|
| Contenido modificable | No | Sí |
| Añadir texto | Devuelve otra cadena | Modifica el contenido |
| Modificar un carácter | No directamente | `setCharAt()` |
| Eliminar caracteres | No directamente | `delete()` |
| Invertir el contenido | No directamente | `reverse()` |
| Consultar longitud | `length()` | `length()` |
| Comprobar si está vacío | `isEmpty()` | `isEmpty()` |
| Obtener un carácter | `charAt()` | `charAt()` |
| Buscar texto | `indexOf()`, `lastIndexOf()` | `indexOf()`, `lastIndexOf()` |
| Extraer fragmentos | `substring()` | `substring()` |

### 12.1. ¿Cuándo utilizar cada uno?

Utilizaremos `String` cuando necesitemos almacenar y consultar textos, realizar comparaciones, buscar fragmentos o efectuar transformaciones puntuales.

Utilizaremos `StringBuilder` cuando necesitemos construir o modificar una cadena mediante numerosas operaciones sucesivas.

Por ejemplo, para construir un mensaje mediante un bucle:

```java
StringBuilder result = new StringBuilder();

for (int i = 1; i <= 5; i++) {
    result.append(i);
    result.append(" ");
}

IO.println(result);
```

Resultado:

```text
1 2 3 4 5
```

Si realizáramos esta operación utilizando repetidamente la concatenación de `String`, se crearían cadenas intermedias.

**Importante:** no significa que debamos utilizar siempre `StringBuilder`. Para operaciones sencillas, `String` suele ser la opción más clara y cómoda.

## 13. Conversión entre cadenas y números

En muchas ocasiones necesitamos convertir una cadena en un número o un número en una cadena.

### 13.1. Convertir un número en una cadena: String.valueOf()

El método `String.valueOf()` permite obtener la representación textual de un valor.

```java
int age = 25;
double price = 19.95;

String ageText = String.valueOf(age);
String priceText = String.valueOf(price);

IO.println(ageText);
IO.println(priceText);
```

También podemos realizar esta conversión mediante concatenación:

```java
int age = 25;

String text = "" + age;
```

Sin embargo, `String.valueOf()` expresa mejor la intención de convertir un valor en texto.

### 13.2. Convertir una cadena en un entero: Integer.parseInt()

El método `Integer.parseInt()` permite convertir una cadena que contiene un número entero en un valor de tipo `int`.

```java
String text = "125";

int number = Integer.parseInt(text);

IO.println(number + 10);
```

Resultado:

```text
135
```

La cadena debe contener un número entero válido. Si no es así, se producirá un error.

### 13.3. Convertir una cadena en un número decimal: Double.parseDouble()

El método `Double.parseDouble()` convierte una cadena en un valor de tipo `double`.

```java
String text = "19.95";

double price = Double.parseDouble(text);

IO.println(price * 2);
```

Resultado:

```text
39.9
```

En Java, la representación textual de los números decimales utiliza el punto como separador decimal.

### 13.4. Otras conversiones

Existen métodos equivalentes para otros tipos numéricos:

| Tipo de destino | Conversión |
|---|---|
| `int` | `Integer.parseInt(text)` |
| `long` | `Long.parseLong(text)` |
| `double` | `Double.parseDouble(text)` |
| `float` | `Float.parseFloat(text)` |
| `boolean` | `Boolean.parseBoolean(text)` |

En el caso de `Boolean.parseBoolean()`, únicamente la cadena `"true"` (sin distinguir mayúsculas y minúsculas) se convierte en `true`. Cualquier otro texto produce `false`.

## 14. Resumen de operaciones

### String

| Operación | Descripción |
|---|---|
| `length()` | Devuelve la longitud de la cadena |
| `isEmpty()` | Comprueba si la cadena está vacía |
| `isBlank()` | Comprueba si está vacía o contiene solo espacios en blanco |
| `charAt(index)` | Obtiene el carácter de una posición |
| `equals(text)` | Compara el contenido de dos cadenas |
| `equalsIgnoreCase(text)` | Compara ignorando mayúsculas y minúsculas |
| `compareTo(text)` | Compara lexicográficamente |
| `compareToIgnoreCase(text)` | Compara lexicográficamente sin distinguir mayúsculas |
| `contentEquals(text)` | Compara el contenido con otra secuencia de caracteres |
| `contains(text)` | Comprueba si contiene un fragmento |
| `indexOf(text)` | Busca la primera aparición de un fragmento |
| `lastIndexOf(text)` | Busca la última aparición de un fragmento |
| `startsWith(text)` | Comprueba cómo comienza una cadena |
| `endsWith(text)` | Comprueba cómo termina una cadena |
| `substring(begin)` | Extrae una parte desde una posición |
| `substring(begin, end)` | Extrae una parte entre dos posiciones |
| `subSequence(begin, end)` | Obtiene una secuencia de caracteres |
| `toUpperCase()` | Convierte a mayúsculas |
| `toLowerCase()` | Convierte a minúsculas |
| `trim()` | Elimina espacios exteriores habituales |
| `strip()` | Elimina espacios en blanco exteriores |
| `stripLeading()` | Elimina espacios en blanco iniciales |
| `stripTrailing()` | Elimina espacios en blanco finales |
| `replace(old, new)` | Sustituye caracteres o fragmentos |
| `repeat(count)` | Repite una cadena |
| `concat(text)` | Concatena otra cadena |
| `String.join(separator, ...)` | Une varias cadenas con un separador |
| `toCharArray()` | Convierte la cadena en un array de caracteres |
| `getBytes(charset)` | Obtiene los bytes de la cadena |
| `String.valueOf(value)` | Convierte un valor en una cadena |

### StringBuilder

| Operación | Descripción |
|---|---|
| `append(value)` | Añade contenido al final |
| `insert(index, value)` | Inserta contenido en una posición |
| `delete(start, end)` | Elimina un fragmento |
| `deleteCharAt(index)` | Elimina un carácter |
| `replace(start, end, text)` | Sustituye un fragmento |
| `setCharAt(index, char)` | Modifica un carácter |
| `length()` | Devuelve la longitud |
| `isEmpty()` | Comprueba si está vacío |
| `capacity()` | Devuelve la capacidad reservada |
| `ensureCapacity(minimum)` | Solicita una capacidad mínima |
| `trimToSize()` | Ajusta la capacidad a la longitud actual |
| `charAt(index)` | Obtiene un carácter |
| `setLength(length)` | Modifica la longitud |
| `indexOf(text)` | Busca la primera aparición |
| `lastIndexOf(text)` | Busca la última aparición |
| `substring(begin, end)` | Extrae una parte del contenido |
| `subSequence(begin, end)` | Obtiene una secuencia de caracteres |
| `reverse()` | Invierte el contenido |
| `toString()` | Obtiene una cadena `String` |

## 15. Ejemplos completos

### Ejemplo 1. Contar vocales

Solicitar una cadena y contar cuántas vocales contiene.

```java
String text = IO.readln("Introduce un texto: ");

int count = 0;

for (int i = 0; i < text.length(); i++) {
    char letter = Character.toLowerCase(text.charAt(i));

    if (letter == 'a' || letter == 'e' ||
        letter == 'i' || letter == 'o' ||
        letter == 'u') {

        count++;
    }
}

IO.println("Número de vocales: " + count);
```

### Ejemplo 2. Comprobar si una palabra es un palíndromo

Una palabra es un palíndromo si se lee igual de izquierda a derecha que de derecha a izquierda.

Por ejemplo: `radar`, `level` o `reconocer`.

```java
String word = IO.readln("Introduce una palabra: ");

boolean palindrome = true;

for (int i = 0; i < word.length() / 2; i++) {
    if (word.charAt(i) != word.charAt(word.length() - 1 - i)) {
        palindrome = false;
        break;
    }
}

if (palindrome) {
    IO.println("Es un palíndromo");
} else {
    IO.println("No es un palíndromo");
}
```

### Ejemplo 3. Analizar una dirección de correo electrónico

Solicitar una dirección de correo electrónico y mostrar el nombre de usuario y el dominio.

```java
String email = IO.readln("Introduce una dirección de correo: ");

int position = email.indexOf('@');

if (position > 0 && position < email.length() - 1) {
    String user = email.substring(0, position);
    String domain = email.substring(position + 1);

    IO.println("Usuario: " + user);
    IO.println("Dominio: " + domain);
} else {
    IO.println("Dirección de correo no válida");
}
```

### Ejemplo 4. Construir una cadena con StringBuilder

Construir una cadena que contenga los números del 1 al 10 separados por comas.

```java
StringBuilder result = new StringBuilder();

for (int i = 1; i <= 10; i++) {
    if (i > 1) {
        result.append(", ");
    }

    result.append(i);
}

IO.println(result);
```

Resultado:

```text
1, 2, 3, 4, 5, 6, 7, 8, 9, 10
```

## 16. Ideas fundamentales

- `String` permite almacenar y manipular cadenas de caracteres.
- Una cadena es una secuencia ordenada de caracteres.
- Una cadena vacía (`""`) no es lo mismo que una cadena nula (`null`).
- Podemos recorrer una cadena utilizando un bucle y `charAt()`.
- Las posiciones de los caracteres comienzan en cero.
- `isEmpty()` comprueba si una cadena tiene longitud cero.
- `isBlank()` también considera vacías las cadenas que contienen únicamente espacios en blanco.
- Para comparar el contenido de dos cadenas utilizamos `equals()`.
- Las cadenas `String` son inmutables: sus operaciones devuelven nuevas cadenas.
- Podemos buscar, extraer, transformar y sustituir fragmentos de texto.
- `StringBuilder` permite modificar una secuencia de caracteres.
- `append()`, `insert()`, `delete()` y `replace()` permiten construir y modificar texto.
- Podemos convertir cadenas en valores numéricos y viceversa.