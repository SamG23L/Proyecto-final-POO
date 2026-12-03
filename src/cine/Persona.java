package cine;

/**
 * Representa a una persona registrada en el sistema del cine
 * Es la clase padre de Cliente y Empleado y guarda los datos que ambos
 * comparten, como el nombre, apellidos, nickname, correo y celular
 * 
 */

public class Persona {

    private String nombre;
    private String apellidoP;
    private String apellidoM;
    private String nickname;
    private String contrasenia;
    private String correo;
    private String numCelular;

    /**
     * Crea una persona con sus datos de cuenta y los de contacto.
     *
     * @param nombre      nombre o nombres de la persona
     * @param apellidoP   apellido paterno
     * @param apellidoM   apellido materno
     * @param nickname    nombre de usuario con el que inicia sesion
     * @param contrasenia contrasenia de la cuenta
     * @param correo      correo electronico
     * @param numCelular  numero de celular
     */

    public Persona(String nombre, String apellidoP, String apellidoM, String nickname, String contrasenia,
            String correo, String numCelular) {

        this.nombre = nombre;
        this.apellidoP = apellidoP;
        this.apellidoM = apellidoM;
        this.nickname = nickname;
        this.contrasenia = contrasenia;
        this.correo = correo;
        this.numCelular = numCelular;
    }

    /**
     * Regresa el nombre de la persona
     * 
     * @return el nombre
     */

    public String getNombre() {
        return nombre;
    }

    /**
     * Regresa el apellido paterno
     * 
     * @return el apellido Paterno
     */

    public String getApellidoP() {
        return apellidoP;
    }

    /**
     * Regresa el apellido materno
     * 
     * @return el apellido materno
     */

    public String getApellidoM() {
        return apellidoM;
    }

    /**
     * Regresa el nickname con el que la persona inicia sesion.
     *
     * @return el nickname
     */

    public String getNickname() {
        return nickname;
    }

    /**
     * Regresa la contrasenia de la cuenta.
     *
     * @return la contrasenia
     */

    public String getContrasenia() {
        return contrasenia;
    }

    /**
     * Regresa el correo.
     *
     * @return el correo
     */

    public String getCorreo() {
        return correo;
    }

    /**
     * Regresa el numero de celular.
     *
     * @return el numero de celular
     */

    public String getNumCelular() {
        return numCelular;
    }

    /**
     * Cambia el nombre o nombres de la persona.
     *
     * @param nombre el nuevo nombre
     */

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Cambia el apellido paterno.
     *
     * @param apellidoP el nuevo apellido paterno
     */

    public void setApellidoP(String apellidoP) {
        this.apellidoP = apellidoP;
    }

    /**
     * Cambia el apellido materno.
     *
     * @param apellidoM el nuevo apellido materno
     */

    public void setApellidoM(String apellidoM) {
        this.apellidoM = apellidoM;
    }

    /**
     * Cambia el nickname de la persona.
     *
     * @param nickname el nuevo nickname
     */

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    /**
     * Cambia la contrasenia de la cuenta.
     *
     * @param contrasenia la nueva contrasenia
     */

    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }

    /**
     * Cambia el correo
     *
     * @param correo el nuevo correo
     */

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    /**
     * Cambia el numero de celular
     *
     * @param numCelular el nuevo numero de celular
     */

    public void setNumCelular(String numCelular) {
        this.numCelular = numCelular;
    }

    /**
     * Regresa los datos de la persona como texto
     * Incluye la contraseña completa no debe usarse para listar cuentas
     *
     * @return texto con nombre, nickname, contrasenia, correo y celular
     */

    @Override
    public String toString() {
        return "Nombre: " + nombre + " " + apellidoP + " " + apellidoM
                + "\nNickname: " + nickname
                + "\nContraseña: " + contrasenia
                + "\nCorreo: " + correo
                + "\nCelular: " + numCelular;
    }

    /**
     * Regresa el nombre completo de la persona
     *
     * @return nombre, apellido paterno y apellido materno separados
     */

    public String getNombreCompleto() {
        return nombre + " " + apellidoP + " " + apellidoM;
    }

    /**
     * Regresa las iniciales de la persona. Se usan para armar la clave de
     * compra de dulceria. Toma la primera letra del nombre y de cada apellido,
     * por lo que ninguno de los tres puede estar vacio
     *
     * @return las tres iniciales juntas
     */

    public String getIniciales() {
        return "" + nombre.charAt(0) + apellidoP.charAt(0) + apellidoM.charAt(0);

    }

    /**
     * Regresa el tipo de cuenta. En esta clase regresa "Persona". Las clases
     * hijas Cliente, Administrador y VendedorDulceria
     * lo sobrescriben para regresar su propio tipo
     *
     * @return el nombre del tipo de cuenta
     */

    public String getTipoDeCuenta() {
        return "Persona";
    }

}
