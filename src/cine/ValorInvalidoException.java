package cine;

/**
 * Excepcion que se lanza cuando se intenta poner un valor no valido a un
 * atributo, por ejemplo un turno que no existe o una tarjeta con algo distinto a 16 digitos
 */
public class ValorInvalidoException extends Exception {
  

    /**
     * Crea la excepcion con un mensaje que explica que el valor no es valido
     *
     * @param mensaje descripcion del error
     */
    public ValorInvalidoException(String mensaje) {
        super(mensaje);
    }
}
