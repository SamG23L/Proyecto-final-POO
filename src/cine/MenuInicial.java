package cine;
import java.io.IOException;

public class MenuInicial {
    private GestorCuentas gestor;

    public MenuInicial(GestorCuentas gestor) {
        this.gestor = gestor;
    }

    public void mostrar() {
        boolean salir = false;
        while (!salir) {
            System.out.println("\nCine");
            System.out.println("1. Nuevo registro de cliente");
            System.out.println("2. Ingreso al sistema");
            System.out.println("3. Salir del programa");
            int opcion = Entrada.leerEnteroEnRango("Elige una opcion: ", 1, 3);

            if (opcion == 1) {
                System.out.println("Registro de cliente: en construccion");
            } else if (opcion == 2) {
                // TEMPORAL: lo reemplaza quien haga el punto 5 (login)
                String nickname = Entrada.leerTexto("Nickname: ");
                String contrasenia = Entrada.leerTexto("Contrasena: ");
                Persona persona = gestor.autenticar(nickname, contrasenia);
                if (persona == null) {
                    System.out.println("Datos incorrectos.");
                } else {
                    abrirMenu(persona);
                }
            } else {
                salir = true;
            }
        }
        System.out.println("Hasta luego");
    }

public void abrirMenu(Persona persona) {
    if (persona instanceof Cliente) {
        new MenuCliente((Cliente) persona, gestor).mostrar();
    } else if (persona instanceof Administrador) {
        try {
            new MenuAdministrador((Administrador) persona, gestor).mostrar();
        } catch (IOException e) {
            System.out.println("Error con los archivos: " + e.getMessage());
        }
    } else if (persona instanceof VendedorDulceria) {
        new MenuVendedor((VendedorDulceria) persona).mostrar();
    }
}
    }

