package cine;


/**
 * Empleado del cine. Hereda los datos de Persona y agrega el turno
 * Es la clase padre de Administrador y VendedorDulceria
 *
 * 
 */
public class Empleado extends Persona {
   
    /** Valor valido del turno de la mañana */
    public static final String MATUTINO = "matutino";
    /**Valor valido del turno de la tarde */
    public static final String VESPERTINO = "vespertino";
    /**Valor valido del turno de la noche */
    public static final String NOCTURNO = "nocturno";

    private String turno;


    /**
     * Crea un empleado.
     *
     * @param nombre      nombre o nombres
     * @param apellidoP   apellido paterno
     * @param apellidoM   apellido materno
     * @param nickname    nombre de usuario
     * @param contrasenia contrasenia de la cuenta
     * @param correo      correo electronico
     * @param numCelular  numero de celular
     * @param turno       matutino, vespertino o nocturno
     * @throws ValorInvalidoException si el turno no es valido
     */

    public Empleado(String nombre, String apellidoP, String apellidoM, String nickname,
            String contrasenia, String correo, String numCelular, String turno)
            throws ValorInvalidoException {
        super(nombre, apellidoP, apellidoM, nickname, contrasenia, correo, numCelular);
        setTurno(turno);
    }

     /**
     * Regresa el turno del empleado.
     *
     * @return "matutino", "vespertino" o "nocturno"
     */

    public String getTurno() {
        return turno;
    }

    /**
     * Asigna el turno, sin importar mayusculas ni espacios al inicio o al final
     *
     * @param turno matutino, vespertino o nocturno
     * @throws ValorInvalidoException si el turno es nulo o no es uno de los tres
     */

    public void setTurno(String turno) throws ValorInvalidoException {
        if (turno == null) {
            throw new ValorInvalidoException("El turno no puede ser nulo");
        }
        String elTurno = turno.trim().toLowerCase();
        if (!elTurno.equals(MATUTINO) && !elTurno.equals(VESPERTINO) && !elTurno.equals(NOCTURNO)) {
            throw new ValorInvalidoException("Turno no válido: " + turno);
        }
        this.turno = elTurno;
    }
}