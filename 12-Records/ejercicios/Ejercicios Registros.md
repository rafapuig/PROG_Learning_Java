# Ejercicios: Registros en Java

Los siguientes ejercicios permiten practicar la declaración y utilización de registros (`record`) en Java.

En todos los ejercicios se utilizará Java 26 y la nueva API de entrada y salida (`IO.print`, `IO.println` e `IO.readln`).

## Ejercicio 1. Información de un estudiante

Declara un registro llamado `Student` que permita almacenar los siguientes datos de un estudiante:

- Nombre (`String`).
- Edad (`int`).
- Nota media (`double`).

En el programa principal:

1. Crea un estudiante con los datos que quieras.
2. Muestra su nombre, edad y nota media.
3. Comprueba qué ocurre si intentas acceder directamente a uno de sus componentes sin utilizar los paréntesis.

## Ejercicio 2. Información de un producto

Declara un registro `Product` con los siguientes componentes:

- Nombre (`String`).
- Precio (`double`).
- Unidades disponibles (`int`).

En el programa principal:

1. Crea tres productos diferentes.
2. Muestra la información de cada producto.
3. Calcula y muestra el valor total del inventario de cada producto (precio multiplicado por unidades).
4. Calcula el valor total del inventario de los tres productos.

## Ejercicio 3. Rectángulos

Declara un registro `Rectangle` que almacene la anchura y la altura de un rectángulo.

En el programa principal:

1. Crea tres rectángulos diferentes.
2. Muestra sus dimensiones.
3. Calcula y muestra el área y el perímetro de cada rectángulo.
4. Indica cuál de los tres tiene mayor superficie.

No añadas componentes para almacenar el área o el perímetro. Calcula estos valores a partir de la anchura y la altura.

## Ejercicio 4. Arrays de registros

Declara un registro `Book` con los siguientes componentes:

- Título (`String`).
- Autor (`String`).
- Número de páginas (`int`).
- Precio (`double`).

En el programa principal:

1. Crea un array de cinco libros.
2. Inicializa todos sus elementos.
3. Recorre el array y muestra la información de cada libro.
4. Calcula el número total de páginas de todos los libros.
5. Calcula el precio medio de los libros.
6. Muestra el título del libro que tiene más páginas.

## Ejercicio 5. Registro de temperaturas

Declara un registro `Temperature` que permita almacenar:

- Nombre de una ciudad (`String`).
- Temperatura mínima (`double`).
- Temperatura máxima (`double`).

En el programa principal:

1. Crea un array con los datos de cinco ciudades.
2. Muestra el nombre de cada ciudad y su temperatura media, calculada a partir de la mínima y la máxima.
3. Busca la ciudad con la temperatura máxima más elevada.
4. Busca la ciudad con la temperatura mínima más baja.
5. Calcula la temperatura media de todas las ciudades.

## Ejercicio 6. Gestión de alumnos

Declara un registro `Student` con los siguientes componentes:

- Nombre (`String`).
- Nota de programación (`double`).
- Nota de bases de datos (`double`).
- Nota de sistemas (`double`).

En el programa principal:

1. Crea un array con los datos de ocho alumnos.
2. Muestra el nombre de cada alumno y su nota media.
3. Indica cuántos alumnos han aprobado todas las asignaturas (nota igual o superior a 5).
4. Muestra el nombre del alumno con mejor nota media.
5. Calcula la nota media de la clase.

## Ejercicio 7. Puntos en un plano

Declara un registro `Point` con dos componentes:

- Coordenada X (`double`).
- Coordenada Y (`double`).

En el programa principal:

1. Crea un array con diez puntos.
2. Muestra las coordenadas de todos los puntos.
3. Calcula la distancia de cada punto al origen de coordenadas.

   La distancia al origen se calcula mediante:

   $$d = \sqrt{x^2 + y^2}$$

4. Indica qué punto está más alejado del origen.
5. Cuenta cuántos puntos pertenecen al primer cuadrante (X positiva e Y positiva).

Puedes utilizar `Math.sqrt()` para calcular la raíz cuadrada.

