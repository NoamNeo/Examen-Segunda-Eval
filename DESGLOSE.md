# Ejercicio 1

## Tarea 1

### Clases

- Canción
  - Titulo:String
  - Artista:String
  - Duración:int(en segundos)

#### Métodos

- Constructor(titulo:String, artista:String, duracion:int)
- getters

# Ejercicio 2

## Tarea 1

### Clases

- Jugador
  - nombre:String
  - equipo:String
  - goles:int

#### Métodos

- Constructor(nombre:String, equipo:String)
  - goles a 0
- Getters para los 3 parámetros
- meteGol()
  - Aumenta el número de goles del jugador en 1
  - Imprima: "Pepe del Barcelona ha metido gol!"
  - Imprima: "Pepe del Barcelona lleva 10 goles!"

# Ejercicio 3

## Tarea 1

### Clases

- Bateria
  - porcentajeDeCarga:int (cuanta carga nos queda)
  - minutosTotalesUso:int (cuantos minutos ha sido usado en total)
  - minutosTotalesCarga:int (cuantos minutos ha estado cargando en total)

#### Métodos

- Constructor(cargaInicial:int)
  - 0 minutos de uso
  - 0 minutos de carga totales
- consumirCarga(minutos:int)
  - Imprima: "Usando X minutos"
  - Consuma 5% de batería por 20 minutos:
    - si se usa < 20 minutos no consume, 40 consume 10%
  - Aumenta el tiempo de uso si se ha consumido batería

- cargar(minutos:int)
  - Imprima "Cargando X minutos"
  - Recupere un 10% de batería por 5 minutos de carga
  - Por cada bloque de 5 minutos:
    - aumentas la batería y aumentas el total de minutos de carga
- mostrarEstado()
  - Imprima: "Se ha usado la batería X minutos, se ha cargado Y minutos, y le queda un Z% de carga"

## Salida

         * EJEMPLO DE SALIDA para la tarea 4:
         * Usando 100 minutos
         * Queda 25% de batería
         * Se ha usado la batería 100 minutos, se ha cargado 0 minutos, y le queda un
         * 25% de carga
         * Usando 1000 minutos
         * La carga no puede ser negativa. Se coloca a 0
         * La batería está agotada
         * Se ha usado la batería 1100 minutos, se ha cargado 0 minutos, y le queda un
         * 0% de carga
         * Cargando 50 minutos
         * La batería está cargada al 100%
         * Se ha usado la batería 1100 minutos, se ha cargado 50 minutos, y le queda un
         * 100% de carga
         * Cargando 1000 minutos
         * No se puede cargar más del 100%. Se coloca a 100
         * La batería está cargada al 100%
         * Se ha usado la batería 1100 minutos, se ha cargado 1050 minutos, y le queda
         * un 100% de carga
         */

# Ejercicio 4

## Tarea 1

### Clases

- Dado
  - numeroDeCaras

#### Métodos

- Constructor(numeroDeCaras:int)
  - set(numeroDeCaras)
- Constructor()
  - set(6)

## Tarea 2

### Dado

#### Métodos

- tirarDado():int
  - devuelve un resultado entre 1 a N donde N es el número de caras del dado

## Tarea 3

Vamos a simnular tiradas de daño de armas de d&d 3rd edition

Necesitamos:

- 1d12 : hacha a dos manos
- 1d8 : espada larga
- 2d6 (1d6 pero lanzamos 2 veces) : espadón

### Flujo

1. Pides al usuario qué arma usar (asignar números)

- Espada larga:1, hacha:2, espadón:3

2. Dependiendo de su input usar el arma asignada, default 1d6
3. Pedir cuántas ataca, si < 1 == 1
4. Imprimir:

- "Tirando los dados"
- "En esta tirada has hecho X"
- Al final "El daño total que has hecho es: (total)"

# Ejercicio 5

## Tarea 1

### Clases

- Producto
  - nombre:String
  - cantidad:int
  - precioPorUnidad:double

#### Métodos

- Constructor(nombre:String, cantidad:int, precioPorUnidad:double)
- getters(todo)
- setter(cantidad)

Constraints:

- Cantidad >= 0
- precioPorUnidad >= 1
- Si se intenta poner un valor erroeno imprimir mensaje de error

## Tarea 2

### Clases

Carrito:

- numItemParaDescuento:int
  - Entre 2 y 10
  - Representa en número de items que tenemos que tener para que nos descuenten en ese producto
- cantidadDescuento:int
  - Entre 5 y 25
- productos[]:Producto

#### Métodos

Constructor:

- Carrito(numItemParaDescuento:int, cantidadDescuento:int)

## Tarea 3

### Carrito

#### Métodos

- gestionarProducto(nombre:String, cantidad:int)
  - Usaremos este método para añadir, eliminar productos
  - Si ya existe el prodcuto seteamos la cantidad
  - Si no existe:
    - Solicitamos al usuario el precio para el producto
    - Creamos el producto
    - Añadimos al array
  - Si ponemos la cantidad de un producto a 0 no hace falta eliminarlo del array

## Tarea 4

### Carrito

#### Métodos

- verCarrito()
  - Imprimir por cada producto: "%nombre%, %unidades% unidades a %precioNor% euros. Precio total: %precioTot%. Precio total con descuento: %precioDesc%"
  - El descuento se calcula: (100-descuento) / 100 \* precioTotal
  - Almacenamos todos los precios tot con descuento y los imprimimos: "Coste total: %tot%"
