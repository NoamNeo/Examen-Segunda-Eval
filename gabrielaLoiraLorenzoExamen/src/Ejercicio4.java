import java.util.Scanner;

/*
 * Esta clase ejecuta los métodos
 */
public class Ejercicio4 {

    public static void main(String[] args) {

        /*
         * EJERCICIO 4
         *
         * TAREA 1:
         * Crea una clase llamada Dado. La clase tiene un único atributo numeroDeCaras.
         * Usaremos esta clase para
         * representar dados de diferente número de caras (guardamos en una variable el
         * número de caras).
         *
         * Implementa un constructor que recibe el número de caras, y crea el dado con
         * el número de caras que se pidan.
         * Implementa un segundo constructor que NO recibe nada, y crea el dado con 6
         * caras.
         *
         * TAREA 2:
         * Añade un métod "tirarDado()" que nos devuelve un int con el resultado de una
         * tirada del dado en función del número de caras.
         * Por ejemplo, si tenemos un dado de 10 caras y llamamos a tirarDado(), nos
         * devuelve un entero entre 1 y 10; si volvemos
         * a llamar a tirarDado nos devuelve un nuevo número entre 1 y 10. Cada llamada
         * a tirarDado genera su propio resultado.
         *
         * TAREA 3
         * En este main simularemos tiradas de dados de d&d 3rd edition:
         * - Un hacha a dos manos hace de daño 1 dado de 12 caras.
         * - Una espada larga hace de daño 1 dado de 8 caras.
         * - Un espadón hace daño de 2 dados de 6 caras.
         *
         * Primero, crea los dados necesarios (de 6 caras sólo hace falta uno, con
         * tirarlo 2 veces ya tendríamos el resultado).
         *
         * Después, pide al usuario qué arma usar: hacha a dos manos, espada larga o
         * espadón
         * (puedes por comodidad asignarles números:
         * "Usas espada larga (1), hacha (2) o espadón (3)?").
         * Recuerda guardar la elección del usuario para luego tirar los dados que
         * correspondan a su arma.
         * Si el usuario selecciona cualquier otro arma (por ejemplo, 4), su daño será 1
         * dado de 6.
         *
         * Pide también al usuario cuántos ataques va a hacer. Si nos da un número menor
         * que 1, hacemos 1 ataque.
         *
         * Utilizando un bucle, haz el número de ataques solicitado. En cada iteración
         * del bucle:
         * - Imprime "Tirando los dados".
         * - Tira los dados necesarios
         * - Imprime "En esta tirada has hecho" + el daño que haya hecho.
         * Antes de finalizar el métod, muestra "El daño total que has hecho es: " + el
         * daño total (la suma del daño de todas las tiradas).
         *
         * EJEMPLO DE RESULTADO
         * Usas hacha (1), espada (2) o espadón (3)?
         * 1
         * ¿Cuantos ataques quieres hacer?
         * 2
         * En esta tirada has hecho 1
         * En esta tirada has hecho 4
         * El daño total que has hecho es: 5
         */

        // Dados
        Dado d12 = new Dado(12);
        Dado d8 = new Dado(8);
        Dado d6 = new Dado();

        Scanner usrInput = new Scanner(System.in);
        System.out.println("Usas hacha(1), espada(2) o espadón (3)?");
        int arma = usrInput.nextInt();
        System.out.println("¿Cuántos ataques quieres hacer?");
        int numAtaques = usrInput.nextInt();
        usrInput.close();
        numAtaques = (numAtaques < 1) ? 1 : numAtaques;

        int total = 0;
        for (int i = 0; i < numAtaques; i++) {
            int danho;
            switch (arma) {
                case 1:
                    danho = d12.tirarDado();
                    break;
                case 2:
                    danho = d8.tirarDado();
                    break;
                case 3:
                    danho = d6.tirarDado() + d6.tirarDado();
                    break;
                default:
                    danho = d6.tirarDado();
                    break;
            }
            System.out.println("Esta tirada has hecho " + danho);
            total += danho;
        }
        System.out.println("El daño total que has hehco es: " + total);
    }

}
