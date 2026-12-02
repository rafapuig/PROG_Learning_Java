# Tema 10. Expresiones regulares en Java

## 1. Introducción

Una expresión regular (*Regular Expression* o *Regex*) es una secuencia de caracteres que define un patrón de búsqueda.

Permite identificar, buscar, validar, extraer o sustituir partes de una cadena de texto.

Las expresiones regulares son especialmente útiles para:

- Comprobar si una cadena tiene un formato determinado.
- Validar datos introducidos por el usuario.
- Buscar números, palabras o patrones dentro de un texto.
- Extraer información de una cadena.
- Dividir una cadena utilizando determinados separadores.
- Sustituir partes de un texto que cumplen un patrón.

Por ejemplo, podemos utilizar una expresión regular para comprobar si una cadena contiene exclusivamente números:

    String text = "12345";

    IO.println(text.matches("\\d+")); // true

La expresión `\\d+` representa uno o más dígitos.

**Importante:** en Java las expresiones regulares se representan mediante objetos `String`. Por tanto, debemos tener en cuenta las reglas de escritura de las cadenas de Java.

Por ejemplo, para representar `\d` en una expresión regular, debemos escribir `\\d` en Java.

---

# 2. Sintaxis de las expresiones regulares

## 2.1. Caracteres literales

Los caracteres literales representan exactamente los caracteres que aparecen en la expresión regular.

| Expresión | Significado |
|---|---|
| `hola` | La secuencia de caracteres hola. |
| `abc` | La secuencia de caracteres abc. |
| `123` | La secuencia de caracteres 123. |

Por ejemplo:

    String text = "hola";

    IO.println(text.matches("hola")); // true
    IO.println(text.matches("Hola")); // false

Las expresiones regulares distinguen entre mayúsculas y minúsculas por defecto.

## 2.2. El carácter punto (.)

El punto representa cualquier carácter individual, excepto normalmente los terminadores de línea.

| Expresión | Significado |
|---|---|
| `a.c` | Una a, cualquier carácter y una c. |
| `...` | Cualquier secuencia de tres caracteres. |
| `a..` | Una a seguida de otros dos caracteres. |

Ejemplos:

    IO.println("abc".matches("a.c")); // true
    IO.println("a5c".matches("a.c")); // true
    IO.println("ac".matches("a.c"));  // false

Para representar un punto literal debemos escaparlo:

    IO.println("archivo.txt".matches("archivo\\.txt")); // true

En Java escribimos `\\.` porque necesitamos representar `\.` en la expresión regular.

## 2.3. Clases de caracteres

Una clase de caracteres permite indicar un conjunto de caracteres posibles.

Se representa mediante corchetes `[]`.

| Expresión | Significado |
|---|---|
| `[abc]` | a, b o c. |
| `[aeiou]` | Cualquier vocal minúscula. |
| `[0-9]` | Cualquier dígito. |
| `[a-z]` | Cualquier letra minúscula inglesa. |
| `[A-Z]` | Cualquier letra mayúscula inglesa. |
| `[a-zA-Z]` | Cualquier letra inglesa. |
| `[0-9a-f]` | Un dígito o una letra hexadecimal minúscula. |

Ejemplos:

    IO.println("a".matches("[aeiou]")); // true
    IO.println("b".matches("[aeiou]")); // false
    IO.println("7".matches("[0-9]"));   // true
    IO.println("G".matches("[A-Z]"));   // true

### Negación de clases

El carácter `^`, cuando aparece inmediatamente después del corchete de apertura, niega la clase de caracteres.

| Expresión | Significado |
|---|---|
| `[^0-9]` | Cualquier carácter que no sea un dígito. |
| `[^aeiou]` | Cualquier carácter que no sea una vocal minúscula. |
| `[^a-z]` | Cualquier carácter que no sea una letra minúscula inglesa. |

Ejemplo:

    IO.println("A".matches("[^0-9]")); // true
    IO.println("5".matches("[^0-9]")); // false

## 2.4. Cuantificadores

Los cuantificadores indican cuántas veces puede repetirse el elemento que los precede.

| Cuantificador | Significado |
|---|---|
| `*` | Cero o más repeticiones. |
| `+` | Una o más repeticiones. |
| `?` | Cero o una repetición. |
| `{n}` | Exactamente n repeticiones. |
| `{n,m}` | Entre n y m repeticiones. |
| `{n,}` | n o más repeticiones. |

