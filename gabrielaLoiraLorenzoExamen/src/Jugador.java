public class Jugador {
    private String nombre;
    private String equipo;
    private int goles;

    public Jugador(String nombre, String equipo) {
        this.nombre = nombre;
        this.equipo = equipo;
        goles = 0;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEquipo() {
        return equipo;
    }

    public int getGoles() {
        return goles;
    }

    public void meteGol() {
        this.goles++;
        imprimirGol();
    }

    private void imprimirGol() {
        System.out.println(this.nombre + " del " + this.equipo + " ha metido gol!");
        System.out.println(this.nombre + "del " + this.equipo + " lleva " + this.goles + " goles!");
    }
}
