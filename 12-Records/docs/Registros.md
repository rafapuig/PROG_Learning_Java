# Tema 12. Registros en Java (Records)

## 1. Introducción

Hasta ahora hemos trabajado con variables para almacenar información y con arrays para almacenar varios datos del mismo tipo.

Sin embargo, cuando queremos representar información sobre una misma entidad, podemos encontrarnos con un problema: necesitamos almacenar datos de diferentes tipos que están relacionados entre sí.

Por ejemplo, para representar a un alumno podríamos necesitar:

- Su nombre (`String`).
- Su edad (`int`).
- Su nota media (`double`).
- Si está matriculado (`boolean`).

Una posibilidad sería utilizar cuatro variables independientes:

```java
String name = "María";
int age = 19;
double average = 8.75;
boolean enrolled = true;
```

El problema aparece cuando queremos representar varios alumnos. Tendríamos que declarar muchas variables y mantenerlas relacionadas manualmente.

Java proporciona una construcción denominada **registro (`record`)** que permite agrupar varios datos relacionados en una única estructura.

## 2. Declaración de un registro

Un registro se declara mediante la palabra reservada `record`.

Su sintaxis general es:

```java
record NombreRegistro(tipo1 componente1, tipo2 componente2, ...) {}
```

Por ejemplo, podemos definir un registro para representar alumnos:

```java
record Student(String name, int age, double average) {}
```

Esta declaración define un nuevo tipo de dato llamado `Student` que agrupa tres componentes:

| Componente | Tipo | Significado |
|---|---|---|
| `name` | `String` | Nombre del alumno |
| `age` | `int` | Edad del alumno |
| `average` | `double` | Nota media |

Cada componente tiene un nombre y un tipo de dato.

Los componentes se declaran entre paréntesis y separados por comas.

El cuerpo del registro aparece entre llaves. Inicialmente estará vacío.

### 2.1. Dónde declarar un registro

Podemos declarar un registro fuera de la clase principal, en el mismo archivo:

```java
record Student(String name, int age, double average) {}

void main() {
    // Programa principal
}
```

También podemos declararlo dentro de una clase.

Para nuestros primeros programas utilizaremos la primera forma, manteniendo la declaración del registro separada del código principal.

## 3. Crear registros

Una vez declarado un registro, podemos crear variables de ese tipo, igual que hacemos con los demás tipos de datos.

Para crear un registro utilizamos su nombre seguido de los valores de sus componentes entre paréntesis.

Por ejemplo:

```java
record Student(String name, int age, double average) {}

void main() {
    Student student = new Student("María", 19, 8.75);
}
```

La expresión:

```java
new Student("María", 19, 8.75)
```

crea un registro con los siguientes valores:

- `name`: `"María"`.
- `age`: `19`.
- `average`: `8.75`.

El orden de los valores debe coincidir con el orden en el que se han declarado los componentes.

También podemos crear varios registros:

```java
Student student1 = new Student("María", 19, 8.75);
Student student2 = new Student("Pedro", 20, 7.25);
Student student3 = new Student("Ana", 18, 9.50);
```

Cada variable representa un registro diferente.

## 4. Acceder a los componentes

Para consultar el valor de un componente utilizamos su nombre seguido de paréntesis.

Por ejemplo:

```java
record Student(String name, int age, double average) {}

void main() {
    Student student = new Student("María", 19, 8.75);

    IO.println(student.name());
    IO.println(student.age());
    IO.println(student.average());
}
```

Resultado:

```text
María
19
8.75
```

Los accesos a los componentes se realizan mediante métodos cuyo nombre coincide con el nombre del componente.

Observa que escribimos:

```java
student.name()
```

y no:

```java
student.name
```

Los componentes de un registro no se consultan directamente como si fueran variables.

### 4.1. Utilizar los componentes en expresiones

Los valores obtenidos pueden utilizarse en cualquier expresión compatible con su tipo.

Por ejemplo:

```java
record Student(String name, int age, double average) {}

void main() {
    Student student = new Student("María", 19, 8.75);

    if (student.average() >= 5) {
        IO.println(student.name() + " ha aprobado.");
    } else {
        IO.println(student.name() + " ha suspendido.");
    }
}
```

También podemos realizar operaciones aritméticas:

```java
double nextAverage = student.average() + 0.5;
```

O utilizar los valores para construir cadenas:

