package cine;

/**
 * Cuenta de un cliente del cine. Hereda los datos de Persona y agrega
 * la edad y el numero de la tarjeta con el que paga sus compras
 *
 * 
 */

public class Cliente extends Persona {

    private int edad;
    private String numeroTarjeta;

    /**
     * Crea un cliente.
     *
     * @param nombre        nombre o nombres
     * @param apellidoP     apellido paterno
     * @param apellidoM     apellido materno
     * @param nickname      nombre de usuario
     * @param contrasenia   contraseña de la cuenta
     * @param correo        correo electronico
     * @param numCelular    numero de celular
     * @param edad          edad del cliente
     * @param numeroTarjeta numero de tarjeta, de 16 digitos
     * @throws ValorInvalidoException si la edad o la tarjeta no son validas
     */

    public Cliente(String nombre, String apellidoP, String apellidoM, String nickname,
            String contrasenia, String correo, String numCelular,
            int edad, String numeroTarjeta) throws ValorInvalidoException {
        super(nombre, apellidoP, apellidoM, nickname, contrasenia, correo, numCelular);
        setEdad(edad);
        setNumeroTarjeta(numeroTarjeta);
    }

    /**
     * Regresa la edad del cliente
     *
     * @return la edad
     */

    public int getEdad() {
        return edad;
    }

    /**
     * Asigna la edad, que debe estar entre 1 y 120
     *
     * @param edad la nueva edad
     * @throws ValorInvalidoException si la edad es menor o igual a 0, o mayor a 120
     */

    public void setEdad(int edad) throws ValorInvalidoException {
        if (edad <= 0 || edad > 120) {
            throw new ValorInvalidoException("Edad no válida: " + edad);
        }
        this.edad = edad;
    }

    /**
     * Regresa el numero de tarjeta bancaria.
     *
     * @return la tarjeta, de 16 digitos
     */

    public String getNumeroTarjeta() {
        return numeroTarjeta;
    }

    /**
     * Asigna la tarjeta, validando que tenga exactamente 16 caracteres y que
     * todos sean digitos
     *
     * @param numeroTarjeta la nueva tarjeta
     * @throws ValorInvalidoException si no tiene 16 digitos o tiene algo más que
     *                                números
     */

    public void setNumeroTarjeta(String numeroTarjeta) throws ValorInvalidoException {
        if (numeroTarjeta == null || numeroTarjeta.length() != 16) {
            throw new ValorInvalidoException("La tarjeta debe tener 16 dígitos");
        }
        for (int i = 0; i < numeroTarjeta.length(); i++) {
            char c = numeroTarjeta.charAt(i);
            if (c < '0' || c > '9') {
                throw new ValorInvalidoException("La tarjeta solo puede tener números");
            }
        }
        this.numeroTarjeta = numeroTarjeta;
    }

    /**
     * Regresa el tipo de cuenta.
     *
     * @return "Cliente"
     */

    @Override
    public String getTipoDeCuenta() {
        return "Cliente";
    }

    /**
     * Regresa los datos de Persona junto con la edad y la tarjeta
     *
     * @return texto con todos los datos del cliente
     */

    @Override
    public String toString() {
        return super.toString() + "\nEdad: " + edad + "\nTarjeta: " + numeroTarjeta;
    }
}
