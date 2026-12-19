package modelo;

import java.util.ArrayList;

// RF-01, RF-06, RF-07, RF-10, RNF-06, DIS-02
public class Docente {
    private String nombre;
    private ArrayList<Estudiante> estudiantes;
    private int notasRepetidas;

    // RF-01, RNF-06, DIS-02
    public Docente(String nombre) {
        this.nombre = nombre;
        this.estudiantes = new ArrayList<>();
        this.notasRepetidas = 0;
    }

    // RF-01, RNF-06, DIS-02
    public void agregarEstudiante(Estudiante estudiante) {
        estudiantes.add(estudiante);
    }

    // RF-10, DIS-02
    public void incrementarNotasRepetidas() {
        notasRepetidas++;
    }

    // RF-06, DIS-02
    public double promedioTotal() {
        double suma = 0.0;
        for (Estudiante e : estudiantes) {
            suma += e.getPromedio();
        }
        return suma / estudiantes.size();
    }

    // RF-07, DIS-02
    public int contarEstado(String estado) {
        int contador = 0;
        for (Estudiante e : estudiantes) {
            if (estado.equalsIgnoreCase(e.getEstado())) {
                contador++;
            }
        }
        return contador;
    }

    // RF-07, DIS-02
    public double porcentajeAprobados() {
        return (contarEstado("APROBADO") / (double) estudiantes.size()) * 100.0;
    }

    // RF-07, DIS-02
    public double porcentajeSuspensos() {
        return (contarEstado("SUSPENSO") / (double) estudiantes.size()) * 100.0;
    }

    // RF-07, DIS-02
    public double porcentajeReprobados() {
        return (contarEstado("REPROBADO") / (double) estudiantes.size()) * 100.0;
    }

    // RF-01, DIS-02
    public String getNombre() { 
    	return nombre; 
    }

    // RF-01, DIS-02
    public void setNombre(String nombre) { 
    	this.nombre = nombre;
    }

    // RF-01, RNF-06, DIS-02
    public ArrayList<Estudiante> getEstudiantes() {
    	return estudiantes; 
    }

    // RF-10, DIS-02
    public int getNotasRepetidas() {
    	return notasRepetidas; 
    }

    // RF-10, DIS-02
    public void setNotasRepetidas(int notasRepetidas) {
    	this.notasRepetidas = notasRepetidas;
    }
}