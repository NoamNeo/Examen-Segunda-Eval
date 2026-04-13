public class Producto {
    private String nombre;
    private int cantidad;
    private double precioPorUnidad;

    public Producto(String nombre, int cantidad, double precioPorUnidad) {
        this.nombre = nombre;
        this.cantidad = cantidad;
        clampCantidad();
        this.precioPorUnidad = precioPorUnidad;
        clampPrecioPorUnidad();
    }

    public String getNombre() {
        return nombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getPrecioPorUnidad() {
        return precioPorUnidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
        clampCantidad();
    }

    private void clampCantidad() {
        if (this.cantidad < 0) {
            System.out.println("Cantidad no puede ser negativa. Se pone en 0");
            this.cantidad = 0;
        }
    }

    private void clampPrecioPorUnidad() {
        if (this.precioPorUnidad < 1) {
            System.out.println("Precio Por Unidad no puede ser menor que 1. Se pone en 1");
            this.precioPorUnidad = 1;
        }
    }
}
