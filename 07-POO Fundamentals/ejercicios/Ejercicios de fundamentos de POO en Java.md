# Ejercicios: Fundamentos de programación orientada a objetos

## Ejercicio 1. Generación de números aleatorios

Crea un objeto de la clase `Random` y utilízalo para generar un número entero aleatorio entre 1 y 100, ambos incluidos.

Muestra el número obtenido por pantalla.

---

## Ejercicio 2. Generadores independientes

Crea dos objetos de la clase `Random`, utilizando la misma semilla para ambos.

Genera cinco números enteros entre 1 y 100 con cada objeto y muestra los resultados.

Comprueba si las dos secuencias son iguales.

---

## Ejercicio 3. Dos referencias al mismo objeto

Observa el siguiente código:

```java
import java.util.Random;

Random first = new Random(12345);

Random second = first;

IO.println(first.nextInt(100));
IO.println(second.nextInt(100));
IO.println(first.nextInt(100));
```

Responde a las siguientes preguntas:

1. ¿Cuántos objetos `Random` se han creado?
2. ¿Cuántas variables de referencia existen?
3. ¿Las variables `first` y `second` hacen referencia al mismo objeto?
4. ¿Por qué las tres llamadas a `nextInt()` no devuelven el mismo número?
5. ¿Qué sucedería si se creara un segundo objeto utilizando `new Random(12345)` en lugar de asignar `first` a `second`?

---

## Ejercicio 4. Trabajando con puntos

La clase `Point`, del paquete `java.awt`, permite representar puntos mediante dos coordenadas: `x` e `y`.

Crea un objeto `Point` con coordenadas (10, 20).

A continuación:

1. Muestra sus coordenadas.
2. Modifica la coordenada `x` para que valga 30.
3. Modifica la coordenada `y` para que valga 50.
4. Vuelve a mostrar las coordenadas.

---

## Ejercicio 5. Dos puntos diferentes

Crea dos objetos `Point`:

- El primero tendrá las coordenadas (5, 10).
- El segundo tendrá las coordenadas (20, 30).

Modifica las coordenadas del primer punto para que sean (15, 25).

Muestra las coordenadas de ambos puntos y comprueba que la modificación del primero no afecta al segundo.

---

## Ejercicio 6. Utilizando Math.PI

La clase `Math` proporciona la constante `PI`, que contiene una aproximación del número π.

Escribe un programa que:

1. Declare una variable `radius` con el radio de una circunferencia.
2. Calcule su longitud.
3. Calcule su área.
4. Muestre ambos resultados.

Recuerda que:

- Longitud: $L = 2 \cdot \pi \cdot r$
- Área: $A = \pi \cdot r^2$

---

## Ejercicio 7. Consultando una fecha

Utiliza la clase `LocalDate` para obtener la fecha actual.

Muestra por separado:

1. El año.
2. El mes.
3. El día del mes.

---

## Ejercicio 8. Creando fechas

Crea un objeto `LocalDate` que represente el 15 de mayo de 2000.

Muestra el año, el mes y el día de esa fecha.

---

## Ejercicio 9. Operaciones con fechas e inmutabilidad

Obtén la fecha actual mediante `LocalDate.now()`.

A continuación:

1. Calcula qué fecha será dentro de 30 días.
2. Calcula qué fecha fue hace 30 días.
3. Muestra las tres fechas.
4. Comprueba si la fecha original ha cambiado después de realizar las operaciones.

---

## Ejercicio 10. Simulador de dados

Desarrolla un programa que simule el lanzamiento de dos dados de seis caras.

El programa debe:

1. Crear un objeto `Random`.
2. Generar un número aleatorio entre 1 y 6 para cada dado.
3. Mostrar el resultado de cada dado.
4. Calcular y mostrar la suma de ambos resultados.
5. Indicar si se ha obtenido una pareja de valores iguales.

---

# Preguntas de comprensión

Responde a las siguientes preguntas sin ejecutar los programas.

### 1. Creación de objetos

¿Cuántos objetos se crean en el siguiente fragmento?

```java
Random first = new Random();
Random second = new Random();
Random third = first;
```

### 2. Métodos estáticos

¿Cuál de las siguientes instrucciones utiliza un método estático?

```java
random.nextInt(10);
Math.random();
today.getYear();
LocalDate.now();
```

### 3. Campos

¿Cuál de las siguientes instrucciones accede a un campo estático?

```java
point.x;
point.y;
Math.PI;
```

### 4. Constructores

¿Qué diferencia existe entre estas dos instrucciones?

```java
Random random = new Random();
LocalDate date = LocalDate.now();
```

### 5. Referencias

¿Qué sucede al ejecutar el siguiente código?

```java
Point first = new Point(10, 20);
Point second = first;

second.x = 50;

IO.println(first.x);
```