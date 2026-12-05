# Ejercicios: Generación de números aleatorios con Random

## Ejercicio 1. Número aleatorio

Crea un programa que genere un número entero aleatorio entre 1 y 100, ambos incluidos.

Muestra el número por pantalla.

Ejemplo:

```text
Número generado: 47
```

## Ejercicio 2. Lanzamiento de un dado

Simula el lanzamiento de un dado de seis caras.

Muestra el resultado obtenido y comprueba si ha salido un número par o impar.

Ejemplo:

```text
Resultado del dado: 4
El resultado es par.
```

## Ejercicio 3. Lanzamiento de una moneda

Simula el lanzamiento de una moneda.

El resultado debe ser aleatoriamente `Cara` o `Cruz`.

Muestra el resultado por pantalla.

Ejemplo:

```text
Resultado: Cara
```

## Ejercicio 4. Número dentro de un intervalo

Solicita al usuario dos números enteros: un mínimo y un máximo.

Genera un número aleatorio comprendido entre ambos límites, incluidos.

Muestra el resultado.

**Condición:** el programa debe comprobar que el mínimo no sea mayor que el máximo.

Ejemplo:

```text
Introduce el valor mínimo: 10
Introduce el valor máximo: 20
Número generado: 16
```

## Ejercicio 5. Números aleatorios decimales

Genera cinco números decimales aleatorios comprendidos entre 0 y 10.

Muestra cada número con dos decimales.

Al terminar, muestra también la suma y la media de los cinco valores.

Ejemplo:

```text
Números generados:
3.45
8.21
1.76
5.32
9.15

Suma: 27.89
Media: 5.58
```

## Ejercicio 6. Adivinar el número

Genera un número aleatorio entre 1 y 50.

El usuario debe intentar adivinarlo.

Después de cada intento, el programa indicará:

- `El número buscado es mayor.` si el número introducido es menor.
- `El número buscado es menor.` si es mayor.
- `¡Correcto!` si ha acertado.

Cuando acierte, muestra el número de intentos realizados.

Ejemplo:

```text
Adivina el número: 25
El número buscado es mayor.

Adivina el número: 38
El número buscado es menor.

Adivina el número: 32
¡Correcto!
Número de intentos: 3
```

## Ejercicio 7. Adivinar el número con límite de intentos

Modifica el ejercicio anterior para que el usuario disponga solamente de siete intentos.

Si acierta, muestra un mensaje de felicitación.

Si agota los intentos, muestra el número que había generado el programa.

Ejemplo:

```text
Adivina el número (intento 1 de 7): 25
El número buscado es mayor.

Adivina el número (intento 2 de 7): 38
El número buscado es menor.

...

¡Has agotado todos los intentos!
El número secreto era: 32
```

## Ejercicio 8. Simulación de varios dados

Solicita al usuario cuántas veces quiere lanzar un dado.

Simula todos los lanzamientos y muestra:

- El resultado de cada lanzamiento.
- La suma de todos los resultados.
- La media de los resultados.
- El número de veces que ha salido un seis.

Ejemplo:

```text
¿Cuántos lanzamientos quieres realizar? 5

Lanzamiento 1: 4
Lanzamiento 2: 6
Lanzamiento 3: 2
Lanzamiento 4: 6
Lanzamiento 5: 3

Suma total: 21
Media: 4.20
Veces que ha salido un seis: 2
```

## Ejercicio 9. Frecuencia de los resultados

Simula 1.000 lanzamientos de un dado de seis caras.

Utiliza un array de seis posiciones para contar cuántas veces aparece cada resultado.

Al terminar, muestra una tabla como esta:

```text
RESULTADO   FRECUENCIA   PORCENTAJE
------------------------------------
1           168          16.80 %
2           171          17.10 %
3           159          15.90 %
4           174          17.40 %
5           163          16.30 %
6           165          16.50 %
```

Muestra también el porcentaje de aparición de cada resultado.

## Ejercicio 10. Generador de contraseñas

Crea un programa que genere una contraseña aleatoria.

La contraseña debe tener una longitud solicitada al usuario y estar formada por:

- Letras minúsculas.
- Letras mayúsculas.
- Dígitos del 0 al 9.

Utiliza una cadena que contenga todos los caracteres permitidos y selecciona aleatoriamente cada carácter.

Ejemplo:

```text
Longitud de la contraseña: 12
Contraseña generada: aG7mP2kL9xQ4
```

## Ejercicio 11. Generador de matrículas

Genera una matrícula de vehículo formada por:

- Cuatro dígitos aleatorios.
- Tres letras mayúsculas aleatorias.

No deben utilizarse las vocales ni las letras Ñ y Q.

Ejemplo:

```text
Matrícula generada: 4821 BCD
```

## Ejercicio 12. Lotería

Genera seis números aleatorios distintos entre 1 y 49.

Almacena los números en un array y muestra la combinación obtenida.

No se pueden repetir números.

Ejemplo:

```text
Combinación de la lotería:
4 - 12 - 19 - 23 - 37 - 45
```

**Ampliación:** muestra los números ordenados de menor a mayor.

## Ejercicio 13. Bingo

