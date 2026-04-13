public class Bateria {
    private int porcentajeDeCarga;
    private int minutosTotalesUso;
    private int minutosTotalesCarga;

    public Bateria(int cargaInicial) {
        this.porcentajeDeCarga = cargaInicial;
        clampPorcentajeDeCarga();
        this.minutosTotalesUso = 0;
        this.minutosTotalesCarga = 0;
    }

    public void consumirCarga(int minutos) {
        System.out.println("Usando " + minutos + " minutos");
        int consumo = minutos / 20;
        this.porcentajeDeCarga -= 5 * consumo;
        clampPorcentajeDeCarga();
        if (consumo != 0) {
            minutosTotalesUso += minutos;
        }
        if (this.porcentajeDeCarga == 0) {
            System.out.println("La batería se ha agotado");
        } else {
            mostrarBateria();
        }
    }

    public void cargar(int minutos) {
        System.out.println("Cargando " + minutos + " minutos");
        int recarga = minutos / 5;
        this.porcentajeDeCarga += recarga * 10;
        clampPorcentajeDeCarga();
        if (recarga != 0) {
            this.minutosTotalesCarga += minutos;
        }
        mostrarBateria();
    }

    private void mostrarBateria() {
        System.out.println("La batería está cargada al " + this.porcentajeDeCarga + "%");
    }

    private void clampPorcentajeDeCarga() {
        if (this.porcentajeDeCarga > 100) {
            System.out.println("No se puede cargar más del 100%. Se coloca a 100");
            this.porcentajeDeCarga = 100;
        }
        if (this.porcentajeDeCarga < 0) {
            System.out.println("La carga no puede ser negativa. Se coloca a 0");
            this.porcentajeDeCarga = 0;
        }
    }

    public int getPorcentajeDeCarga() {
        return porcentajeDeCarga;
    }

    public int getMinutosTotalesUso() {
        return minutosTotalesUso;
    }

    public int getMinutosTotalesCarga() {
        return minutosTotalesCarga;
    }

    public void mostrarEstado() {
        System.out.println("Se ha usado la batería " + this.minutosTotalesUso + " minutos, se ha cargado "
                + this.minutosTotalesCarga + " minutos, y le queda un " + this.porcentajeDeCarga + "% de carga");
    }
}
