package hilos;

import java.util.Locale;
import modelo.Docente;
import modelo.Estudiante;
import modelo.GeneradorNotas;

// RF-02, RF-03, RF-08, RF-09, RNF-02, DIS-04
public class TareaDocente implements Runnable {
    private Docente docente;
    private GeneradorNotas generador;

    // RF-09, RNF-02, DIS-04
    public TareaDocente(Docente docente) {
        this.docente = docente;
        this.generador = new GeneradorNotas();
    }

    // RF-02, RF-04, RF-05, RF-08, RF-09, RNF-02, DIS-04
    @Override
    public void run() {
        for (Estudiante e : docente.getEstudiantes()) {
            registrarNotas(e);
            e.calcularPromedio();
            e.determinarEstado();
        }
        String tabla = construirTabla();
        SalidaConsola.imprimir(tabla);
    }

    // RF-02, RF-03, RF-10, DIS-04
    public void registrarNotas(Estudiante estudiante) {
        for (int i = 0; i < 10; i++) {
            double nota = generador.generarNota();
            while (nota <= 2.0) {
                docente.incrementarNotasRepetidas();
                nota = generador.generarNota();
            }
            estudiante.agregarNota(nota);
        }
    }

    // RF-06, RF-07, RF-08, RF-10, DIS-04, DIS-07
    public String construirTabla() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n").append(docente.getNombre().toUpperCase()).append("\n");
        sb.append("------------------------------------------------------------------------------------------------------------\n");
        sb.append(String.format("%-14s %-6s %-6s %-6s %-6s %-6s %-6s %-6s %-6s %-6s %-6s %-10s %-10s\n",
                "ESTUDIANTE", "N1", "N2", "N3", "N4", "N5", "N6", "N7", "N8", "N9", "N10", "PROMEDIO", "ESTADO"));
        sb.append("------------------------------------------------------------------------------------------------------------\n");

        for (Estudiante e : docente.getEstudiantes()) {
            sb.append(String.format("%-14s ", e.getNombre()));
            for (double nota : e.getNotas()) {
                sb.append(String.format(Locale.US, "%-6.1f ", nota));
            }
            sb.append(String.format(Locale.US, "%-10.1f %-10s\n", e.getPromedio(), e.getEstado()));
        }

        sb.append("------------------------------------------------------------------------------------------------------------\n");
        sb.append(String.format(Locale.US, "Promedio total: %.1f/100\n", docente.promedioTotal()));
        sb.append(String.format(Locale.US, "%% de Aprobados: %.1f%%\n", docente.porcentajeAprobados()));
        sb.append(String.format(Locale.US, "%% de Suspensos: %.1f%%\n", docente.porcentajeSuspensos()));
        sb.append(String.format(Locale.US, "%% de Reprobados: %.1f%%\n", docente.porcentajeReprobados()));
        sb.append("Notas repetidas por ser menores o iguales a 2: ").append(docente.getNotasRepetidas()).append("\n");
        sb.append("************************************************************************************************************\n");
        return sb.toString();
    }
}