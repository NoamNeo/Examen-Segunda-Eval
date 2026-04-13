import java.util.Scanner;

public class Carrito {
    private static final Scanner usrInput = new Scanner(System.in);
    private int numItemParaDescuento;
    private int cantidadDescuento;
    private Producto[] productos;

    public Carrito(int numItemParaDescuento, int cantidadDescuento) {
        this.numItemParaDescuento = numItemParaDescuento;
        this.cantidadDescuento = cantidadDescuento;
        clampCantDescuento();
        clampNumItemDescuento();
    }

    private void clampCantDescuento() {
        if (this.cantidadDescuento < 5) {
            System.out.println("Valor inválido para Cantidad de Descuento. Nuevo valor: 5");
            this.cantidadDescuento = 5;
        }
        if (this.cantidadDescuento > 25) {
            System.out.println("Valor inválido para Cantidad de Descuento. Nuevo valor: 25");
        }
    }

    private void clampNumItemDescuento() {
        if (this.numItemParaDescuento < 2) {
            System.out.println("Valor inválido para Número de Ítems para descuento. Nuevo valor: 2");
            this.numItemParaDescuento = 2;
        }
        if (this.numItemParaDescuento > 10) {
            System.out.println("Valor inválido para Número de Ítems para descuento. Nuevo valor: 10");
            this.numItemParaDescuento = 10;
        }
    }

    public void gestionarProducto(String nombre, int cantidad) {
        if (existeProducto(nombre)) {
            setCantidad(nombre, cantidad);
        } else {
            System.out.println(nombre + ": colocamos " + cantidad + " en el carrito");
            System.out.println("¿Cual es el precio del nuevo producto?" + " (" + nombre + "):");
            double precio = usrInput.nextDouble();
            anhadirProductoNuevo(new Producto(nombre, cantidad, precio));
        }
    }

    private boolean existeProducto(String nombre) {
        if (productos == null) {
            // Si no hay elementos en el carrito aún devolvemos falso
            return false;
        }
        for (Producto iProducto : productos) {
            if (iProducto.getNombre().equals(nombre)) {
                // Si econtramos un producto con el mismo nombre dentro del carrito devolvemos
                // falso
                return true;
            }
        }
        // Si no econtramos ningún producto con el mimso nombre devolvemos falso
        return false;
    }

    private void setCantidad(String nombre, int cantidad) {
        for (Producto iProducto : productos) {
            if (iProducto.getNombre().equals(nombre)) {
                iProducto.setCantidad(cantidad);
            }
        }
    }

    private void anhadirProductoNuevo(Producto nuevoProducto) {
        if (productos == null) {
            productos = new Producto[1];
            productos[0] = nuevoProducto;
        } else {
            int newLength = productos.length + 1;
            Producto[] buffer = new Producto[newLength];
            for (int i = 0; i < productos.length; i++) {
                buffer[i] = productos[i];
            }
            buffer[newLength - 1] = nuevoProducto;
            this.productos = buffer;
        }
    }

    public void verCarrito() {
        double precioTotCarrito = 0;
        for (Producto iProducto : productos) {
            double precioTot = iProducto.getCantidad() * iProducto.getPrecioPorUnidad();
            double precioDescuento = getPrecioConDescuento(iProducto.getCantidad(), precioTot);
            precioTotCarrito += precioDescuento;
            System.out.println(iProducto.getNombre() + ", " + iProducto.getCantidad() + " unidades a "
                    + iProducto.getPrecioPorUnidad() + " euros. Precio total: " + precioTot
                    + ". Precio total con descuento: " + precioDescuento);
        }
        System.out.println("Coste total: " + precioTotCarrito);
    }

    private double getPrecioConDescuento(int cantidad, double precioTot) {
        if (cantidad >= this.numItemParaDescuento) {
            double precioDescontado = (((100 - (double) this.cantidadDescuento) / (double) 100) * precioTot);
            return precioDescontado;
        }
        return precioTot;
    }
}