Ejemplos:

| Expresión | Significado |
|---|---|
| `a*` | Cero o más letras a. |
| `a+` | Una o más letras a. |
| `a?` | Cero o una letra a. |
| `a{3}` | Exactamente tres letras a. |
| `a{2,5}` | Entre dos y cinco letras a. |
| `a{3,}` | Tres o más letras a. |

Ejemplos en Java:

    IO.println("aaa".matches("a+"));       // true
    IO.println("".matches("a*"));          // true
    IO.println("a".matches("a?"));         // true
    IO.println("aaa".matches("a{3}"));     // true
    IO.println("aaaaa".matches("a{2,5}")); // true
    IO.println("aaaaaa".matches("a{2,5}")); // false

Los cuantificadores se aplican al elemento inmediatamente anterior.

Por ejemplo:

- `ab+` representa una a seguida de una o más letras b.
- `(ab)+` representa una o más repeticiones de la secuencia ab.

## 2.5. Clases abreviadas

Java proporciona algunas clases de caracteres abreviadas.

| Expresión | Equivalencia aproximada | Significado |
|---|---|---|
| `\d` | `[0-9]` | Un dígito. |
| `\D` | `[^0-9]` | Un carácter que no sea un dígito. |
| `\w` | `[a-zA-Z_0-9]` | Un carácter de palabra. |
| `\W` | `[^a-zA-Z_0-9]` | Un carácter que no sea de palabra. |
| `\s` | Espacios en blanco | Un espacio en blanco. |
| `\S` | No espacios en blanco | Un carácter que no sea espacio en blanco. |

La interpretación de `\w` y `\d` puede depender de las opciones de Unicode utilizadas. Las equivalencias indicadas son las habituales para el uso básico.

En Java debemos duplicar la barra invertida:

    String regex = "\\d+";

Ejemplos:

    IO.println("12345".matches("\\d+"));       // true
    IO.println("abc".matches("\\w+"));         // true
    IO.println("hola mundo".matches("\\s+"));  // false

## 2.6. Anclas y posiciones

Las anclas permiten establecer condiciones sobre la posición de los caracteres.

| Expresión | Significado |
|---|---|
| `^` | Inicio de la entrada. |
| `$` | Final de la entrada. |
| `\b` | Límite de palabra. |
| `\B` | Posición que no es un límite de palabra. |

Ejemplos:

    // La cadena debe comenzar por Hola.
    IO.println("Hola mundo".matches("^Hola.*")); // true

    // La cadena debe terminar en mundo.
    IO.println("Hola mundo".matches(".*mundo$")); // true

Hay que tener en cuenta que `String.matches()` ya exige que coincida toda la cadena, por lo que las anclas suelen ser innecesarias en este método.

Son especialmente útiles cuando trabajamos con búsquedas dentro de textos mediante `Matcher`.

## 2.7. Alternativas

El operador `|` permite establecer alternativas.

Por ejemplo:

    String regex = "rojo|verde|azul";

    IO.println("rojo".matches(regex));      // true
    IO.println("verde".matches(regex));     // true
    IO.println("amarillo".matches(regex));  // false

Podemos combinar alternativas con agrupaciones:

    String regex = "(gato|perro)s?";

    IO.println("gato".matches(regex));   // true
    IO.println("gatos".matches(regex));  // true
    IO.println("perro".matches(regex));  // true
    IO.println("perros".matches(regex)); // true

## 2.8. Agrupaciones

Los paréntesis permiten agrupar partes de una expresión regular.

Además, los grupos pueden utilizarse para recuperar posteriormente el texto que coincide con cada parte del patrón.

Ejemplo:

    String regex = "(\\d{2})/(\\d{2})/(\\d{4})";

Esta expresión representa una fecha con formato:

`DD/MM/AAAA`

Contiene tres grupos:

1. Primer grupo: dos dígitos correspondientes al día.
2. Segundo grupo: dos dígitos correspondientes al mes.
3. Tercer grupo: cuatro dígitos correspondientes al año.

También existe la agrupación sin captura:

`(?:...)`

