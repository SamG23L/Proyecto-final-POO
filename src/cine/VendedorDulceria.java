package cine;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;

/**
 * Empleado que atiende las ordenes de la dulceria. Cada vendedor tiene un archivo
 * de texto con el historial de ordenes que ha atendido
 * (ArchivosAplicacion/Historiales/historial_nickname.txt).
 */
public class VendedorDulceria extends Empleado {
    private static final long serialVersionUID = 1L;

    /** Dias validos de descanso. */
    public static final String[] DIAS = {"lunes", "martes", "miercoles", "jueves",
            "viernes", "sabado", "domingo"};

    private String diaDescanso;

    /**
     * Crea un vendedor de dulceria.
     *
     * @param nombre      nombre(s)
     * @param apellidoP   apellido paterno
     * @param apellidoM   apellido materno
     * @param nickname    nickname de la cuenta
     * @param contrasenia contrasenia de la cuenta
     * @param correo      correo electronico
     * @param numCelular  numero de celular
     * @param turno       matutino, vespertino o nocturno
     * @param diaDescanso dia de descanso
     * @throws ValorInvalidoException si el turno o el dia no son validos
     */
    public VendedorDulceria(String nombre, String apellidoP, String apellidoM, String nickname,
            String contrasenia, String correo, String numCelular, String turno,
            String diaDescanso) throws ValorInvalidoException {
        super(nombre, apellidoP, apellidoM, nickname, contrasenia, correo, numCelular, turno);
        setDiaDescanso(diaDescanso);
    }

    /** @return dia de descanso */
    public String getDiaDescanso() {
        return diaDescanso;
    }

    /**
     * @param diaDescanso dia de la semana (lunes a domingo, sin acentos)
     * @throws ValorInvalidoException si no es un dia valido
     */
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

    /** @return ruta del archivo de historial de este vendedor */
    public String getRutaHistorial() {
        return Rutas.archivoHistorial(getNickname());
    }

    /**
     * Lee el archivo de historial de ordenes de este vendedor.
     *
     * @return lineas del historial (vacia si aun no ha atendido ordenes)
     * @throws IOException si no se puede leer el archivo
     */
    public synchronized ArrayList<String> leerHistorial() throws IOException {
        ArrayList<String> lineas = new ArrayList<>();
        File archivo = new File(getRutaHistorial());
        if (!archivo.exists()) {
            return lineas;
        }
        try (BufferedReader lector = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = lector.readLine()) != null) {
                if (!linea.trim().isEmpty()) {
                    lineas.add(linea);
                }
            }
        }
        return lineas;
    }

    @Override
    public String getTipoDeCuenta() {
        return "Vendedor de dulcería";
    }
    /**
 * Simula el tiempo de preparacion de una orden (entre 10 y 15 segundos).
 *
 * @throws InterruptedException si el hilo es interrumpido
 */
    private void simularPreparacion() throws InterruptedException {
        int segundos = 10 + new Random().nextInt(6); // 10 a 15 segundos
        Thread.sleep(segundos * 1000L);
    }
    
    public String prepararComboAmix(OrdenDulceria orden) throws InterruptedException {
        simularPreparacion();
        return "Combo amix (palomitas y 2 refrescos jumbo) - Clave: " + orden.getClave();
    }
    
    public String prepararComboNachos(OrdenDulceria orden) throws InterruptedException {
        simularPreparacion();
        return "Combo nachos (palomitas, 2 refrescos y nachos jumbo) - Clave: " + orden.getClave();
    }
    
    public String prepararComboBuenTrio(OrdenDulceria orden) throws InterruptedException {
        simularPreparacion();
        return "Combo buen trio (palomitas, 3 refrescos y nachos mega) - Clave: " + orden.getClave();
    }
    
    public String prepararComboQueMeVes(OrdenDulceria orden) throws InterruptedException {
        simularPreparacion();
        return "Combo que me ves (palomitas, refresco y nachos jumbo) - Clave: " + orden.getClave();
    }
    
    public String prepararOrdenPersonalizada(OrdenDulceria orden) throws InterruptedException {
        simularPreparacion();
        return "Orden personalizada - Clave: " + orden.getClave();
    }
    /**
     * Agrega al archivo de historial del vendedor el registro de una orden atendida.
     *
     * @param orden           orden atendida
     * @param fechaAsignacion fecha y hora en que se asigno la orden
     * @param fechaInicio     fecha y hora en que empezo la preparacion
     * @param fechaFin        fecha y hora en que termino la preparacion
     * @throws IOException si ocurre un error al escribir el archivo
     */
    public synchronized void registrarEnHistorial(OrdenDulceria orden,
            LocalDateTime fechaAsignacion,
            LocalDateTime fechaInicio,
            LocalDateTime fechaFin) throws IOException {
        Rutas.crearCarpeta();
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        try (PrintWriter escritor = new PrintWriter(new FileWriter(getRutaHistorial(), true))) {
            escritor.println("Orden generada: " + orden.getFechaHoraCreacion().format(formato)
                    + "Tipo: " + orden.getTipoOrden()
                    + "Clave: " + orden.getClave());
            escritor.println("  Asignada: " + fechaAsignacion.format(formato));
            escritor.println("  Inicio de preparacion: " + fechaInicio.format(formato));
            escritor.println("  Fin de preparacion: " + fechaFin.format(formato));
        }
    }
}
