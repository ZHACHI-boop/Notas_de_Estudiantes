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
}