Permite agrupar elementos sin crear un grupo de captura.

## 2.9. Cuantificadores codiciosos y no codiciosos

Por defecto, los cuantificadores son codiciosos (*greedy*): intentan conseguir la coincidencia más larga posible.

Podemos convertirlos en no codiciosos (*reluctant*) añadiendo `?`.

Por ejemplo:

- `.*` intenta consumir la mayor cantidad de texto posible.
- `.*?` intenta consumir la menor cantidad posible.

Ejemplo:

    String text = "<uno> texto <dos>";

    Pattern pattern = Pattern.compile("<.*>");
    Matcher matcher = pattern.matcher(text);

    if (matcher.find()) {
        IO.println(matcher.group());
    }

Resultado:

    <uno> texto <dos>

Si utilizamos `<.*?>`, el resultado será:

    <uno>

---

# 3. La clase String y las expresiones regulares

Java incorpora varios métodos de la clase `String` que permiten trabajar directamente con expresiones regulares.

Estos métodos reciben un `String` que representa la expresión regular.

Por tanto, podemos utilizarlos sin necesidad de crear objetos `Pattern` o `Matcher`.

## 3.1. matches()

Comprueba si toda la cadena cumple la expresión regular.

    String text = "12345";

    IO.println(text.matches("\\d+")); // true

Otro ejemplo:

    String postalCode = "46001";

    boolean valid = postalCode.matches("\\d{5}");

    IO.println(valid); // true

**Importante:** `matches()` comprueba la cadena completa, no busca una coincidencia en cualquier posición.

Por ejemplo:

    IO.println("Tengo 25 años".matches("\\d+"));       // false
    IO.println("Tengo 25 años".matches(".*\\d+.*"));   // true

## 3.2. split()

Divide una cadena utilizando una expresión regular como separador.

Devuelve un array de cadenas (`String[]`).

Ejemplo:

    String text = "rojo,verde;azul amarillo";

    String[] colors = text.split("[,; ]");

    for (String color : colors) {
        IO.println(color);
    }

Resultado:

    rojo
    verde
    azul
    amarillo

Podemos utilizar cuantificadores para agrupar varios separadores consecutivos.

    String text = "rojo   verde,,azul;;;amarillo";

    String[] colors = text.split("[,; ]+");

La expresión `[,; ]+` representa uno o más caracteres de entre los indicados.

### El parámetro limit

`split()` también dispone de una versión con dos parámetros:

    split(String regex, int limit)

El parámetro `limit` determina cómo se realiza la división:

- `limit > 0`: como máximo se obtienen `limit` elementos.
- `limit == 0`: se eliminan los elementos vacíos finales.
- `limit < 0`: se conservan los elementos vacíos finales.

Ejemplo:

    String text = "uno,dos,tres,cuatro";

    String[] parts = text.split(",", 2);

    IO.println(parts[0]); // uno
    IO.println(parts[1]); // dos,tres,cuatro

## 3.3. replaceAll()

Sustituye todas las coincidencias de una expresión regular por una cadena de reemplazo.

    String text = "Tengo 25 años y 2 hermanos";

    String result = text.replaceAll("\\d", "*");

    IO.println(result);

Resultado:

    Tengo ** años y * hermanos

Podemos utilizarlo para eliminar determinados caracteres:

    String text = "Teléfono: 612-345-678";

    String result = text.replaceAll("[^0-9]", "");

    IO.println(result); // 612345678

En este ejemplo se sustituyen por una cadena vacía todos los caracteres que no son dígitos.

## 3.4. replaceFirst()

Sustituye únicamente la primera coincidencia de una expresión regular.

    String text = "Tengo 25 años y 2 hermanos";

    String result = text.replaceFirst("\\d+", "*");

    IO.println(result);

Resultado:

    Tengo * años y 2 hermanos

## 3.5. Resumen de los métodos de String

| Método | Función |
|---|---|
| `matches(String regex)` | Comprueba si toda la cadena cumple el patrón. |
| `split(String regex)` | Divide la cadena utilizando un patrón. |
| `split(String regex, int limit)` | Divide la cadena limitando el número de elementos. |
| `replaceAll(String regex, String replacement)` | Sustituye todas las coincidencias. |
| `replaceFirst(String regex, String replacement)` | Sustituye la primera coincidencia. |

