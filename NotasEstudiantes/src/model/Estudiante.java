package model;

public class Estudiante {
    private String nombre;
    private double[] notas;
    private double promedio;
    private String estado;

    public Estudiante(String nombre, int cantidadNotas) {
        this.nombre = nombre;
        this.notas = new double[cantidadNotas];
        this.promedio = 0;
        this.estado = "";
    }

    public String getNombre() {
        return nombre;
    }

    public double[] getNotas() {
        return notas;
    }

    public void setNota(int indice, double valor) {
        this.notas[indice] = valor;
    }

    public double getPromedio() {
        return promedio;
    }

    public String getEstado() {
        return estado;
    }

    public void calcularPromedioYEstado() {
        double suma = 0;
        for (int i = 0; i < notas.length; i++) {
            suma += notas[i];
        }
        this.promedio = suma;

        if (this.promedio >= 70) {
            this.estado = "APROBADO";
        } else if (this.promedio >= 65) {
            this.estado = "SUSPENSO";
        } else {
            this.estado = "REPROBADO";
        }
    }
}