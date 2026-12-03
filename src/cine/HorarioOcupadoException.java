package cine;

/**
 * Excepcion que se lanza cuando una funcion no se puede registrar
 * porque no hay al menos 30 minutos libres respecto a otra funcion.
 */
public class HorarioOcupadoException extends Exception {
    private static final long serialVersionUID = 1L;

    /**
     * Crea la excepcion con un mensaje explicando el problema de horario.
     *
     * @param mensaje descripcion del empalme de horario
     */
    public HorarioOcupadoException(String mensaje) {
        super(mensaje);
    }
}