---

# 4. La clase Pattern

La clase `Pattern`, perteneciente al paquete `java.util.regex`, representa una expresión regular compilada.

Para utilizarla debemos importar:

    import java.util.regex.Pattern;

## 4.1. Compilar una expresión regular

Utilizamos el método estático `compile()`:

    Pattern pattern = Pattern.compile("\\d+");

El resultado es un objeto `Pattern` que representa el patrón indicado.

Podemos reutilizarlo para analizar diferentes cadenas.

## 4.2. Crear un Matcher

El método `matcher()` permite crear un objeto `Matcher` asociado a una cadena concreta.

    Pattern pattern = Pattern.compile("\\d+");

    Matcher matcher = pattern.matcher("Tengo 25 años");

La clase `Matcher` será la encargada de realizar las operaciones de búsqueda y comparación.

## 4.3. El método split()

`Pattern` también dispone de un método `split()` que permite dividir una cadena utilizando el patrón compilado.

    Pattern pattern = Pattern.compile("\\s+");

    String[] words = pattern.split("Hola   mundo   Java");

    for (String word : words) {
        IO.println(word);
    }

Resultado:

    Hola
    mundo
    Java

## 4.4. Resumen de Pattern

| Método | Función |
|---|---|
| `compile(String regex)` | Compila una expresión regular. |
| `matcher(CharSequence input)` | Crea un Matcher asociado a una cadena. |
| `split(CharSequence input)` | Divide una cadena utilizando el patrón. |

---

# 5. La clase Matcher

La clase `Matcher`, también perteneciente a `java.util.regex`, permite aplicar una expresión regular sobre una cadena y trabajar con las coincidencias encontradas.

Para utilizarla debemos importar:

    import java.util.regex.Matcher;

Normalmente creamos un `Matcher` a partir de un objeto `Pattern`:

    Pattern pattern = Pattern.compile("\\d+");

    Matcher matcher = pattern.matcher("Tengo 25 años y 2 hermanos");

## 5.1. matches()

Comprueba si toda la cadena cumple la expresión regular.

    Pattern pattern = Pattern.compile("\\d+");

    Matcher matcher = pattern.matcher("12345");

    IO.println(matcher.matches()); // true

Si la cadena contiene otros caracteres, el resultado será `false`.

    Matcher matcher = pattern.matcher("Tengo 12345");

    IO.println(matcher.matches()); // false

## 5.2. find()

Busca la siguiente coincidencia de la expresión regular dentro de la cadena.

Devuelve `true` si encuentra una coincidencia y `false` cuando ya no quedan más.

    Pattern pattern = Pattern.compile("\\d+");

    Matcher matcher = pattern.matcher("Tengo 25 años y 2 hermanos");

    while (matcher.find()) {
        IO.println(matcher.group());
    }

Resultado:

    25
    2

Cada llamada a `find()` continúa la búsqueda desde donde terminó la coincidencia anterior.

Este método es especialmente útil cuando queremos extraer información de un texto.

## 5.3. lookingAt()

Comprueba si la cadena comienza con una coincidencia de la expresión regular.

    Pattern pattern = Pattern.compile("\\d+");

    Matcher matcher = pattern.matcher("12345abc");

    IO.println(matcher.lookingAt()); // true

Sin embargo:

    Matcher matcher = pattern.matcher("abc12345");

    IO.println(matcher.lookingAt()); // false

A diferencia de `matches()`, no es necesario que toda la cadena coincida.

## 5.4. group()

Devuelve el texto correspondiente a la coincidencia encontrada.

Debe utilizarse después de una llamada satisfactoria a `find()`, `matches()` o `lookingAt()`.

    Pattern pattern = Pattern.compile("\\d+");

    Matcher matcher = pattern.matcher("Tengo 25 años");

    if (matcher.find()) {
        IO.println(matcher.group());
    }

Resultado:

    25

### Grupos de captura

Cuando utilizamos paréntesis en una expresión regular podemos recuperar individualmente las partes capturadas.

