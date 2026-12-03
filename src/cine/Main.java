package cine;

import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        GestorCuentas gestor = new GestorCuentas();
        try {
            gestor.cargar();
        } catch (IOException e) {
            System.out.println("No se pudieron cargar las cuentas: " + e.getMessage());
            return;
        }
        new MenuInicial(gestor).mostrar();
    }
}
