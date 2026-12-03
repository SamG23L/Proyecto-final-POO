package cine;
import java.io.IOException;
/**
 * Registro de un nuevo cliente (punto 4 de la especificacion). Pide los datos,
 * los muestra y pregunta si son correctos, y al final guarda la cuenta en el
 * archivo de bytes de cuentas.
 */
 
public class RegistroCliente {
    private GestorCuentas gestor;

    /**
     * Crea el registro de clientes.
     *
     * @param gestor de cuentas donde se guarda el nuevo cliente
     */
    public RegistroCliente(GestorCuentas gestor) {
        this.gestor = gestor;
    }

    /**
     * Pide los datos del cliente y los muestra en pantalla. Luego vuelve a pedirlos
     * mientras el usuario diga que no son correctos, si las contraseñas
     * no son iguales o mientras algun dato no sea válido. Despues intenta
     * registrar la cuenta (no se registra si ya existe esa combinacion de
     * nickname y contraseña) y muestra el resultado por 5 segundos.
     */
    public void registrar() {
        Cliente nuevo = null;
        boolean banderaRepetir = true;

        do {
            System.out.println("\n--- Nuevo registro de cliente ---");
            String nombre = Entrada.leerTexto("Nombre(s): ");
            String apellidoP = Entrada.leerTexto("Apellido paterno: ");
            String apellidoM = Entrada.leerTexto("Apellido materno: ");
            int edad = Entrada.leerEntero("Edad: ");
            String nickname = Entrada.leerTexto("Nickname: ");
            String contrasenia = Entrada.leerTexto("Contraseña: ");
            String confirmacion = Entrada.leerTexto("Confirma la contraseña: ");
            String correo = Entrada.leerTexto("Correo electronico: ");
            String celular = Entrada.leerTexto("Numero telefónico: ");
            String tarjeta = Entrada.leerTexto("Numero de tarjeta bancaria (16 digitos): ");

            System.out.println("\nDatos ingresados: ");
            System.out.println("Nombre: "+nombre+" " +apellidoP + " " +apellidoM);
            System.out.println("Edad: " +edad);
            System.out.println("Nickname: "+nickname);
            System.out.println("Contraseña: " + contrasenia);
            System.out.println("Confirmacion de contraseña: " + confirmacion);
            System.out.println("Correo: " + correo);
            System.out.println("Celular: " + celular);
            System.out.println("Tarjeta: " + tarjeta);

            boolean correctos = Entrada.leerSiNo("¿Los datos son correctos?");

            if (!correctos) {
                System.out.println("Vuelve a ingresar los datos.");
            } 
            else if (!contrasenia.equals(confirmacion)) {
                System.out.println("Las contrasenas no son iguales. Vuelva a ingresar los datos.");
            } 
            else if (nombre.isEmpty() || apellidoP.isEmpty() || apellidoM.isEmpty() || nickname.isEmpty() || contrasenia.isEmpty()) {
                System.out.println("Nombre, apellidos, nickname y contrasena no pueden ir vacios.");
            } 
            else {
                
                try {
                    nuevo = new Cliente(nombre, apellidoP, apellidoM, nickname, contrasenia, correo, celular, edad, tarjeta);
                    banderaRepetir = false;
                } catch (ValorInvalidoException objeto) {
                    System.out.println("Dato no valido: " + objeto.getMessage());
                    System.out.println("Vuelva a ingresar los datos.");
                }
            }
            
        } while (banderaRepetir);

        String resultado;
        
        try {
            if (gestor.registrar(nuevo)) {
                
                resultado = "Registro exitoso. Ya puedes ingresar al sistema con tu nickname.";
            } else {
                
                resultado = "No se pudo registrar: ya existe una cuenta con esos datos de acceso.";
            }
            
        } catch (IOException objeto) {
            resultado = "No se pudo registrar: error al guardar el archivo (" +objeto.getMessage()+ ")";
            
        }

         System.out.println("\n" + resultado);
         
        try {
            Thread.sleep(5000);
        } 
        catch (InterruptedException objeto) {
            Thread.currentThread().interrupt();
        }
    }
}