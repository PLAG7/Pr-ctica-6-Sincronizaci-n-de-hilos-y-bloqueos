package modelo;

import java.util.ArrayList;

public class Estudiante {
    private String nombre;
    private ArrayList<Double> notas;
    private double promedio;
    private String estado;

    public Estudiante(String nombre) {
        this.nombre = nombre;
        this.notas = new ArrayList<>();
        this.promedio = 0.0;
        this.estado = "";
    }

    public void agregarNota(double nota) {
        notas.add(nota);
    }

    public void calcularPromedioYEstado() {
        double suma = 0.0;
        for (double n : notas) {
            suma += n;
        }
        this.promedio = Math.round(((suma / 10.0) * 10.0) * 10.0) / 10.0;

        if (promedio >= 70.0) {
            estado = "Aprobado";
        } else if (promedio >= 65.0) {
            estado = "Suspenso";
        } else {
            estado = "Reprobado";
        }
    }

    public String getNombre() { return nombre; }
    public ArrayList<Double> getNotas() { return notas; }
    public double getPromedio() { return promedio; }
    public String getEstado() { return estado; }
}