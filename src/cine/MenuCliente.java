package cine;

public class MenuCliente {
    private Cliente cliente;
    private GestorCuentas gestor;

    public MenuCliente(Cliente cliente, GestorCuentas gestor) {
        this.cliente = cliente;
        this.gestor = gestor;
    }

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
                System.out.println("Dulceria: ");
            } else if (opcion == 4) {
                System.out.println("Notificaciones: ");
            } else {
                cerrarSesion = true;
            }
        }
    }
}
