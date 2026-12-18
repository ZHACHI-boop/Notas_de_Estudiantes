package model;

public class DocenteHilo extends Thread {
    private int numeroDocente;
    private Estudiante[] estudiantes;
    private double promedioTotalCurso;
    private int cantidadAprobados;
    private int cantidadSuspensos;
    private int cantidadReprobados;

    public DocenteHilo(int numeroDocente, int cantidadEstudiantes, int cantidadNotas) {
        this.numeroDocente = numeroDocente;
        this.estudiantes = new Estudiante[cantidadEstudiantes];
        for (int i = 0; i < cantidadEstudiantes; i++) {
            this.estudiantes[i] = new Estudiante("estudiante" + (i + 1), cantidadNotas);
        }
    }

    @Override
    public void run() {
        double sumaPromedios = 0;
        cantidadAprobados = 0;
        cantidadSuspensos = 0;
        cantidadReprobados = 0;

        for (int i = 0; i < estudiantes.length; i++) {
            Estudiante est = estudiantes[i];
            int totalNotas = est.getNotas().length;

            for (int j = 0; j < totalNotas; j++) {
                double nota = generarNotaValida();
                est.setNota(j, nota);
            }

            est.calcularPromedioYEstado();
            sumaPromedios += est.getPromedio();

            String estado = est.getEstado();
            if (estado.equals("APROBADO")) {
                cantidadAprobados++;
            } else if (estado.equals("SUSPENSO")) {
                cantidadSuspensos++;
            } else {
                cantidadReprobados++;
            }
        }

        promedioTotalCurso = sumaPromedios / estudiantes.length;
    }

    private double generarNotaValida() {
        double nota = Math.random() * 10;
        // Si la nota es <= 2, se solicita un nuevo trabajo y se vuelve a generar
        while (nota <= 2.0) {
            nota = Math.random() * 10;
        }
        return nota;
    }

    public int getNumeroDocente() {
        return numeroDocente;
    }

    public Estudiante[] getEstudiantes() {
        return estudiantes;
    }

    public double getPromedioTotalCurso() {
        return promedioTotalCurso;
    }

    public double getPorcentajeAprobados() {
        return (cantidadAprobados * 100.0) / estudiantes.length;
    }

    public double getPorcentajeSuspensos() {
        return (cantidadSuspensos * 100.0) / estudiantes.length;
    }

    public double getPorcentajeReprobados() {
        return (cantidadReprobados * 100.0) / estudiantes.length;
    }
}