Por ejemplo:

    Pattern pattern = Pattern.compile("(\\d{2})/(\\d{2})/(\\d{4})");

    Matcher matcher = pattern.matcher("Fecha: 30/11/2026");

    if (matcher.find()) {
        IO.println("Fecha completa: " + matcher.group(0));
        IO.println("Día: " + matcher.group(1));
        IO.println("Mes: " + matcher.group(2));
        IO.println("Año: " + matcher.group(3));
    }

Resultado:

    Fecha completa: 30/11/2026
    Día: 30
    Mes: 11
    Año: 2026

El grupo `0` representa la coincidencia completa.

Los grupos numerados a partir de `1` representan las agrupaciones capturadas mediante paréntesis.

## 5.5. groupCount()

Devuelve el número de grupos de captura de la expresión regular.

    Pattern pattern = Pattern.compile("(\\d{2})/(\\d{2})/(\\d{4})");

    Matcher matcher = pattern.matcher("30/11/2026");

    IO.println(matcher.groupCount()); // 3

## 5.6. start() y end()

Permiten obtener las posiciones de la coincidencia encontrada.

- `start()`: posición inicial de la coincidencia.
- `end()`: posición inmediatamente posterior al último carácter de la coincidencia.

  Pattern pattern = Pattern.compile("\\d+");

  Matcher matcher = pattern.matcher("Tengo 25 años");

  if (matcher.find()) {
  IO.println(matcher.group());
  IO.println(matcher.start());
  IO.println(matcher.end());
  }

Resultado:

    25
    6
    8

La coincidencia comienza en la posición 6 y termina en la posición 8, sin incluir esta última.

## 5.7. reset()

Permite reiniciar el proceso de búsqueda desde el principio de la cadena.

    Pattern pattern = Pattern.compile("\\d+");

    Matcher matcher = pattern.matcher("Tengo 25 años");

    if (matcher.find()) {
        IO.println(matcher.group());
    }

    matcher.reset();

    if (matcher.find()) {
        IO.println(matcher.group());
    }

En ambos casos se obtiene `25`.

También podemos utilizar `reset()` pasando una nueva cadena:

    matcher.reset("Tengo 30 años");

El Matcher continuará utilizando el mismo patrón, pero analizará la nueva cadena.

## 5.8. replaceAll() y replaceFirst()

`Matcher` también dispone de métodos para sustituir coincidencias.

    Pattern pattern = Pattern.compile("\\d+");

    Matcher matcher = pattern.matcher("Tengo 25 años y 2 hermanos");

    String result = matcher.replaceAll("***");

    IO.println(result);

Resultado:

    Tengo *** años y *** hermanos

Con `replaceFirst()` solamente se sustituye la primera coincidencia.

Estos métodos devuelven una nueva cadena, no modifican la cadena original.

## 5.9. appendReplacement() y appendTail()

Son métodos que permiten construir una cadena de resultado mientras se recorren las coincidencias.

Un ejemplo:

    Pattern pattern = Pattern.compile("\\d+");

    Matcher matcher = pattern.matcher("Tengo 25 años y 2 hermanos");

    StringBuilder result = new StringBuilder();

    while (matcher.find()) {
        matcher.appendReplacement(result, "***");
    }

    matcher.appendTail(result);

    IO.println(result);

Resultado:

    Tengo *** años y *** hermanos

- `appendReplacement()` añade al resultado el texto anterior a la coincidencia y la sustitución correspondiente.
- `appendTail()` añade el texto restante que queda después de la última coincidencia.

Estos métodos son especialmente útiles cuando necesitamos construir un resultado mediante un proceso de sustitución más elaborado.

## 5.10. Resumen de Matcher

| Método | Función |
|---|---|
| `matches()` | Comprueba si toda la cadena cumple el patrón. |
| `find()` | Busca la siguiente coincidencia. |
| `lookingAt()` | Comprueba si la cadena comienza con una coincidencia. |
| `group()` | Devuelve la coincidencia completa. |
| `group(int n)` | Devuelve el contenido de un grupo de captura. |
| `groupCount()` | Devuelve el número de grupos de captura. |
| `start()` | Devuelve la posición inicial de la coincidencia. |
| `end()` | Devuelve la posición final, sin incluirla. |
| `reset()` | Reinicia el proceso de búsqueda. |
| `replaceAll()` | Sustituye todas las coincidencias. |
| `replaceFirst()` | Sustituye la primera coincidencia. |
| `appendReplacement()` | Añade una sustitución al resultado. |
| `appendTail()` | Añade el texto restante al resultado. |

