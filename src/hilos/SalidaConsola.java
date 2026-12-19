package hilos;

// RF-08, RNF-03, RNF-04, DIS-05
public class SalidaConsola {
    // RF-08, RNF-03, RNF-04, DIS-05
    public static synchronized void imprimir(String texto) {
        System.out.print(texto);
    }
}