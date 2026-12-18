package controller;

import model.DocenteHilo;
import view.VistaConsola;

public class ControladorNotas {
    private static final int NUM_DOCENTES = 5;
    private static final int NUM_ESTUDIANTES = 10;
    private static final int NUM_NOTAS = 10;

    private VistaConsola vista;
    private DocenteHilo[] docentes;

    public ControladorNotas(VistaConsola vista) {
        this.vista = vista;
        this.docentes = new DocenteHilo[NUM_DOCENTES];
    }

    public void iniciarProceso() {
        for (int i = 0; i < NUM_DOCENTES; i++) {
            docentes[i] = new DocenteHilo(i + 1, NUM_ESTUDIANTES, NUM_NOTAS);
            docentes[i].start();
        }

        for (int i = 0; i < NUM_DOCENTES; i++) {
            try {
                docentes[i].join();
            } catch (InterruptedException e) {
                System.out.println("Error al esperar docente " + (i + 1));
            }
        }

        for (int i = 0; i < NUM_DOCENTES; i++) {
            vista.mostrarReporteDocente(docentes[i]);
        }
    }
}