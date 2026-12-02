package cine;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;

/**
 * Administra las funciones de cine. Las funciones se guardan en archivos de texto,
 * uno por fecha (ArchivosAplicacion/Funciones/funciones_AAAAMMDD.txt). Cada linea
 * representa una funcion con el formato:
 * <pre>ID|Sala|hhmm|TituloPelicula|AsientosVendidos</pre>
 * donde AsientosVendidos es una lista separada por comas (o "-" si no hay vendidos).
 * <p>
 * Los archivos se leen cada vez que se consultan, para que los cambios hechos desde
 * cualquier menu (administrador o cliente) siempre esten actualizados.
 */
public class GestorFunciones {
    private GestorPeliculas gestorPeliculas;

    /**
     * @param gestorPeliculas gestor con las peliculas ya cargadas
     */
    public GestorFunciones(GestorPeliculas gestorPeliculas) {
        this.gestorPeliculas = gestorPeliculas;
    }

    /**
     * Obtiene las funciones de una fecha ordenadas por hora.
     *
     * @param fecha fecha a consultar
     * @return lista de funciones (vacia si no hay)
     * @throws IOException si no se puede leer el archivo
     */
    public synchronized ArrayList<FuncionCine> getFunciones(LocalDate fecha) throws IOException {
        ArrayList<FuncionCine> funciones = new ArrayList<>();
        File archivo = new File(Rutas.archivoFunciones(fecha.format(FuncionCine.FORMATO_ID_FECHA)));
        if (!archivo.exists()) {
            return funciones;
        }
        try (BufferedReader lector = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = lector.readLine()) != null) {
                if (linea.trim().isEmpty()) {
                    continue;
                }
                String[] partes = linea.split("\\|");
                if (partes.length < 5) {
                    continue;
                }
                Pelicula pelicula = gestorPeliculas.buscar(partes[3]);
                if (pelicula == null) {
                    continue;
                }
                try {
                    Sala sala = Sala.desdeCodigo(partes[1]);
                    LocalTime hora = LocalTime.parse(partes[2], FuncionCine.FORMATO_ID_HORA);
                    FuncionCine funcion = new FuncionCine(pelicula, sala, fecha, hora);
                    if (!partes[4].equals("-")) {
                        String[] asientos = partes[4].split(",");
                        for (int i = 0; i < asientos.length; i++) {
                            funcion.venderAsiento(asientos[i]);
                        }
                    }
                    funciones.add(funcion);
                } catch (ValorInvalidoException | java.time.format.DateTimeParseException e) {
                    System.out.println("Se omitio una funcion con datos no validos: " + linea);
                }
            }
        }
        Collections.sort(funciones);
        return funciones;
    }

    /**
     * Obtiene las funciones de una fecha en una sala especifica.
     *
     * @param fecha fecha a consultar
     * @param sala  sala a consultar
     * @return funciones ordenadas por hora
     * @throws IOException si no se puede leer el archivo
     */
    public ArrayList<FuncionCine> getFunciones(LocalDate fecha, Sala sala) throws IOException {
        ArrayList<FuncionCine> todas = getFunciones(fecha);
        ArrayList<FuncionCine> deLaSala = new ArrayList<>();
        for (int i = 0; i < todas.size(); i++) {
            if (todas.get(i).getSala() == sala) {
                deLaSala.add(todas.get(i));
            }
        }
        return deLaSala;
    }

    /**
     * Obtiene todas las funciones registradas en todas las fechas.
     *
     * @return lista de funciones
     * @throws IOException si no se puede leer algun archivo
     */
    public ArrayList<FuncionCine> getTodasLasFunciones() throws IOException {
        ArrayList<FuncionCine> todas = new ArrayList<>();
        File carpeta = new File(Rutas.CARPETA_FUNCIONES);
        File[] archivos = carpeta.listFiles();
        if (archivos == null) {
            return todas;
        }
        for (int i = 0; i < archivos.length; i++) {
            String nombre = archivos[i].getName();
            if (nombre.matches("funciones_\\d{8}\\.txt")) {
                LocalDate fecha = LocalDate.parse(nombre.substring(10, 18), FuncionCine.FORMATO_ID_FECHA);
                todas.addAll(getFunciones(fecha));
            }
        }
        return todas;
    }

    /**
     * Verifica que la funcion tenga al menos media hora de separacion con las demas
     * funciones de la misma sala y fecha, y la guarda en su archivo.
     *
     * @param nueva funcion a registrar
     * @throws HorarioOcupadoException si choca con otra funcion
     * @throws IOException             si no se puede leer o escribir el archivo
     */
    public synchronized void registrar(FuncionCine nueva) throws HorarioOcupadoException, IOException {
        ArrayList<FuncionCine> funciones = getFunciones(nueva.getFecha());
        for (int i = 0; i < funciones.size(); i++) {
            FuncionCine existente = funciones.get(i);
            if (existente.getSala() == nueva.getSala() && nueva.seTraslapaCon(existente)) {
                throw new HorarioOcupadoException("La funcion de " + nueva.getHoraInicio() + " a "
                        + nueva.getHoraFin() + " choca con \"" + existente.getPelicula().getTitulo()
                        + "\" (" + existente.getHoraInicio() + " - " + existente.getHoraFin()
                        + "). Debe haber al menos 30 minutos entre funciones.");
            }
        }
        funciones.add(nueva);
        guardar(nueva.getFecha(), funciones);
    }

    /**
     * Actualiza en el archivo los asientos vendidos de una funcion ya registrada.
     * Util para la compra de boletos (punto 7.2).
     *
     * @param funcion funcion con sus asientos vendidos actualizados
     * @throws IOException si no se puede escribir el archivo
     */
    public synchronized void actualizar(FuncionCine funcion) throws IOException {
        ArrayList<FuncionCine> funciones = getFunciones(funcion.getFecha());
        for (int i = 0; i < funciones.size(); i++) {
            if (funciones.get(i).getId().equals(funcion.getId())) {
                funciones.set(i, funcion);
            }
        }
        guardar(funcion.getFecha(), funciones);
    }

    /**
     * Escribe el archivo de texto de una fecha.
     */
    private void guardar(LocalDate fecha, ArrayList<FuncionCine> funciones) throws IOException {
        Rutas.crearCarpeta();
        Collections.sort(funciones);
        String ruta = Rutas.archivoFunciones(fecha.format(FuncionCine.FORMATO_ID_FECHA));
        try (PrintWriter escritor = new PrintWriter(new FileWriter(ruta))) {
            for (int i = 0; i < funciones.size(); i++) {
                FuncionCine f = funciones.get(i);
                String vendidos = f.getAsientosVendidos().isEmpty() ? "-"
                        : String.join(",", f.getAsientosVendidos());
                escritor.println(f.getId() + "|" + f.getSala().getCodigo() + "|"
                        + f.getHoraInicio().format(FuncionCine.FORMATO_ID_HORA) + "|"
                        + f.getPelicula().getTitulo() + "|" + vendidos);
            }
        }
    }
}
