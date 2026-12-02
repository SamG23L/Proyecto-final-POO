package cine;

import java.io.IOException;
import java.util.ArrayList;

/**
 * Menu de la cuenta de tipo Vendedor de dulceria (punto 9 de la especificacion).
 * Tiene dos opciones: ver el historial de pedidos atendidos y cerrar sesion.
 */
public class MenuVendedor {
    private VendedorDulceria vendedor;

    /**
     * @param vendedor vendedor que inicio sesion
     */
    public MenuVendedor(VendedorDulceria vendedor) {
        this.vendedor = vendedor;
    }

    /** @return vendedor de la sesion */
    public VendedorDulceria getVendedor() {
        return vendedor;
    }

    /** @param vendedor vendedor de la sesion */
    public void setVendedor(VendedorDulceria vendedor) {
        this.vendedor = vendedor;
    }

    /**
     * Muestra el menu hasta que el vendedor cierre sesion.
     */
    public void mostrar() {
        int opcion;
        do {
            System.out.println("\n\t--Menu Vendedor de dulceria--");
            System.out.println("Bienvenido(a), " + vendedor.getNombreCompleto());
            System.out.println("1.Ver historial de pedidos atendidos");
            System.out.println("2.Cerrar sesion");
            opcion = Entrada.leerEnteroEnRango("Opcion:", 1, 2);
            if (opcion == 1) {
                mostrarHistorial();
            }
        } while (opcion != 2);
        System.out.println("Sesion cerrada.");
    }

    /**
     * Imprime el contenido del archivo de historial del vendedor.
     */
    private void mostrarHistorial() {
        System.out.println("\n\t--Historial de pedidos de " + vendedor.getNickname() + "--");
        try {
            ArrayList<String> historial = vendedor.leerHistorial();
            if (historial.isEmpty()) {
                System.out.println("Todavia no has atendido ninguna orden de dulceria.");
            } else {
                for (int i = 0; i < historial.size(); i++) {
                    System.out.println(historial.get(i));
                }
            }
        } catch (IOException e) {
            System.out.println("No se pudo leer el historial: " + e.getMessage());
        }
        Entrada.esperarTecla();
    }
}
