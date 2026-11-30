# Ejercicios de expresiones regulares en Java

## Indicaciones generales

- Utiliza Java 26 y la nueva API de entrada y salida (`IO.print`, `IO.println` e `IO.readln`).
- No utilices `Scanner`.
- Los textos que muestre el programa deben estar en español.
- Utiliza expresiones regulares para resolver los ejercicios siempre que se indique.
- En los ejercicios de búsqueda utiliza `Pattern` y `Matcher` cuando se solicite.
- No utilices métodos auxiliares propios.

---

# Nivel 1. Construcción de expresiones regulares

## Ejercicio 1. Identificación de patrones

Para cada una de las siguientes cadenas, escribe una expresión regular que permita comprobar si cumple el formato indicado.

1. Una cadena formada exactamente por cinco dígitos.
2. Una cadena formada por una o más letras minúsculas.
3. Una cadena formada por entre 3 y 8 letras mayúsculas.
4. Una cadena formada por exactamente tres letras seguidas de cuatro dígitos.
5. Una cadena que puede contener letras y números, pero no espacios.
6. Una cadena formada por uno o más números enteros separados por comas.
7. Una cadena que comienza por una letra mayúscula y termina por un dígito.
8. Una cadena que contiene exclusivamente las letras A, B y C, pudiendo repetirse.

Indica también dos ejemplos de cadenas que cumplan cada patrón y dos que no lo cumplan.

## Ejercicio 2. Validación de datos

Escribe un programa que solicite una cadena y compruebe si cumple los siguientes formatos:

1. Código postal español de cinco dígitos.
2. Número de teléfono de nueve dígitos.
3. Matrícula española moderna: cuatro dígitos seguidos de tres letras mayúsculas, sin vocales ni Ñ.
4. Una contraseña formada por entre 8 y 12 caracteres alfanuméricos.
5. Un número entero positivo.
6. Un número decimal con exactamente dos cifras decimales.

El programa debe mostrar un mensaje indicando si cada dato es válido o no.

## Ejercicio 3. Contraseñas

Una contraseña debe cumplir las siguientes condiciones:

- Tener entre 8 y 16 caracteres.
- Contener al menos una letra mayúscula.
- Contener al menos una letra minúscula.
- Contener al menos un dígito.
- No contener espacios.

Solicita una contraseña y comprueba si cumple todas las condiciones.

**Restricción:** utiliza una única expresión regular para realizar la validación completa.

Pista: puedes utilizar las clases de caracteres negadas y las búsquedas anticipadas (*lookahead*).

## Ejercicio 4. Expresiones regulares y cuantificadores

Indica qué cadenas acepta cada una de las siguientes expresiones regulares.

1. `a*`
2. `a+`
3. `a?`
4. `a{2,4}`
5. `(ab)+`
6. `(ab)?c`
7. `[A-Z]{2}\d{3}`
8. `\d{2,4}-[A-Z]+`

Para cada expresión, escribe tres ejemplos válidos y dos no válidos.

---

# Nivel 2. Métodos de String

## Ejercicio 5. Limpieza de un texto

Solicita al usuario una frase que puede contener espacios repetidos, números y signos de puntuación.

Realiza las siguientes operaciones:

1. Elimina todos los dígitos.
2. Sustituye todas las secuencias de dos o más espacios por un único espacio.
3. Elimina los espacios iniciales y finales.
4. Sustituye todas las comas y puntos por punto y coma.

Muestra la cadena original y el resultado de cada operación.

Utiliza `replaceAll()`.

## Ejercicio 6. Separación de palabras

Solicita una frase en la que las palabras puedan estar separadas por espacios, comas, puntos y punto y coma.

Utiliza `split()` para obtener un array con las palabras.

Muestra:

1. El número de palabras.
2. Todas las palabras, una por línea.
3. La palabra más larga.
4. La palabra más corta.

No deben aparecer elementos vacíos en el resultado.

## Ejercicio 7. Extracción de números

Solicita una frase que contenga palabras y números enteros.

Utiliza `split()` para obtener los distintos elementos separados por espacios.

A continuación:

1. Identifica cuáles son números enteros positivos.
2. Muestra todos los números encontrados.
3. Calcula su suma.
4. Indica cuántos números se han encontrado.

Ejemplo:

Entrada:

`Tengo 25 años, 2 hermanos y 150 euros`

Resultado esperado:

- Números encontrados: 25, 2, 150.
- Cantidad: 3.
- Suma: 177.

## Ejercicio 8. Sustitución de palabras

Solicita una frase y realiza las siguientes transformaciones:

1. Sustituye todas las apariciones de una vocal por un asterisco.
2. Sustituye todas las secuencias de dígitos por el texto `[NUMERO]`.
3. Sustituye la primera aparición de una palabra que comience por mayúscula por `[INICIAL]`.

