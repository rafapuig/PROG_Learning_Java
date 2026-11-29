# Ejercicios: generación de números aleatorios con Math.random()

## Nivel 1. Generación de números aleatorios

### Ejercicio 1. Número aleatorio

Genera un número decimal aleatorio entre 0.0 y 1.0 y muéstralo por pantalla.

### Ejercicio 2. Números del 0 al 9

Genera un número entero aleatorio entre 0 y 9, ambos incluidos.

Muestra el resultado por pantalla.

### Ejercicio 3. Números del 1 al 100

Genera un número entero aleatorio entre 1 y 100, ambos incluidos.

Muestra el resultado por pantalla.

### Ejercicio 4. Intervalo personalizado

Solicita al usuario dos números enteros: un mínimo y un máximo.

Genera un número entero aleatorio comprendido entre ambos límites, incluidos.

### Ejercicio 5. Temperatura aleatoria

Genera una temperatura decimal aleatoria entre 15 y 30 grados.

Muestra la temperatura obtenida.

### Ejercicio 6. Precio aleatorio

Genera un precio decimal aleatorio entre 10 y 100 euros.

Redondea el resultado a dos decimales utilizando `Math.round()` y muestra el precio.

## Nivel 2. Condicionales y números aleatorios

### Ejercicio 7. Lanzamiento de un dado

Simula el lanzamiento de un dado de seis caras.

Genera un número aleatorio entre 1 y 6 y muestra el resultado.

Indica también si ha salido un número par o impar.

### Ejercicio 8. Lanzamiento de una moneda

Simula el lanzamiento de una moneda.

Genera un número aleatorio que permita obtener dos resultados:

- 0: Cara.
- 1: Cruz.

Muestra el resultado correspondiente.

### Ejercicio 9. Clasificación aleatoria

Genera una puntuación entera aleatoria entre 0 y 100.

Clasifica el resultado según los siguientes criterios:

- Menos de 50: Suspenso.
- Desde 50 hasta 69: Aprobado.
- Desde 70 hasta 89: Notable.
- Desde 90 hasta 100: Sobresaliente.

### Ejercicio 10. Piedra, papel o tijera

Crea una versión sencilla del juego piedra, papel o tijera.

Solicita al usuario que elija:

- 1: Piedra.
- 2: Papel.
- 3: Tijera.

Genera aleatoriamente la elección del ordenador.

Muestra ambas elecciones y determina quién gana siguiendo las reglas del juego.

Si ambos eligen lo mismo, se produce un empate.

## Nivel 3. Bucles y simulaciones

### Ejercicio 11. Diez lanzamientos de un dado

Simula diez lanzamientos de un dado de seis caras.

Muestra el resultado de cada lanzamiento indicando su número de orden.

### Ejercicio 12. Lanzamientos hasta obtener un seis

Simula lanzamientos sucesivos de un dado hasta que aparezca un seis.

Muestra el resultado de cada lanzamiento y, al finalizar, indica cuántos lanzamientos han sido necesarios.

### Ejercicio 13. Contar caras y cruces

Simula 100 lanzamientos de una moneda.

Cuenta cuántas veces aparece cara y cuántas veces aparece cruz.

Al finalizar, muestra ambos resultados.

### Ejercicio 14. Contar resultados de un dado

Simula 100 lanzamientos de un dado de seis caras.

Cuenta cuántas veces aparece un número par y cuántas veces aparece un número impar.

Al finalizar, muestra ambas cantidades.

### Ejercicio 15. Número de intentos

Genera un número aleatorio entre 1 y 100.

El usuario debe intentar adivinarlo.

Después de cada intento, el programa indicará si el número buscado es mayor o menor que el introducido.

El juego terminará cuando el usuario acierte.

Al finalizar, muestra el número de intentos realizados.

### Ejercicio 16. Simulación de una carrera

Dos corredores participan en una carrera.

En cada turno, cada corredor avanza una distancia aleatoria entre 1 y 10 metros.

La carrera termina cuando alguno alcanza o supera los 100 metros.

Muestra el avance de ambos corredores en cada turno e indica quién gana.

Si ambos alcanzan la meta en el mismo turno, considera que se produce un empate.

## Nivel 4. Simulaciones y problemas avanzados

### Ejercicio 17. Encontrar un número especial

Genera números enteros aleatorios entre 1 y 100 hasta encontrar el número 50.

Muestra cada número generado y cuenta cuántos intentos han sido necesarios.

Al finalizar, muestra el número total de intentos.

### Ejercicio 18. Probabilidad de obtener dos seises

Simula 1000 lanzamientos de dos dados.

En cada simulación, lanza ambos dados y comprueba si los dos han obtenido un seis.

Cuenta cuántas veces ocurre.

Al finalizar, calcula el porcentaje de veces que se han obtenido dos seises.

### Ejercicio 19. Ruleta

Simula una ruleta con números del 0 al 36.

Solicita al usuario que apueste por un número entre 0 y 36.

Genera el resultado de la ruleta y muestra si el usuario ha ganado o perdido.

Si gana, muestra un mensaje indicando que ha acertado el número.

### Ejercicio 20. Simulación de una población

Una población comienza con 100 individuos.

En cada generación, cada individuo tiene una probabilidad del 50 % de reproducirse y generar un nuevo individuo.

Simula 10 generaciones.

En cada generación, calcula cuántos individuos nuevos aparecen y actualiza el tamaño de la población.

Muestra el número de individuos al finalizar cada generación.

**Nota:** Para simplificar, considera que cada individuo tiene una única oportunidad de reproducirse en cada generación y que los nuevos individuos no se reproducen hasta la generación siguiente.