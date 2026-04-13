/*
 * Esta clase ejecuta los métodos
 */
public class Ejercicio3 {

    public static void main(String[] args) {

        /*
         * EJERCICIO 3
         *
         * TAREA 1:
         * Crea una clase llamada Bateria. La clase tiene los atributos:
         * - porcentajeDeCarga (int), nos indica cuanta carga le queda.
         * - minutosTotalesUso (int), nos indica cuantos minutos ha sido usado en total.
         * - minutosTotalesCarga (int), nos indica cuantos minutos ha estado cargando en
         * total.
         *
         * Crea un **constructor** para crear las baterías con la carga inicial que se
         * le pase al constructor, y con 0 minutos de uso y
         * 0 minutos de carga totales.
         *
         * Crea un **métod** "consumirCarga(int minutos)" que:
         * - Imprima "Usando X minutos" con el número de minutos.
         * - Consuma 5% de batería por 20 minutos - consideramos que usarlo 15 minutos
         * no consume, usarlo >=20 y <40 consume 5%
         * - Aumenta el número total de minutos de uso en función de los minutos usados.
         * - Por ejemplo, si usamos la batería 30 minutos:
         * - En 30 minutos hay 1 bloque de 20 minutos - se consume 5% de batería
         * - El tiempo de uso total aumenta en los 30 minutos.
         *
         * Crea un métod "cargar(int minutos)" que:
         * - Imprima "Cargando X  minutos" con el número de minutos.
         * - Recupere un 10% de batería por 5 minutos de carga.
         * - Aumenta el número total de minutos de carga en función de cuanto tiempo se
         * cargue.
         * - Por ejemplo, si cargamos la batería 30 minutos:
         * - En 30 minutos hay 6 bloques de 5 minutos - se carga 6*10% de la batería.
         * - El tiempo de carga total aumenta en los 30 minutos.
         *
         * TAREA 2:
         * Añade getters para el tiempo total de uso, el tiempo total de carga y el
         * porcentaje actual de carga.
         *
         * Añade un métod "mostrarEstado()" que imprima: "Se ha usado la batería X
         * minutos, se ha cargado Y minutos, y
         * le queda un Z% de carga" - siendo X, Y y Z los valores actuales de la batería
         * para esos parámetros.
         *
         * TAREA 3:
         * Asegúrate en la clase de que la carga nunca pueda ser superior a 100 ni
         * inferior a 0.
         * Asegúrate en la clase de que no se puede cargar/usar un número de minutos
         * negativo.
         * Asegúrate de imprimir por pantalla la información correcta de lo que ocurre;
         * por ejemplo,
         * "La batería se ha agotado" cuando se consume demasiada carga,
         * "La batería está cargada al 90%"
         * después de una carga, etc.
         *
         * TAREA 4
         * - En este main, crea una batería con 50% de carga
         * - Usa la batería durante 100 minutos.
         * - Muestra el estado de la batería
         * - Usa la batería durante 1000 minutos.
         * - Muestra el estado de la batería
         * - Carga la batería durante 50 minutos.
         * - Muestra el estado de la batería
         * - Carga la batería durante 100 minutos.
         * - Muestra el estado de la batería
         *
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

        Bateria bateria = new Bateria(50);
        bateria.consumirCarga(100);
        bateria.mostrarEstado();
        bateria.consumirCarga(1000);
        bateria.mostrarEstado();
        bateria.cargar(50);
        bateria.mostrarEstado();
        bateria.cargar(100);
        bateria.mostrarEstado();
    }

}
