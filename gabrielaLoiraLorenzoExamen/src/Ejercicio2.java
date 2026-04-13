import java.util.Random;

/*
 * Esta clase ejecuta los métodos
 */
public class Ejercicio2 {

    public static void main(String[] args) {

        /*
         * EJERCICIO 2.
         *
         * TAREA 1:
         * Crea una clase llamada Jugador. La clase tiene los atributos
         * - nombre (String)
         * - equipo (String)
         * - goles (int).
         *
         * Crea un constructor para crear un jugador con nombre y equipo
         * (los jugadores recién creados comienzan con 0 goles)
         * Crea getters para los tres parámetros, y un métod "meteGol()" que:
         * - Aumente el número de goles del jugador en 1
         * - Imprima que ha metido gol - "Pepe del Barcelona ha metido gol!"
         * - Diga cuantos goles lleva en total - "Pepe del Barcelona lleva 10 goles!"
         *
         * TAREA 2 En este main, crea un jugador:
         * Jugador pepe = new Jugador("Pepe", "Liceo LP FC");
         *
         * TAREA 3 Genera un número aleatorio entre 1 y 10. Úsalo para hacer un bucle
         * que se ejecute ese número de veces -
         * (que vaya desde 0 a ese número). En cada iteración del bucle haz que el
         * jugador meta un gol.
         */

        Jugador pepe = new Jugador("Pepe", "Liceo LP FC");

        Random rand = new Random();
        for (int i = 0; i < rand.nextInt(1, 11); i++) {
            pepe.meteGol();
        }
    }

}