Muestra los tres resultados.

Utiliza `replaceAll()` y `replaceFirst()`.

## Ejercicio 9. Análisis de una dirección de correo

Solicita una dirección de correo electrónico y comprueba si tiene un formato básico válido.

Para este ejercicio utiliza la siguiente expresión regular:

`[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}`

A continuación, si la dirección es válida:

1. Extrae el nombre de usuario.
2. Extrae el dominio.
3. Extrae la extensión.

Por ejemplo:

Entrada:

`alumno123@gmail.com`

Resultado:

- Usuario: alumno123
- Dominio: gmail
- Extensión: com

Pista: puedes utilizar `split()` para separar las partes.

---

# Nivel 3. Pattern y Matcher

## Ejercicio 10. Buscar números en un texto

Solicita una frase que contenga palabras y números.

Utiliza `Pattern` y `Matcher` para localizar todos los números enteros que aparecen en ella.

Para cada número encontrado muestra:

- El número.
- Su posición inicial.
- Su posición final.

Al terminar, muestra cuántos números se han encontrado.

Ejemplo:

Entrada:

`En la clase hay 25 alumnos, 3 profesores y 2 ordenadores`

Resultado esperado:

- Número: 25. Posición inicial: 17. Posición final: 19.
- Número: 3. Posición inicial: 33. Posición final: 34.
- Número: 2. Posición inicial: 50. Posición final: 51.
- Total de números: 3.

## Ejercicio 11. Buscar palabras

Solicita un texto y utiliza `Pattern` y `Matcher` para encontrar todas las palabras que comiencen por una letra mayúscula.

Para cada coincidencia muestra:

- La palabra encontrada.
- Su posición inicial.
- Su posición final.

Al terminar, muestra el número total de palabras encontradas.

Considera que una palabra está formada por letras inglesas.

## Ejercicio 12. Extraer fechas

Solicita una frase que contenga varias fechas con el formato DD/MM/AAAA.

Utiliza `Pattern` y `Matcher` para localizar todas las fechas.

Para cada fecha encontrada muestra:

- La fecha completa.
- El día.
- El mes.
- El año.

Ejemplo:

Entrada:

`El curso comienza el 15/09/2026 y termina el 22/06/2027.`

Resultado:

- Fecha: 15/09/2026
- Día: 15
- Mes: 09
- Año: 2026

- Fecha: 22/06/2027
- Día: 22
- Mes: 06
- Año: 2027

Utiliza grupos de captura.

Nota: no es necesario comprobar que las fechas sean válidas en el calendario.

## Ejercicio 13. Buscar palabras repetidas

Solicita una frase y localiza todas las apariciones de palabras que contengan al menos dos vocales consecutivas.

Para cada coincidencia muestra:

- La palabra.
- Su posición inicial.
- Su posición final.

Ejemplos de palabras que cumplen la condición:

- aire
- cielo
- puerta
- ciudad
- causa

No deben considerarse las vocales separadas por otros caracteres.

## Ejercicio 14. Sustituir números

Solicita una frase que contenga varios números enteros.

Utiliza `Pattern` y `Matcher` para sustituir todas las secuencias de dígitos por el carácter `#`.

Ejemplo:

Entrada:

`Tengo 25 años, 2 hermanos y 150 euros`

Resultado:

`Tengo # años, # hermanos y # euros`

Utiliza `replaceAll()` de `Matcher`.

## Ejercicio 15. Extraer identificadores

En un sistema informático, los identificadores de usuario tienen el siguiente formato:

- Comienzan por dos letras mayúsculas.
- Continúan con un guion.
- Terminan con cuatro dígitos.

Ejemplos válidos:

- AB-1234
- XY-0001
- CD-9876

Solicita un texto que contenga diferentes identificadores mezclados con otras palabras.

Utiliza `Pattern` y `Matcher` para localizar todos los identificadores válidos.

Para cada coincidencia muestra:

- El identificador completo.
- Las dos letras iniciales.
- Los cuatro dígitos finales.

Utiliza grupos de captura.

---

# Nivel 4. Ejercicios de integración

## Ejercicio 16. Analizador de una frase

Solicita una frase y realiza un análisis completo utilizando expresiones regulares.

Debes mostrar:

1. Número total de dígitos.
2. Número total de letras mayúsculas.
3. Número total de letras minúsculas.
4. Número total de espacios en blanco.
5. Número total de palabras.
6. Número total de secuencias numéricas.

Para realizar las búsquedas utiliza `Pattern` y `Matcher`.

Considera que las palabras están formadas por letras inglesas y que están separadas por espacios.

## Ejercicio 17. Procesamiento de una lista de alumnos

