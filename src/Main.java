import hilos.TareaDocente;
import java.util.ArrayList;
import modelo.Docente;
import modelo.Estudiante;

// RF-01, RF-09, RNF-01, RNF-02, RNF-06, DIS-06
public class Main {
    // RF-01, RF-09, RNF-01, RNF-02, RNF-06, DIS-06
    public static void main(String[] args) {
        ArrayList<Docente> docentes = new ArrayList<>();
        ArrayList<Thread> hilos = new ArrayList<>();

        for (int i = 1; i <= 5; i++) {
            Docente docente = new Docente("Docente " + i);
            for (int j = 1; j <= 30; j++) {
                docente.agregarEstudiante(new Estudiante("estudiante" + j));
            }
            docentes.add(docente);
            TareaDocente tarea = new TareaDocente(docente);
            hilos.add(new Thread(tarea));
        }

        for (Thread h : hilos) {
            h.start();
        }

        for (Thread h : hilos) {
            try {
                h.join();
            } catch (InterruptedException e) {
                System.out.println("Un hilo fue interrumpido.");
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("\nFin del registro de notas.");
    }
}