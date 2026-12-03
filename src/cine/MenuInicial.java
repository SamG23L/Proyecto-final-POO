package cine;
import java.io.IOException;


/**
 * Pantalla inicial del sistema. Ofrece registrar un cliente, ingresar al
 * sistema o salir, y abre el menu que corresponde al tipo de cuenta.
 * 
 */
public class MenuInicial {
    private GestorCuentas gestor;



    /**
     * Crea el menu inicial.
     *
     * @param gestor gestor de cuentas del programa
     */
    public MenuInicial(GestorCuentas gestor) {
        this.gestor = gestor;
    }

    /**
     * Muestra el menu inicial y lo repite hasta que se elija salir del programa.
     */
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

    /**
     * Abre el menu que corresponde al tipo de cuenta que inicio sesion.
     *
     * @param persona cuenta que inicio sesion (cliente, administrador o vendedor)
     */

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