```java
IO.println(
    String.format(
        "%-10s Edad: %2d Nota: %.2f",
        student.name(),
        student.age(),
        student.average()
    )
);
```

## 5. Los registros son inmutables

Una característica importante de los registros es que sus componentes no pueden modificarse una vez creado el registro.

Por ejemplo:

```java
record Student(String name, int age, double average) {}

void main() {
    Student student = new Student("María", 19, 8.75);

    IO.println(student.average());

    // No está permitido:
    // student.average() = 9.0;
}
```

Los valores de los componentes se establecen al crear el registro y no pueden modificarse posteriormente.

Si necesitamos representar al mismo alumno con una nota diferente, debemos crear otro registro:

```java
Student student = new Student("María", 19, 8.75);

Student updatedStudent = new Student(
    student.name(),
    student.age(),
    9.0
);
```

Ahora tenemos dos registros:

- `student` conserva la nota `8.75`.
- `updatedStudent` tiene la nota `9.0`.

Esto significa que no podemos utilizar un registro para ir modificando sus componentes durante la ejecución del programa.

## 6. Arrays de registros

Una de las aplicaciones más interesantes de los registros es utilizarlos como elementos de un array.

Hasta ahora, los arrays nos permitían almacenar varios valores del mismo tipo.

Por ejemplo:

```java
double[] grades = {8.5, 6.75, 9.25};
```

Pero cuando necesitamos almacenar varios datos relacionados de diferentes tipos, podemos utilizar un array de registros.

### 6.1. Declarar un array de registros

Supongamos que queremos almacenar información de varios alumnos.

Primero declaramos el registro:

```java
record Student(String name, int age, double average) {}
```

Después declaramos un array:

```java
Student[] students = new Student[3];
```

Este array puede almacenar tres registros de tipo `Student`.

### 6.2. Inicializar sus elementos

Podemos crear los registros directamente al inicializar el array:

```java
Student[] students = {
    new Student("María", 19, 8.75),
    new Student("Pedro", 20, 7.25),
    new Student("Ana", 18, 9.50)
};
```

También podemos asignar los registros individualmente:

```java
Student[] students = new Student[3];

students[0] = new Student("María", 19, 8.75);
students[1] = new Student("Pedro", 20, 7.25);
students[2] = new Student("Ana", 18, 9.50);
```

Cada posición del array contiene un registro completo.

### 6.3. Acceder a los componentes de un elemento

Para acceder a un componente tenemos que indicar primero la posición del array y después el componente que queremos consultar.

Por ejemplo:

```java
IO.println(students[0].name());
IO.println(students[0].average());
```

También podemos utilizar los valores en expresiones:

```java
if (students[1].average() >= 5) {
    IO.println("El segundo alumno ha aprobado.");
}
```

Observa la estructura:

```java
students[1].average()
```

- `students[1]` selecciona el segundo registro.
- `.average()` obtiene su nota media.

## 7. Recorrer arrays de registros

Podemos recorrer un array de registros utilizando los mismos bucles que conocemos.

Por ejemplo, para mostrar todos los alumnos:

```java
record Student(String name, int age, double average) {}

void main() {
    Student[] students = {
        new Student("María", 19, 8.75),
        new Student("Pedro", 20, 7.25),
        new Student("Ana", 18, 9.50)
    };

    for (int i = 0; i < students.length; i++) {
        IO.println(students[i].name());
    }
}
```

Resultado:

```text
María
Pedro
Ana
```

También podemos mostrar todos sus datos:

```java
for (int i = 0; i < students.length; i++) {
    Student student = students[i];

    IO.println(
        String.format(
            "%-10s Edad: %2d Nota: %.2f",
            student.name(),
            student.age(),
            student.average()
        )
    );
}
```

Resultado:

```text
María      Edad: 19 Nota: 8.75
Pedro      Edad: 20 Nota: 7.25
Ana        Edad: 18 Nota: 9.50
```

### 7.1. Calcular valores a partir de los registros

Podemos utilizar los componentes de los registros para realizar cálculos.

Por ejemplo, calcular la nota media de todos los alumnos:

```java
double sum = 0;

for (int i = 0; i < students.length; i++) {
    sum += students[i].average();
}

double average = sum / students.length;

IO.println("Nota media del grupo: " + average);
```

También podemos contar cuántos alumnos han aprobado:

