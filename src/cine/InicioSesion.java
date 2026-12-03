package cine;

/**
 * Ingreso al sistema (punto 5 de la especificacion). Pide el nickname y la
 * contraseña hasta que correspondan a una cuenta registrada.
 */
public class InicioSesion {
    private GestorCuentas gestor;

    /**
     * Crea el inicio de sesion.
     *
     * @param gestor de cuentas donde se buscan las cuentas registradas
     */
    public InicioSesion(GestorCuentas gestor) {
        this.gestor = gestor;
    }

    /**
     * Pide nickname y contraseña y los vuelve a pedir mientras no coincidan con
     * una cuenta registrada. La contraseña debe ser la de ese nickname en
     * específico y si en el nickname se escribe Regresar, vuelve a la pantalla
     * inicial sin iniciar sesion.
     *
     * @return la cuenta que inicio sesion, o null si el usuario escribio "Regresar"
     */
    public Persona ingresarPersona() {
        Persona persona = null;

        do {
            System.out.println("\n--Ingreso al sistema--");
            System.out.println("(Escriba Regresar en el nickname para volver a la pantalla inicial)");
            String nickname = Entrada.leerTexto("Nickname: ");
            
            if (nickname.equalsIgnoreCase("Regresar")) {
                return null;
            }
            
            String contrasenia = Entrada.leerTexto("Contraseña: ");

            persona = gestor.autenticar(nickname, contrasenia);
            
            if (persona == null) {
                System.out.println("Los datos no son correctos. Intente de nuevo.");
            }
            
        } while (persona == null);

        System.out.println("Bienvenid@ " +persona.getNombreCompleto()+" ("+persona.getTipoDeCuenta()+")");
        return persona;
    }
}