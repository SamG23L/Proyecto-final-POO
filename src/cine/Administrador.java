package cine;

/**
 * Empleado con permisos de administracion del sistema. Hereda de
 * Empleado y puede ser de fin de semana o de entre semana
 *
 * 
 */
public class Administrador extends Empleado {

    /** Valor valido del administrador de fin de semana. */
    public static final String FIN_DE_SEMANA = "fin de semana";
    /** Valor valido del administrador de entre semana. */
    public static final String ENTRE_SEMANA = "entre semana";

    private String tipo;

    /**
     * Crea un administrador.
     *
     * @param nombre      nombre o nombres
     * @param apellidoP   apellido paterno
     * @param apellidoM   apellido materno
     * @param nickname    nombre de usuario
     * @param contrasenia contrasenia de la cuenta
     * @param correo      correo electronico
     * @param numCelular  numero de celular
     * @param turno       matutino, vespertino o nocturno
     * @param tipo        "fin de semana" o "entre semana"
     * @throws ValorInvalidoException si el turno o el tipo no son validos
     */

    public Administrador(String nombre, String apellidoP, String apellidoM, String nickname,
            String contrasenia, String correo, String numCelular, String turno, String tipo)
            throws ValorInvalidoException {
        super(nombre, apellidoP, apellidoM, nickname, contrasenia, correo, numCelular, turno);
        setTipo(tipo);
    }

    /**
     * Regresa el tipo de administrador.
     *
     * @return "fin de semana" o "entre semana"
     */

    public String getTipo() {
        return tipo;
    }

    /**
     * Asigna el tipo de administrador, sin importar mayusculas ni espacios
     *
     * @param tipo "fin de semana" o "entre semana"
     * @throws ValorInvalidoException si el tipo es nulo o no es uno de los dos
     */

    public void setTipo(String tipo) throws ValorInvalidoException {
        if (tipo == null) {
            throw new ValorInvalidoException("El tipo no puede ser nulo");
        }
        String elTipo = tipo.trim().toLowerCase();
        if (!elTipo.equals(FIN_DE_SEMANA) && !elTipo.equals(ENTRE_SEMANA)) {
            throw new ValorInvalidoException("Tipo de administrador no válido: " + tipo);
        }
        this.tipo = elTipo;
    }

    /**
     * Regresa el tipo de cuenta.
     *
     * @return "Administrador"
     */

    @Override
    public String getTipoDeCuenta() {
        return "Administrador";
    }
}