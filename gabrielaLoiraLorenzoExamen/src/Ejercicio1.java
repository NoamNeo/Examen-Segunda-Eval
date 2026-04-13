/*
 * Esta clase ejecuta los métodos
 */
public class Ejercicio1 {

    private static void imprimirSalida(Cancion cancion) {
        System.out.println("La canción más larga es: " + cancion.getTitulo() + " de " + cancion.getArtista());
    }

    public static void main(String[] args) {

        /*
         * EJERCICIO 1.
         *
         * TAREA 1:
         * Crea una clase llamada Cancion. La clase tiene los atributos
         * - titulo (String)
         * - artista (String)
         * - duracion (int, en segundos).
         *
         * Crea un constructor que reciba los 3 parámetros en dicho orden.
         * Crea getters para dichos parámetros.
         *
         * TAREA 2 En este main, crea 2 canciones. Por ejemplo:
         * Cancion c1 = new Cancion("Larga", "artista 1", 3600);
         * Cancion c2 = new Cancion("Corta", "artista 2", 120);
         *
         * TAREA 3 En este main, compara la longitud de ambas canciones e imprime el
         * título y el artista
         * de la canción más larga.
         *
         * EJEMPLO DE SALIDA:
         * La canción más larga es: Larga de artista 1
         */

        Cancion c1 = new Cancion("Larga", "artista 1", 3600);
        Cancion c2 = new Cancion("Corta", "artista 2", 120);

        if (c1.getDuracion() > c2.getDuracion()) {
            imprimirSalida(c1);
        } else {
            imprimirSalida(c2);
        }
    }

}
