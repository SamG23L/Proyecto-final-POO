package cine;

public class VendedorDulceria extends Empleado {
    private static final long serialVersionUID = 1L;

    public static final String[] DIAS = {"lunes", "martes", "miercoles", "jueves",
            "viernes", "sabado", "domingo"};

    private String diaDescanso;

    public VendedorDulceria(String nombre, String apellidoP, String apellidoM, String nickname,
            String contrasenia, String correo, String numCelular, String turno,
            String diaDescanso) throws ValorInvalidoException {
        super(nombre, apellidoP, apellidoM, nickname, contrasenia, correo, numCelular, turno);
        setDiaDescanso(diaDescanso);
    }

    public String getDiaDescanso() {
        return diaDescanso;
    }

    public void setDiaDescanso(String diaDescanso) throws ValorInvalidoException {
        if (diaDescanso == null) {
            throw new ValorInvalidoException("El día de descanso no puede ser nulo");
        }
        String elDia = diaDescanso.trim().toLowerCase();
        for (int i = 0; i < DIAS.length; i++) {
            if (DIAS[i].equals(elDia)) {
                this.diaDescanso = elDia;
                return;
            }
        }
        throw new ValorInvalidoException("Ese no es día de descanso: " + diaDescanso);
    }

    @Override
    public String getTipoDeCuenta() {
        return "Vendedor de dulcería";
    }
}
