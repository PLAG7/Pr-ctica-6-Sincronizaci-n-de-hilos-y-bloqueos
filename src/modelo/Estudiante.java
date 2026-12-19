package modelo;

import java.util.ArrayList;

// RF-02, RF-04, RF-05, RNF-06, DIS-01
public class Estudiante {
    private String nombre;
    private ArrayList<Double> notas;
    private double promedio;
    private String estado;

    // RF-01, RNF-06, DIS-01
    public Estudiante(String nombre) {
        this.nombre = nombre;
        this.notas = new ArrayList<>();
        this.promedio = 0.0;
        this.estado = "";
    }

    // RF-02, RNF-06, DIS-01
    public void agregarNota(double nota) {
        notas.add(nota);
    }

    // RF-04, DIS-01
    public void calcularPromedio() {
        double suma = 0.0;
        for (double n : notas) {
            suma += n;
        }
        this.promedio = Math.round(((suma / 10.0) * 10.0) * 10.0) / 10.0;
    }

    // RF-05, DIS-01
    public void determinarEstado() {
        if (promedio >= 70.0) {
            estado = "APROBADO";
        } else if (promedio >= 65.0) {
            estado = "SUSPENSO";
        } else {
            estado = "REPROBADO";
        }
    }

    // RF-01, DIS-01
    public String getNombre() { 
    	return nombre;
    }

    // RF-01, DIS-01
    public void setNombre(String nombre) { 
    	this.nombre = nombre; 
    }

    // RF-02, RNF-06, DIS-01
    public ArrayList<Double> getNotas() { 
    	return notas; 
    }

    // RF-02, RNF-06, DIS-01
    public void setNotas(ArrayList<Double> notas) { 
    	this.notas = notas; 
    }

    // RF-04, DIS-01
    public double getPromedio() { 
    	return promedio; 
    }

    // RF-04, DIS-01
    public void setPromedio(double promedio) { 
    	this.promedio = promedio; 
    }

    // RF-05, DIS-01
    public String getEstado() { 
    return estado; 
    }

    // RF-05, DIS-01
    public void setEstado(String estado) { 
    	this.estado = estado; 
    }
}