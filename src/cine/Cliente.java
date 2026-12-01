package cine;

public class Cliente extends Persona {
    private static final long serialVersionUID = 1L;

    private int edad;
    private String numeroTarjeta;

    public Cliente(String nombre, String apellidoP, String apellidoM, String nickname,
            String contrasenia, String correo, String numCelular,
            int edad, String numeroTarjeta) throws ValorInvalidoException {
        super(nombre, apellidoP, apellidoM, nickname, contrasenia, correo, numCelular);
        setEdad(edad);
        setNumeroTarjeta(numeroTarjeta);
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) throws ValorInvalidoException {
        if (edad <= 0 || edad > 120) {
            throw new ValorInvalidoException("Edad no válida: " + edad);
        }
        this.edad = edad;
    }

    public String getNumeroTarjeta() {
        return numeroTarjeta;
    }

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

    @Override
    public String getTipoDeCuenta() {
        return "Cliente";
    }

    @Override
    public String toString() {
        return super.toString() + "\nEdad: " + edad + "\nTarjeta: " + numeroTarjeta;
    }
}