Genera un cartón de bingo de 3 filas y 5 columnas.

Cada posición debe contener un número aleatorio entre 1 y 90.

No puede haber números repetidos en el cartón.

Muestra el cartón con los números alineados en columnas.

Ejemplo:

```text
CARTÓN DE BINGO

 12  45   7  63  21
  3  81  29  14  56
 72  18  39   5  90
```

## Ejercicio 14. Carrera de dados

Simula una carrera entre dos jugadores.

En cada turno, ambos jugadores lanzan un dado y suman el resultado a su puntuación.

Gana el primero que alcance o supere los 30 puntos.

Muestra el resultado de cada turno y la puntuación acumulada.

Ejemplo:

```text
TURNO 1
Jugador 1: 5 (Total: 5)
Jugador 2: 3 (Total: 3)

TURNO 2
Jugador 1: 6 (Total: 11)
Jugador 2: 4 (Total: 7)
```

Al terminar, muestra quién ha ganado.

## Ejercicio 15. Piedra, papel o tijera

Implementa el juego de piedra, papel o tijera.

El usuario introduce una de las tres opciones y el ordenador selecciona una aleatoriamente.

Muestra las elecciones y determina el resultado:

- Victoria del usuario.
- Victoria del ordenador.
- Empate.

Permite jugar varias rondas y lleva la cuenta de las victorias de ambos participantes y de los empates.

Ejemplo:

```text
Elige una opción:
1. Piedra
2. Papel
3. Tijera

Tu elección: Piedra
Elección del ordenador: Tijera

¡Has ganado!
```

## Ejercicio 16. Simulación de una ruleta

Simula una ruleta con números del 0 al 36.

Solicita al usuario un número y genera un resultado aleatorio.

Indica si ha acertado y muestra también el color del resultado:

- El 0 es verde.
- Los números rojos y negros siguen la distribución habitual de la ruleta europea.

Ejemplo:

```text
Introduce el número al que quieres apostar: 17

Número obtenido: 17
Color: Rojo

¡Has acertado!
```

**Ampliación:** permite apostar a rojo o negro, además de a un número concreto.

## Ejercicio 17. Generación de una matriz aleatoria

Crea una matriz de 5 filas y 5 columnas.

Rellénala con números aleatorios entre 1 y 100.

Después calcula y muestra:

- La suma de todos los elementos.
- El valor máximo.
- El valor mínimo.
- La suma de cada fila.
- La suma de cada columna.
- La suma de la diagonal principal.

Ejemplo:

```text
MATRIZ GENERADA

 12  45   7  63  21
  3  81  29  14  56
 72  18  39   5  90
 22  67  11  34  48
 55  16  83  27  40

Suma total: 862
Valor máximo: 90
Valor mínimo: 3
```

## Ejercicio 18. Campo de minas

Crea un tablero de 8 filas y 8 columnas.

Coloca aleatoriamente 10 minas en distintas posiciones.

Utiliza una matriz de tipo `boolean` para representar el tablero:

- `true` indica que hay una mina.
- `false` indica que la posición está libre.

Comprueba que no se coloquen dos minas en la misma posición.

Al terminar, muestra el tablero utilizando `*` para las minas y `-` para las posiciones libres.

Ejemplo:

```text
CAMPO DE MINAS

- - - - - - - -
- - * - - - - -
- - - - - * - -
- * - - - - - -
- - - - - - - -
- - - * - - - -
- - - - - - - -
* - - - - - - -
```

## Ejercicio 19. Simulación de una población

Simula el comportamiento de una población de 100 individuos durante 20 días.

Cada individuo puede estar en uno de estos estados:

- 0: sano.
- 1: infectado.

Inicialmente, todos están sanos excepto uno, elegido aleatoriamente.

En cada día, cada individuo sano tiene un 10 % de probabilidad de infectarse.

Utiliza un array para representar el estado de cada individuo.

Al finalizar cada día, muestra cuántos individuos están sanos y cuántos infectados.

Ejemplo:

```text
DÍA 1
Individuos sanos: 88
Individuos infectados: 12

DÍA 2
Individuos sanos: 77
Individuos infectados: 23
```

**Importante:** los individuos infectados no vuelven a estar sanos y un individuo que se infecta durante un día no puede contagiar a otros hasta el día siguiente.

## Ejercicio 20. Simulación de una carrera

Crea una carrera entre cinco participantes.

Cada participante comienza en la posición 0 y, en cada turno, avanza una distancia aleatoria entre 1 y 6 unidades.

La carrera termina cuando algún participante alcanza o supera la posición 50.

Utiliza un array para almacenar las posiciones de los participantes.

Después de cada turno, muestra las posiciones de todos los participantes.

Ejemplo:

```text
TURNO 1
Participante 1: 4
Participante 2: 2
Participante 3: 6
Participante 4: 3
Participante 5: 5

TURNO 2
Participante 1: 8
Participante 2: 7
Participante 3: 11
Participante 4: 9
Participante 5: 6
```

Al terminar, muestra el ganador.

Si varios participantes alcanzan o superan la meta en el mismo turno, todos deben considerarse ganadores.