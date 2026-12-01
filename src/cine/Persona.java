package cine; 
import java.io.Serializable;

public class Persona implements Serializable{
private static final long serialVersionUID = 1L;

    private String nombre; 
    private String apellidoP; 
    private String apellidoM; 
    private String nickname; 
    private String contrasenia; 
    private String correo;
    private String numCelular;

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

    public String getNombre() {
        return nombre;
    }

    public String getApellidoP() {
        return apellidoP;
    }

    public String getApellidoM() {
        return apellidoM;
    }

    public String getNickname() {
        return nickname;
    }

    public String getContrasenia() {
        return contrasenia;
    }

    public String getCorreo() {
        return correo;
    }

    public String getNumCelular() {
        return numCelular;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellidoP(String apellidoP) {
        this.apellidoP = apellidoP;
    }

    public void setApellidoM(String apellidoM) {
        this.apellidoM = apellidoM;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public void setNumCelular(String numCelular) {
        this.numCelular = numCelular;
    } 

   @Override
public String toString() {
    return "Nombre: " + nombre + " " + apellidoP + " " + apellidoM
            + "\nNickname: " + nickname
            + "\nContraseña: " + contrasenia
            + "\nCorreo: " + correo
            + "\nCelular: " + numCelular;
}

public String getNombreCompleto()
{
    return nombre + " " + apellidoP + " " +apellidoM; 
}

public String getIniciales(){
    return " " +nombre.charAt(0) + apellidoP.charAt(0) + apellidoM.charAt(0); 

}

public String getTipoDeCuenta(){
    return "Persona"; 
}

    
}
