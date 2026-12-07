# Ejercicios: La clase LocalDate

## Ejercicio 1. La fecha de hoy

Escribe un programa que obtenga la fecha actual utilizando `LocalDate.now()` y la muestre por pantalla.

A continuación, muestra por separado:
- El día del mes.
- El número del mes.
- El año.

## Ejercicio 2. Una fecha especial

Crea un objeto `LocalDate` que represente la fecha de tu cumpleaños.

Muestra por pantalla la fecha completa y sus tres componentes: día, mes y año.

No utilices `LocalDate.now()`: construye la fecha indicando sus valores mediante `LocalDate.of()`.

## Ejercicio 3. Datos de una fecha

Crea tres fechas correspondientes a:
- El primer día del año 2026.
- El último día del año 2026.
- El día de Navidad de 2026.

Muestra las tres fechas por pantalla.

## Ejercicio 4. ¿Cuántos días después?

Obtén la fecha actual y calcula qué fecha será:
- Dentro de 7 días.
- Dentro de 30 días.
- Dentro de 100 días.

Muestra la fecha actual y las tres fechas calculadas.

## Ejercicio 5. Mirando al pasado

Crea un objeto `LocalDate` que represente el día 1 de enero de 2026.

A partir de esa fecha, calcula y muestra:
- La fecha correspondiente a 10 días antes.
- La fecha correspondiente a 30 días antes.
- La fecha correspondiente a 365 días antes.

## Ejercicio 6. Una fecha de entrega

Imagina que tienes que entregar un trabajo el día 15 de diciembre de 2026.

Crea un objeto `LocalDate` para representar esa fecha.

A partir de ella, calcula:
- La fecha que corresponde a 7 días antes de la entrega.
- La fecha que corresponde a 3 días antes de la entrega.
- La fecha que corresponde a 14 días después de la entrega.

Muestra los resultados con mensajes descriptivos.

## Ejercicio 7. El próximo cumpleaños

Crea un objeto `LocalDate` que represente la fecha de tu próximo cumpleaños, suponiendo que será el 20 de marzo de 2027.

A partir de esa fecha, calcula:
- La fecha de una semana antes.
- La fecha de dos semanas después.
- La fecha de un mes después.

Muestra todas las fechas por pantalla.

**Pista:** Para sumar meses puedes utilizar `plusMonths()`.

## Ejercicio 8. Planificando unas vacaciones

Unas vacaciones comienzan el 1 de agosto de 2026 y duran 15 días.

Crea un objeto `LocalDate` para representar el primer día de las vacaciones.

Calcula y muestra:
- La fecha de comienzo.
- La fecha que corresponde a 15 días después.
- La fecha que corresponde a 7 días antes del comienzo.
- La fecha que corresponde a un mes después del comienzo.

## Ejercicio 9. Preparando un calendario

Una actividad comienza el 10 de septiembre de 2026.

Crea un objeto `LocalDate` con esa fecha y calcula las fechas correspondientes a:
- Un día después.
- Una semana después.
- Dos semanas después.
- Un mes después.
- Tres meses después.
- Un año después.

Muestra todas las fechas, indicando qué operación has realizado en cada caso.

## Ejercicio 10. Una fecha de referencia

Crea un objeto `LocalDate` que represente el 1 de enero de 2000.

A partir de esa fecha, calcula y muestra:
- La fecha correspondiente a 100 días después.
- La fecha correspondiente a 1.000 días después.
- La fecha correspondiente a 10.000 días después.
- La fecha correspondiente a 20 años después.

Observa cómo `LocalDate` permite realizar operaciones con fechas sin tener que preocuparse por la duración de los meses o los años bisiestos.