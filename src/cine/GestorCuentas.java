package cine;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;

public class GestorCuentas {
    private ArrayList<Persona> cuentas;

    public GestorCuentas() {
        cuentas = new ArrayList<>();
    }

    public ArrayList<Persona> getCuentas() {
        return cuentas;
    }

    public Persona autenticar(String nickname, String contrasenia) {
        for (int indice = 0; indice < cuentas.size(); indice++) {
            Persona p = cuentas.get(indice);
            if (p.getNickname().equals(nickname) && p.getContrasenia().equals(contrasenia)) {
                return p;
            }
        }
        return null;
    }

    public boolean existeCombinacion(String nickname, String contrasenia) {
        return autenticar(nickname, contrasenia) != null;
    }

    public boolean registrar(Persona nueva) throws IOException {
        if (existeCombinacion(nueva.getNickname(), nueva.getContrasenia())) {
            return false;
        }
        cuentas.add(nueva);
        guardar();
        return true;
    }

    public ArrayList<VendedorDulceria> getVendedores() {
        ArrayList<VendedorDulceria> vendedores = new ArrayList<>();
        for (int indice = 0; indice < cuentas.size(); indice++) {
            Persona p = cuentas.get(indice);
            if (p instanceof VendedorDulceria) {
                vendedores.add((VendedorDulceria) p);
            }
        }
        return vendedores;
    }

    public void guardar() throws IOException {
        Rutas.crearCarpeta();
        try (DataOutputStream salida = new DataOutputStream(new FileOutputStream(Rutas.CUENTAS))) {
            salida.writeInt(cuentas.size());
            for (int indice = 0; indice < cuentas.size(); indice++) {
                Persona p = cuentas.get(indice);

                if (p instanceof Cliente) {
                    salida.writeInt(1);
                } else if (p instanceof Administrador) {
                    salida.writeInt(2);
                } else {
                    salida.writeInt(3);
                }

                salida.writeUTF(p.getNombre());
                salida.writeUTF(p.getApellidoP());
                salida.writeUTF(p.getApellidoM());
                salida.writeUTF(p.getNickname());
                salida.writeUTF(p.getContrasenia());
                salida.writeUTF(p.getCorreo());
                salida.writeUTF(p.getNumCelular());

                if (p instanceof Cliente) {
                    Cliente c = (Cliente) p;
                    salida.writeInt(c.getEdad());
                    salida.writeUTF(c.getNumeroTarjeta());
                } else if (p instanceof Administrador) {
                    Administrador a = (Administrador) p;
                    salida.writeUTF(a.getTurno());
                    salida.writeUTF(a.getTipo());
                } else {
                    VendedorDulceria v = (VendedorDulceria) p;
                    salida.writeUTF(v.getTurno());
                    salida.writeUTF(v.getDiaDescanso());
                }
            }
        }
    }

    public void cargar() throws IOException {
        cuentas.clear();
        File archivo = new File(Rutas.CUENTAS);
        try {
            if (!archivo.exists()) {
                cuentas.add(new Administrador("Admin", "Del", "Sistema", "elAdministrador",
                        "3l4dm1n", "admin@cine.com", "0000000000",
                        Empleado.MATUTINO, Administrador.ENTRE_SEMANA));
                guardar();
                return;
            }
            try (DataInputStream lectura = new DataInputStream(new FileInputStream(archivo))) {
                int cantidad = lectura.readInt();
                for (int indice = 0; indice < cantidad; indice++) {
                    int tipo = lectura.readInt();

                    String nombre = lectura.readUTF();
                    String apellidoP = lectura.readUTF();
                    String apellidoM = lectura.readUTF();
                    String nickname = lectura.readUTF();
                    String contrasenia = lectura.readUTF();
                    String correo = lectura.readUTF();
                    String numCelular = lectura.readUTF();

                    if (tipo == 1) {
                        int edad = lectura.readInt();
                        String tarjeta = lectura.readUTF();
                        cuentas.add(new Cliente(nombre, apellidoP, apellidoM, nickname,
                                contrasenia, correo, numCelular, edad, tarjeta));
                    } else if (tipo == 2) {
                        String turno = lectura.readUTF();
                        String tipoAdmin = lectura.readUTF();
                        cuentas.add(new Administrador(nombre, apellidoP, apellidoM, nickname,
                                contrasenia, correo, numCelular, turno, tipoAdmin));
                    } else {
                        String turno = lectura.readUTF();
                        String dia = lectura.readUTF();
                        cuentas.add(new VendedorDulceria(nombre, apellidoP, apellidoM, nickname,
                                contrasenia, correo, numCelular, turno, dia));
                    }
                }
            }
        } catch (ValorInvalidoException e) {
            throw new IOException("Archivo de cuentas con datos no validos: " + e.getMessage());
        }
    }
}
