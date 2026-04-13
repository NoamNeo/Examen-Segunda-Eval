/*
 *
 */
public class Ejercicio5 {

    public static void main(String[] args) {

        /*
         * EJERCICIO 5
         *
         * Vamos a modelar un carrito de la compra de supermercado donde hay descuentos.
         * Tendremos un carrito y productos.
         *
         * TAREA 1, el Producto:
         * Crea una clase llamada Producto. Tiene los atributos:
         * - nombre (String)
         * - cantidad (int)
         * - precioPorUnidad (double)
         * El constructor recibe los 3 parámetros, y tienes que crear getters para los 3
         * parámetros. También necesitas setter para la cantidad.
         * Asegúrate de que la cantidad sólo puede ser 0 o más; el precio por unidad
         * sólo puede ser 1 o más. En caso de que el
         * constructor o el setter tenga que modificar estos parámetros porque se han
         * pasado parámetros incorrectos, imprime por pantalla
         * un mensaje notificando del nuevo valor.
         *
         * TAREA 2, el Carrito:
         * Crea una clase llamada Carrito. En el Carrito guardamos 3 valores:
         * - Número de items para tener descuento. Tiene que ser positivo entre 2 y 10.
         * Representa al número de copias de un artículo que tenemos
         * que tener para que nos hagan descuento en ese artículo.
         * - La cantidad de descuento. Tiene que ser positivo entr 5 y 25.
         * - Un array de productos.
         * Cuando creamos un carrito nuevo, en el constructor, le pasamos el número de
         * items para tener descuento y la cantidad de descuento.
         * **Asegúrate de garantizar que se cumplen los límites. Si alguien crea un
         * carrito con un descuento de 50%, se lo reducimos a 25.**
         * El constructor del carrito tiene que informar (imprimir) si algún parámetro
         * está fuera de los límites, e imprimir el nuevo valor.
         *
         * TAREA 3, el comportamiento del carrito:
         * Añade un métod "gestionarProducto(String nombre, int cantidad)" que usaremos
         * para añadir/eliminar productos.
         * - Si el producto ya existe en nuestro carrito, simplemente le ponemos la
         * cantidad que le pasemos (no se suma ni se resta la cantidad, sólo se pone).
         * - Consideramos que un producto existe si ya tenemos en el array un Producto
         * con el mismo nombre.
         * - Si el producto no existe:
         * - Solicitamos al usuario que nos indique un precio para el producto.
         * - Creamos el objeto Producto con dicha cantidad, precio y nombre y lo
         * añadimos al array.
         * - Aunque alguna vez coloquemos la cantidad de un producto a 0 NO ES NECESARIO
         * eliminarlo del array, simplemente lo dejamos a 0.
         *
         * TAREA 4, imprimir estado del carrito:
         * Crea un métod "verCarrito()". En dicho métod:
         * - iteramos en un bucle la lista de productos que hay almacenados:
         * - Para cada producto, imprimimos en una línea:
         * - Nombre del producto, cantidad, precio por unidad, precio total y precio con
         * descuento (si no hay descuento, es el precio total. Si hay
         * descuento, es (100-descuento) / 100 * precioTotal).
         * - Por ejemplo, si tenemos un Producto "cola", con 10 unidades a 2 euros cada
         * una, y nuestro carrito está configurado
         * para que si compramos más de 5 unidades haya un 10% de descuento, imprimimos:
         * "cola, 10 unidades a 2 euros. Precio total: 20. Precio total con descuento: 18"
         * .
         * - Además, queremos saber el total que tenemos que pagar (la suma de todos los
         * precios totales con descuento). Así que
         * vamos almacenando la suma de los precios totales con descuento, y al final
         * del métod imprimimos "Coste total: X" con
         * dicho valor.
         *
         * TAREA 5:
         * Usa en el main código a continuación para:
         * - Crea un carrito con mínimo de items para descuento = 5, y descuento del
         * 10%.
         * - Pon 10 unidades de "sobre carta"
         * - Pon 5 unidades de "sobre carta" - recuerda, no se añaden a los que ya hay,
         * se setean a ese valor. Usa la función creada a tal efecto en carrito.
         * - Pon 2 unidades de "boli"
         * - Pon 50 unidades de "folios".
         * CODIGO:
         * Carrito carrito = new Carrito(5, 10);
         * carrito.gestionarProducto("sobre carta", 10);
         * carrito.gestionarProducto("sobre carta", 5);
         * carrito.gestionarProducto("boli", 2);
         * carrito.gestionarProducto("carpetas", 50);
         * carrito.verCarrito();
         *
         * RESULTADO:
         * sobre carta: colocamos 10 en el carrito.
         * ¿Cual es el precio del nuevo producto (sobre carta):
         * -1
         * El precio mínimo por unidad es 1. Seteando a 1.
         * sobre carta: colocamos 5 en el carrito.
         * boli: colocamos 2 en el carrito.
         * ¿Cual es el precio del nuevo producto (boli):
         * 2
         * carpetas: colocamos 50 en el carrito.
         * ¿Cual es el precio del nuevo producto (carpetas):
         * 1,5
         * sobre carta, 5 unidades a 1.0 euros. Precio total: 5.0. Precio total con
         * descuento: 4.5
         * boli, 2 unidades a 2.0 euros. Precio total: 4.0. Precio total con descuento:
         * 4.0
         * carpetas, 50 unidades a 1.5 euros. Precio total: 75.0. Precio total con
         * descuento: 67.5
         * Coste total: 76.0
         */
        Carrito carrito = new Carrito(5, 10);
        carrito.gestionarProducto("sobre carta", 10);
        carrito.gestionarProducto("sobre carta", 5);
        carrito.gestionarProducto("boli", 2);
        carrito.gestionarProducto("carpetas", 50);
        carrito.verCarrito();

    }

}