---

# 6. StringBuilder y las expresiones regulares

La clase `StringBuilder` no dispone de métodos que reciban expresiones regulares.

Sus métodos trabajan con posiciones o secuencias literales de caracteres.

Por ejemplo:

    StringBuilder text = new StringBuilder("Hola 123");

    text.replace(5, 8, "***");

    IO.println(text);

Resultado:

    Hola ***

El método `replace()` de `StringBuilder` recibe dos posiciones que indican la parte que queremos sustituir y una cadena de reemplazo.

No interpreta expresiones regulares.

Sin embargo, podemos combinar `StringBuilder` con `Matcher` para realizar sustituciones más elaboradas, como hemos visto con `appendReplacement()` y `appendTail()`.

---

# 7. Diferencias entre Pattern y Matcher

Es importante comprender que ambas clases tienen responsabilidades diferentes.

| Pattern | Matcher |
|---|---|
| Representa una expresión regular compilada. | Aplica una expresión regular sobre una cadena. |
| Se crea mediante `compile()`. | Se crea mediante `matcher()`. |
| Puede reutilizarse con diferentes cadenas. | Está asociado a una cadena concreta. |
| Permite dividir cadenas con `split()`. | Permite buscar y recuperar coincidencias. |

El proceso habitual es:

1. Crear un `Pattern` mediante `Pattern.compile()`.
2. Crear un `Matcher` mediante `pattern.matcher()`.
3. Utilizar los métodos de `Matcher` para buscar o analizar coincidencias.

Ejemplo completo:

    import java.util.regex.Pattern;
    import java.util.regex.Matcher;

    void main() {

        String text = "Pedido 125, pedido 230 y pedido 450";

        Pattern pattern = Pattern.compile("\\d+");

        Matcher matcher = pattern.matcher(text);

        while (matcher.find()) {

            IO.println("Pedido: " + matcher.group());
            IO.println("Posición inicial: " + matcher.start());
            IO.println("Posición final: " + matcher.end());

        }
    }

---

# 8. Ejemplos de aplicación

A continuación se muestran algunas expresiones regulares que pueden utilizarse para resolver problemas habituales.

| Aplicación | Expresión regular |
|---|---|
| Número entero positivo | `\\d+` |
| Número entero con signo opcional | `[+-]?\\d+` |
| Código postal español | `\\d{5}` |
| Número de teléfono de nueve dígitos | `[0-9]{9}` |
| Una palabra formada por letras inglesas | `[a-zA-Z]+` |
| Una cadena formada únicamente por letras y números | `[a-zA-Z0-9]+` |
| Una cadena que comienza por una mayúscula | `[A-Z].*` |
| Una fecha con formato DD/MM/AAAA | `\\d{2}/\\d{2}/\\d{4}` |
| Un número decimal con punto | `\\d+\\.\\d+` |
| Una cadena que contiene al menos un dígito | `.*\\d.*` |

**Nota:** estas expresiones comprueban formatos sintácticos básicos. Por ejemplo, la expresión de fecha acepta `45/99/2026`, porque no comprueba si el día y el mes representan una fecha válida.

---

# 9. Resumen general

Las expresiones regulares permiten trabajar con patrones de texto de forma muy flexible.

En Java disponemos de tres recursos principales:

**1. Métodos de String**

Permiten realizar operaciones habituales directamente sobre las cadenas:

- `matches()`
- `split()`
- `replaceAll()`
- `replaceFirst()`

**2. Pattern**

Representa una expresión regular compilada y permite crear objetos `Matcher`.

Métodos principales:

- `compile()`
- `matcher()`
- `split()`

**3. Matcher**

Permite aplicar una expresión regular sobre una cadena y trabajar con las coincidencias encontradas.

Métodos principales:

- `matches()`
- `find()`
- `lookingAt()`
- `group()`
- `groupCount()`
- `start()`
- `end()`
- `reset()`
- `replaceAll()`
- `replaceFirst()`
- `appendReplacement()`
- `appendTail()`

Por último, recuerda que `StringBuilder` no interpreta expresiones regulares, aunque puede utilizarse conjuntamente con `Matcher` para construir cadenas resultantes.