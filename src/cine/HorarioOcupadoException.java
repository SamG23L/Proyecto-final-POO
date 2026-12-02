package cine;

/**
 * Se lanza cuando no se puede dar de alta una funcion porque no hay al menos
 * media hora de separacion con otra funcion de la misma sala y fecha.
 */
public class HorarioOcupadoException extends Exception {
    private static final long serialVersionUID = 1L;

    /**
     * @param mensaje descripcion del conflicto
     */
    public HorarioOcupadoException(String mensaje) {
        super(mensaje);
    }
}