## Ejercicio 8. Partidos de fútbol

Declara un registro `Match` que almacene:

- Nombre del equipo local (`String`).
- Nombre del equipo visitante (`String`).
- Goles del equipo local (`int`).
- Goles del equipo visitante (`int`).

En el programa principal:

1. Crea un array con los resultados de diez partidos.
2. Muestra el resultado de cada partido.
3. Indica cuántos partidos han terminado en empate.
4. Calcula el número total de goles marcados por todos los equipos locales.
5. Calcula el número total de goles marcados por todos los equipos visitantes.
6. Muestra qué equipo ha marcado más goles en cada partido.

## Ejercicio 9. Pedidos de una tienda

Declara dos registros:

- `Product`, con nombre y precio.
- `Order`, con un producto y el número de unidades solicitadas.

El registro `Order` tendrá como componente un elemento del tipo `Product`.

En el programa principal:

1. Crea varios productos.
2. Crea un array de pedidos.
3. Inicializa cada pedido indicando el producto y las unidades solicitadas.
4. Muestra el nombre del producto, su precio y las unidades solicitadas.
5. Calcula el importe de cada pedido.
6. Calcula el importe total de todos los pedidos.

Este ejercicio permite practicar registros que contienen otros registros.

## Ejercicio 10. Gestión de videojuegos

Declara un registro `Game` con los siguientes componentes:

- Título (`String`).
- Plataforma (`String`).
- Año de lanzamiento (`int`).
- Precio (`double`).
- Puntuación (`double`).

En el programa principal:

1. Crea un array con diez videojuegos.
2. Muestra todos los videojuegos.
3. Busca el videojuego con mayor puntuación.
4. Muestra los videojuegos publicados a partir de 2020.
5. Calcula el precio medio de los videojuegos.
6. Muestra el videojuego más caro.
7. Cuenta cuántos videojuegos tienen una puntuación igual o superior a 8.

## Ejercicio 11. Inventario de componentes informáticos

Declara un registro `Component` con los siguientes componentes:

- Nombre (`String`).
- Categoría (`String`).
- Precio (`double`).
- Unidades disponibles (`int`).

En el programa principal:

1. Crea un array con doce componentes informáticos.
2. Muestra todos los componentes cuyo stock sea inferior a cinco unidades.
3. Calcula el valor económico total del inventario.
4. Busca el componente más caro.
5. Calcula cuántos componentes pertenecen a cada categoría.
6. Muestra los componentes que tengan un precio superior al precio medio del inventario.

## Ejercicio 12. Gestión de una biblioteca

Declara un registro `Book` con los siguientes componentes:

- ISBN (`String`).
- Título (`String`).
- Autor (`String`).
- Año de publicación (`int`).
- Número de páginas (`int`).
- Disponible (`boolean`).

En el programa principal:

1. Crea un array con quince libros.
2. Muestra los libros disponibles.
3. Busca un libro a partir de su ISBN.
4. Muestra los libros publicados antes del año 2000.
5. Indica qué libro tiene más páginas.
6. Cuenta cuántos libros están disponibles y cuántos están prestados.

Para buscar un libro por ISBN, puedes comparar las cadenas utilizando `equals()`.

---

## Ejercicio 13. Reto: clasificación de corredores

Declara un registro `Runner` con los siguientes componentes:

- Nombre (`String`).
- Edad (`int`).
- Tiempo en segundos (`double`).

En el programa principal:

1. Crea un array con los resultados de una carrera de veinte participantes.
2. Muestra los participantes ordenados inicialmente según aparecen en el array.
3. Determina quién ha conseguido el mejor tiempo.
4. Calcula el tiempo medio de todos los participantes.
5. Cuenta cuántos participantes han conseguido un tiempo inferior a la media.
6. Crea un segundo array de registros con los mismos participantes, pero ordenados por tiempo de menor a mayor.
7. Muestra la clasificación final.

**Condición:** no puedes modificar el orden de los registros del array original. La clasificación debe realizarse utilizando el segundo array.