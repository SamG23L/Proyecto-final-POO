package cine;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Maneja la lista de cuentas del sistema. Registra y busca cuentas, y las
 * guarda y lee de un archivo de bytes
 */

public class GestorCuentas {
    private ArrayList<Persona> cuentas;

     /**
     * Crea el gestor con la lista de cuentas vacia. Para llenarla hay que llamar
     * a cargar().
     */

    public GestorCuentas() {
        cuentas = new ArrayList<>();
    }

     /**
     * Regresa la lista de cuentas registradas.
     *
     * @return todas las cuentas (clientes, administradores y vendedores)
     */

    public ArrayList<Persona> getCuentas() {
        return cuentas;
    }

    /**
     * Busca una cuenta cuyo nickname y contrasenia coincidan a la vez
     *
     * @param nickname    nombre de usuario escrito
     * @param contrasenia contrasenia escrita
     * @return la cuenta encontrada, o null si no coincide ninguna
     */

    public Persona autenticar(String nickname, String contrasenia) {
        for (int indice = 0; indice < cuentas.size(); indice++) {
            Persona p = cuentas.get(indice);
            if (p.getNickname().equals(nickname) && p.getContrasenia().equals(contrasenia)) {
                return p;
            }
        }
        return null;
    }

     /**
     * Indica si ya existe una cuenta con esa combinacion de nickname y contrasenia
     *
     * @param nickname    nombre de usuario
     * @param contrasenia contrasenia
     * @return true si la combinacion ya esta registrada
     */

    public boolean existeCombinacion(String nickname, String contrasenia) {
        return autenticar(nickname, contrasenia) != null;
    }

     /**
     * Agrega una cuenta nueva y guarda el archivo. No la agrega si ya existe esa
     * combinacion de nickname y contrasenia
     *
     * @param nueva cuenta que se quiere registrar
     * @return true si se registro, false si la combinacion ya existia
     * @throws IOException si no se puede escribir el archivo
     */

    public boolean registrar(Persona nueva) throws IOException {
        if (existeCombinacion(nueva.getNickname(), nueva.getContrasenia())) {
            return false;
        }
        cuentas.add(nueva);
        guardar();
        return true;
    }

    /**
     * Regresa solo las cuentas de vendedores de dulceria
     *
     * @return lista de vendedores de dulceria
     */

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

     /**
     * Escribe todas las cuentas en el archivo de bytes. Para cada cuenta guarda
     * primero un numero de tipo (1 cliente, 2 administrador, 3 vendedor), luego
     * los datos de Persona y al final los datos propios de ese tipo
     *
     * @throws IOException si no se puede escribir el archivo
     */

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

     /**
     * Lee las cuentas del archivo en el mismo orden en que se guardaron, si el
     * archivo no existe, crea la cuenta del administrador inicial y lo guarda
     *
     * @throws IOException si no se puede leer el archivo o sus datos no son validos
     */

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