Solicita una cadena con varios alumnos separados por punto y coma.

Cada alumno debe aparecer con el siguiente formato:

`nombre:nota`

Por ejemplo:

`Ana:8.5;Luis:6.0;Marta:9.2;Pedro:4.5`

El programa debe:

1. Dividir la cadena utilizando `split()`.
2. Comprobar que cada elemento cumple el formato esperado.
3. Extraer el nombre y la nota.
4. Mostrar los alumnos aprobados (nota igual o superior a 5).
5. Calcular la nota media.
6. Mostrar el nombre del alumno con mayor nota.

Considera que los nombres contienen únicamente letras inglesas y que las notas tienen una parte entera y otra decimal separadas por un punto.

## Ejercicio 18. Ocultar información personal

Solicita una cadena que contenga información personal mezclada con texto.

Debes localizar y ocultar los siguientes datos:

1. Números de teléfono de nueve dígitos.
2. Direcciones de correo electrónico con formato básico.
3. Códigos postales de cinco dígitos.

Sustituye:

- Los teléfonos por `[TELEFONO]`.
- Los correos por `[CORREO]`.
- Los códigos postales por `[CODIGO POSTAL]`.

Muestra el texto original y el texto resultante.

Utiliza `replaceAll()`.

**Importante:** realiza las sustituciones en un orden que evite que los códigos postales de los teléfonos se procesen por separado.

## Ejercicio 19. Analizador de registros

Un programa genera registros de actividad con el siguiente formato:

`[AAAA-MM-DD HH:MM:SS] USUARIO: MENSAJE`

Ejemplo:

`[2026-11-30 18:25:10] RAFAEL: Inicio de sesión`

Solicita una cadena con varios registros separados por saltos de línea.

Utiliza `Pattern` y `Matcher` para localizar los registros y extraer:

1. La fecha.
2. La hora.
3. El usuario.
4. El mensaje.

Muestra cada registro con sus campos separados.

Utiliza grupos de captura.

## Ejercicio 20. Validador de contraseñas avanzado

Desarrolla un programa que solicite una contraseña y compruebe que cumple las siguientes condiciones:

- Tiene entre 10 y 20 caracteres.
- Contiene al menos una letra mayúscula.
- Contiene al menos una letra minúscula.
- Contiene al menos un número.
- Contiene al menos un carácter especial de entre `!@#$%&*`.
- No contiene espacios.
- No contiene dos caracteres iguales consecutivos.

Si la contraseña es válida, muestra un mensaje indicando que cumple todos los requisitos.

Si no es válida, muestra qué condiciones no cumple.

En este ejercicio puedes utilizar varias expresiones regulares para comprobar cada condición.

---

# 10. Retos adicionales

## Reto 1. Normalización de texto

Solicita una frase y realiza las siguientes transformaciones:

1. Elimina los espacios iniciales y finales.
2. Sustituye cualquier secuencia de espacios en blanco por un único espacio.
3. Sustituye todas las apariciones de tres o más puntos consecutivos por un único punto.
4. Elimina los caracteres que no sean letras, números, espacios o signos de puntuación básicos.
5. Convierte el resultado a minúsculas.

Muestra la frase original y la normalizada.

## Reto 2. Extracción de importes

Solicita un texto que contenga diferentes importes económicos.

Los importes pueden aparecer con los siguientes formatos:

- 25€
- 125.50€
- 1.250,75€
- 300,00€

Utiliza `Pattern` y `Matcher` para localizar todos los importes.

Para cada importe muestra:

- El importe completo.
- La parte entera.
- La parte decimal, si existe.

Nota: no es necesario convertir los importes a valores numéricos.

## Reto 3. Buscador de palabras

Solicita un texto y una palabra.

Utiliza `Pattern` y `Matcher` para buscar todas las apariciones de esa palabra en el texto.

La búsqueda debe:

- Ignorar las diferencias entre mayúsculas y minúsculas.
- Encontrar únicamente palabras completas.
- Mostrar la posición de cada aparición.
- Indicar el número total de apariciones.

Pista: puedes utilizar las opciones de compilación de `Pattern` y los límites de palabra `\b`.

## Reto 4. Analizador de expresiones

Solicita una cadena que represente una operación matemática sencilla.

Debe tener el formato:

`numero operador numero`

Los operadores permitidos son:

- `+`
- `-`
- `*`
- `/`

Ejemplos válidos:

- `25 + 10`
- `100-25`
- `12.5 * 4`
- `150 / 3`

Utiliza una expresión regular para comprobar que la operación tiene un formato válido.

Si es válida, extrae mediante grupos de captura los dos operandos y el operador.

Realiza la operación y muestra el resultado.

No es necesario controlar la división entre cero en esta primera versión.