```java
int approved = 0;

for (int i = 0; i < students.length; i++) {
    if (students[i].average() >= 5) {
        approved++;
    }
}

IO.println("Alumnos aprobados: " + approved);
```

O buscar al alumno con la nota más alta:

```java
int bestIndex = 0;

for (int i = 1; i < students.length; i++) {
    if (students[i].average() > students[bestIndex].average()) {
        bestIndex = i;
    }
}

IO.println("Mejor alumno: " + students[bestIndex].name());
IO.println("Nota: " + students[bestIndex].average());
```

## 8. Registros con otros tipos de datos

Los registros no están limitados a almacenar cadenas y números.

Sus componentes pueden ser de cualquier tipo de dato, incluidos otros tipos que ya conocemos.

Por ejemplo, podemos representar productos:

```java
record Product(String name, double price, int stock) {}
```

Y almacenar varios productos:

```java
Product[] products = {
    new Product("Teclado", 29.95, 12),
    new Product("Ratón", 15.50, 25),
    new Product("Monitor", 189.99, 5)
};
```

Podemos calcular el valor total del inventario:

```java
double total = 0;

for (int i = 0; i < products.length; i++) {
    total += products[i].price() * products[i].stock();
}

IO.println(
    String.format("Valor del inventario: %.2f euros", total)
);
```

También podemos utilizar arrays como componentes de un registro:

```java
record Exam(String subject, double[] grades) {}
```

En este caso, cada registro contiene el nombre de una asignatura y un array de notas.

Por ejemplo:

```java
Exam exam = new Exam(
    "Programación",
    new double[]{7.5, 8.0, 9.0}
);
```

Podemos acceder al array de notas:

```java
for (int i = 0; i < exam.grades().length; i++) {
    IO.println(exam.grades()[i]);
}
```

**Importante:** aunque los componentes de un registro no se pueden reasignar, si uno de ellos es un array, el contenido de ese array sí puede modificarse. La inmutabilidad del registro no convierte automáticamente en inmutables los datos almacenados dentro de sus componentes.

## 9. Representación de registros como cadenas

Java proporciona automáticamente una representación textual de los registros.

Podemos obtenerla utilizando `toString()`:

```java
record Student(String name, int age, double average) {}

void main() {
    Student student = new Student("María", 19, 8.75);

    IO.println(student);
    IO.println(student.toString());
}
```

Resultado:

```text
Student[name=María, age=19, average=8.75]
Student[name=María, age=19, average=8.75]
```

Esto resulta útil para mostrar rápidamente todos los componentes de un registro durante las pruebas de nuestros programas.

Sin embargo, cuando queremos controlar el aspecto de la información que mostramos, es preferible utilizar `String.format()`:

```java
IO.println(
    String.format(
        "%-10s | %2d años | Nota: %.2f",
        student.name(),
        student.age(),
        student.average()
    )
);
```

Resultado:

```text
María      | 19 años | Nota: 8.75
```

## 10. Características importantes de los registros

Conviene recordar las siguientes características:

- Se declaran mediante la palabra reservada `record`.
- Permiten agrupar componentes de diferentes tipos.
- Cada componente tiene un nombre y un tipo.
- Se crean utilizando `new` y proporcionando los valores de sus componentes.
- Se accede a sus componentes mediante métodos con el mismo nombre que estos.
- Los componentes no pueden modificarse una vez creado el registro.
- Pueden utilizarse como elementos de arrays.
- Pueden contener componentes que sean arrays u otros tipos de datos.
- Java genera automáticamente una representación textual del registro mediante `toString()`.

## 11. Resumen

Los registros permiten agrupar varios datos relacionados en una única estructura.

Su principal utilidad en nuestros programas es representar entidades que necesitan almacenar información de diferentes tipos.

Por ejemplo:

```java
record Student(String name, int age, double average) {}
```

Podemos crear un registro:

```java
Student student = new Student("María", 19, 8.75);
```

Consultar sus componentes:

```java
IO.println(student.name());
IO.println(student.age());
IO.println(student.average());
```

Y almacenar varios registros en un array:

```java
Student[] students = {
    new Student("María", 19, 8.75),
    new Student("Pedro", 20, 7.25),
    new Student("Ana", 18, 9.50)
};
```

Los registros nos permiten trabajar con datos más estructurados sin necesidad de utilizar todavía las herramientas y conceptos de programación orientada a objetos que estudiaremos más adelante.