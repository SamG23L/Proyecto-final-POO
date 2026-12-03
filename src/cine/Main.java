package cine;
import java.io.IOException;

/**
 * Donde entra el programa, crea el gestor de cuentas
 * carga las cuentas del archivo y ya abre el menu
 */

public class Main {

    /**
     * Inicia la app
     *
     * @param args no se usa
     */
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
