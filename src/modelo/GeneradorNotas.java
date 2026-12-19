package modelo;

import java.util.Random;

// RF-02, RF-03, RNF-05, DIS-03
public class GeneradorNotas {
    private Random aleatorio;

    // RNF-05, DIS-03
    public GeneradorNotas() {
        this.aleatorio = new Random();
    }

    // RF-02, RNF-05, DIS-03
    public double generarNota() {
        return aleatorio.nextInt(101) / 10.0;
    }
}