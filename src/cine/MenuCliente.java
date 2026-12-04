package cine;

/**
 * Menu del cliente del cine. Las opciones de peliculas, compra de boletos,
 * dulceria y notificaciones se conectan aqui
 */

public class MenuCliente {
    private Cliente cliente;
    private GestorCuentas gestor;

    /**
     * Crea el menu del cliente.
     *
     * @param cliente cliente que inicia sesion
     * @param gestor  gestor de cuentas del programa
     */

    public MenuCliente(Cliente cliente, GestorCuentas gestor) {
        this.cliente = cliente;
        this.gestor = gestor;
    }

    /**
     * Muestra el menu y lo repite hasta que el cliente cierre sesion.
     */

    public void mostrar() {
        boolean cerrarSesion = false;
        while (!cerrarSesion) {
            System.out.println("\nMenu de cliente");
            System.out.println("Bienvenido, " + cliente.getNombreCompleto());
            System.out.println("1. Mostrar lista de peliculas programadas");
            System.out.println("2. Comprar boletos para una funcion");
            System.out.println("3. Comprar en dulceria");
            System.out.println("4. Revisar notificaciones");
            System.out.println("5. Salir de sesion");
            int opcion = Entrada.leerEnteroEnRango("Elige una opcion: ", 1, 5);

            if (opcion == 1) {
                System.out.println("Lista de peliculas: ");
            } else if (opcion == 2) {
                System.out.println("Compra de boletos: ");
            } else if (opcion == 3) {
                new CompraDulceria(cliente, gestor).comprar();
            } else if (opcion == 4) {
                new Notificaciones(cliente).mostrar();
            } else {
                cerrarSesion = true;
            }
        }
    }
}
