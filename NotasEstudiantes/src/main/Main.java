package main;

import controller.ControladorNotas;
import view.VistaConsola;

public class Main {
    public static void main(String[] args) {
        VistaConsola vista = new VistaConsola();
        ControladorNotas controlador = new ControladorNotas(vista);
        controlador.iniciarProceso();
    }
}