package cine;
public class Empleado extends Persona {
    private static final long serialVersionUID = 1L;

    public static final String MATUTINO = "matutino";
    public static final String VESPERTINO = "vespertino";
    public static final String NOCTURNO = "nocturno";

    private String turno;

    public Empleado(String nombre, String apellidoP, String apellidoM, String nickname,
            String contrasenia, String correo, String numCelular, String turno)
            throws ValorInvalidoException {
        super(nombre, apellidoP, apellidoM, nickname, contrasenia, correo, numCelular);
        setTurno(turno);
    }

    public String getTurno() {
        return turno;
    }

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