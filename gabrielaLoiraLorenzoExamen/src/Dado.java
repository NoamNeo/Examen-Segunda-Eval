import java.util.Random;

public class Dado {
    private static final Random RANDOM = new Random();
    private int numeroDeCaras;

    public Dado(int numeroDeCaras) {
        this.numeroDeCaras = numeroDeCaras;
    }

    public Dado() {
        this.numeroDeCaras = 6;
    }

    public int tirarDado() {
        return RANDOM.nextInt(0, this.numeroDeCaras) + 1;
    }
}
