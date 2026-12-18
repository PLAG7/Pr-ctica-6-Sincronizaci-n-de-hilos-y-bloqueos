package modelo;

import java.util.ArrayList;

public class Docente {
    private String nombre;
    private ArrayList<Estudiante> estudiantes;
    private int notasRepetidas;
    private double promedioTotal;
    private double porcentajeAprobados;
    private double porcentajeSuspensos;
    private double porcentajeReprobados;

    public Docente(String nombre) {
        this.nombre = nombre;
        this.estudiantes = new ArrayList<>();
        this.notasRepetidas = 0;
        for (int i = 1; i <= 30; i++) {
            this.estudiantes.add(new Estudiante("estudiante" + i));
        }
    }

    public void incrementarNotasRepetidas() {
        notasRepetidas++;
    }

    public void calcularResultadosCurso() {
        double sumaPromedios = 0.0;
        int aprobados = 0;
        int suspensos = 0;
        int reprobados = 0;

        for (Estudiante e : estudiantes) {
            sumaPromedios += e.getPromedio();
            if ("Aprobado".equals(e.getEstado())) {
                aprobados++;
            } else if ("Suspenso".equals(e.getEstado())) {
                suspensos++;
            } else {
                reprobados++;
            }
        }

        int total = estudiantes.size();
        this.promedioTotal = sumaPromedios / total;
        this.porcentajeAprobados = (aprobados / (double) total) * 100.0;
        this.porcentajeSuspensos = (suspensos / (double) total) * 100.0;
        this.porcentajeReprobados = (reprobados / (double) total) * 100.0;
    }

    public String getNombre() { return nombre; }
    public ArrayList<Estudiante> getEstudiantes() { return estudiantes; }
    public int getNotasRepetidas() { return notasRepetidas; }
    public double getPromedioTotal() { return promedioTotal; }
    public double getPorcentajeAprobados() { return porcentajeAprobados; }
    public double getPorcentajeSuspensos() { return porcentajeSuspensos; }
    public double getPorcentajeReprobados() { return porcentajeReprobados; }
}