package cine;

public class Administrador extends Empleado {
    private static final long serialVersionUID = 1L;

    public static final String FIN_DE_SEMANA = "fin de semana";
    public static final String ENTRE_SEMANA = "entre semana";

    private String tipo;

    public Administrador(String nombre, String apellidoP, String apellidoM, String nickname,
            String contrasenia, String correo, String numCelular, String turno, String tipo)
            throws ValorInvalidoException {
        super(nombre, apellidoP, apellidoM, nickname, contrasenia, correo, numCelular, turno);
        setTipo(tipo);
    }

    public String getTipo() {
        return tipo;
    }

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

    @Override
    public String getTipoDeCuenta() {
        return "Administrador";
    }
}