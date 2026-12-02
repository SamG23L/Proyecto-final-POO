package cine;

/**
 * Se lanza cuando el usuario escribe "Regresar" en una pantalla para volver
 * al menu principal de su cuenta.
 */
public class RegresarMenuException extends Exception {
    private static final long serialVersionUID = 1L;

    /** Crea la excepcion con un mensaje por defecto. */
    public RegresarMenuException() {
        super("Regresando al menu principal");
    }
}
