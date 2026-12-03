package cine;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

/**
 * Muestra y controla las opciones del Vendedor de dulceria (punto 9).
 */
public class MenuVendedor {
    private VendedorDulceria vendedor;

    /**
     * Crea el menu para el vendedor que inicio sesion.
     *
     * @param vendedor vendedor de dulceria autenticado
     */
    public MenuVendedor(VendedorDulceria vendedor) {
        this.vendedor = vendedor;
    }

    /**
     * Muestra el menu del vendedor hasta que elija cerrar sesion.
     */
    public void mostrar() {
        int opcion;
        do {
            System.out.println("\n\t--Menu Vendedor de dulceria--");
            System.out.println("Bienvenido(a) " + vendedor.getNombreCompleto());
            System.out.println("1. Ver historial de pedidos atendidos");
            System.out.println("2. Cerrar sesion");
            opcion = Entrada.leerEnteroEnRango("Opcion: ", 1, 2);
            if (opcion == 1) {
                mostrarHistorial();
            } else {
                System.out.println("Sesion cerrada.");
            }
        } while (opcion != 2);
    }

    /**
     * Lee el archivo de historial del vendedor y muestra cada pedido en pantalla.
     */
    private void mostrarHistorial() {
        System.out.println("\n\t--Historial de pedidos atendidos--");
        File archivo = new File(Rutas.historial(vendedor.getNickname()));
        if (!archivo.exists()) {
            System.out.println("Todavia no has atendido ningun pedido.");
        } else {
            boolean vacio = true;
            try (BufferedReader lector = new BufferedReader(new FileReader(archivo))) {
                String linea;
                while ((linea = lector.readLine()) != null) {
                    System.out.println(linea);
                    vacio = false;
                }
                if (vacio) {
                    System.out.println("Todavia no has atendido ningun pedido.");
                }
            } catch (IOException e) {
                System.out.println("Error al leer el historial: " + e.getMessage());
            }
        }
        Entrada.esperarTecla();
    }
}