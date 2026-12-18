package view;

import model.DocenteHilo;
import model.Estudiante;

public class VistaConsola {

    public void mostrarReporteDocente(DocenteHilo docente) {
        System.out.println("DOCENTE " + docente.getNumeroDocente());
        System.out.println();

        System.out.printf("%-14s", "ESTUDIANTE");
        int numNotas = docente.getEstudiantes()[0].getNotas().length;
        for (int j = 1; j <= numNotas; j++) {
            System.out.printf("%-8s", "NOTA" + j);
        }
        System.out.printf("%-10s %-10s%n", "PROMEDIO", "ESTADO");

        for (Estudiante est : docente.getEstudiantes()) {
            System.out.printf("%-14s", est.getNombre());
            for (double nota : est.getNotas()) {
                System.out.printf("%-8.1f", nota);
            }
            System.out.printf("%-10.0f %-10s%n", est.getPromedio(), est.getEstado());
        }

        System.out.println();
        System.out.printf("Promedio total:   %.1f/100%n", docente.getPromedioTotalCurso());
        System.out.printf("%% de Aprobados:   %.1f%%%n", docente.getPorcentajeAprobados());
        System.out.printf("%% de Suspensos:   %.1f%%%n", docente.getPorcentajeSuspensos());
        System.out.printf("%% de Reprobados:  %.1f%%%n", docente.getPorcentajeReprobados());
        System.out.println("****************************************************************************************************");
    }
}