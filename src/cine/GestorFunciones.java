package cine;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

/**
 * Administra el guardado y la lectura de las funciones de cine por fecha.
 * Guarda cada funcion en la linea: id;titulo;sala;hora;minuto;asientos
 */
public class GestorFunciones {
    private GestorPeliculas gestorPeliculas;

    /**
     * Crea el gestor de funciones conectado con el catalogo de peliculas.
     *
     * @param gestorPeliculas gestor que permite buscar las peliculas por titulo
     */
    public GestorFunciones(GestorPeliculas gestorPeliculas) {
        this.gestorPeliculas = gestorPeliculas;
    }

    /**
     * Lee todas las funciones programadas para una sala en una fecha especifica.
     *
     * @param fecha fecha con formato AAAAMMDD
     * @param sala  nombre de la sala ("A", "B" o "VIP")
     * @return lista con las funciones encontradas
     * @throws IOException si ocurre un error al leer el archivo
     */
    public ArrayList<Funcion> getFunciones(String fecha, String sala) throws IOException {
        ArrayList<Funcion> funciones = new ArrayList<>();
        File archivo = new File(Rutas.funciones(fecha));
        if (!archivo.exists()) {
            return funciones;
        }
        try (BufferedReader lector = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = lector.readLine()) != null) {
                String[] datos = linea.split(";");
                if (datos.length >= 5 && datos[2].equals(sala)) {
                    Pelicula pelicula = gestorPeliculas.buscar(datos[1]);
                    int hora = Integer.parseInt(datos[3]);
                    int minuto = Integer.parseInt(datos[4]);
                    if (pelicula != null) {
                        Funcion funcion = new Funcion(pelicula, sala, fecha, hora, minuto);
                        if (datos.length == 6) {
                            funcion.getObjetoSala().cargarAsientosDesdeTexto(datos[5]);
                        }
                        funciones.add(funcion);
                    }
                }
            }
        }
        return funciones;
    }

    /**
     * Lee las funciones de las tres salas (A, B y VIP) para una fecha.
     *
     * @param fecha fecha con formato AAAAMMDD
     * @return lista con las funciones de ese dia, de todas las salas
     * @throws IOException si ocurre un error al leer el archivo
     */
    public ArrayList<Funcion> getFuncionesDelDia(String fecha) throws IOException {
        ArrayList<Funcion> funciones = new ArrayList<>();
        funciones.addAll(getFunciones(fecha, "A"));
        funciones.addAll(getFunciones(fecha, "B"));
        funciones.addAll(getFunciones(fecha, "VIP"));
        return funciones;
    }

    /**
     * Lee todas las funciones registradas, de todas las fechas y salas. Busca en
     * la carpeta de la aplicacion los archivos funciones_AAAAMMDD.txt.
     *
     * @return lista con todas las funciones programadas
     * @throws IOException si ocurre un error al leer algun archivo
     */
    public ArrayList<Funcion> getTodasLasFunciones() throws IOException {
        ArrayList<Funcion> todas = new ArrayList<>();
        String[] nombres = new File(Rutas.CARPETA).list();
        if (nombres == null) {
            return todas;
        }
        for (int indice = 0; indice < nombres.length; indice++) {
            String nombre = nombres[indice];
            if (nombre.startsWith("funciones_") && nombre.endsWith(".txt")) {
                String fecha = nombre.substring("funciones_".length(), nombre.length() - ".txt".length());
                todas.addAll(getFuncionesDelDia(fecha));
            }
        }
        return todas;
    }

    /**
     * Registra una funcion nueva si cumple con los 30 minutos de separacion
     * y guarda el estado inicial de sus asientos.
     *
     * @param nueva funcion que se desea registrar
     * @throws HorarioOcupadoException si el horario se empalma o termina despues de medianoche
     * @throws IOException si ocurre un error al leer o guardar en el archivo
     */
    public void registrar(Funcion nueva) throws HorarioOcupadoException, IOException {
        if (nueva.getFin() > 24 * 60) {
            throw new HorarioOcupadoException("La funcion termina despues de las 24:00 horas del mismo dia.");
        }
        ArrayList<Funcion> funciones = getFunciones(nueva.getFecha(), nueva.getSala());
        for (int i = 0; i < funciones.size(); i++) {
            Funcion existente = funciones.get(i);
            if (nueva.seEmpalmaCon(existente)) {
                throw new HorarioOcupadoException("Se empalma con " + existente.getPelicula().getTitulo()
                        + " (" + existente.getHorario() + "). Debe haber al menos 30 minutos entre funciones.");
            }
        }
        Rutas.crearCarpeta();
        try (PrintWriter escritor = new PrintWriter(new FileWriter(Rutas.funciones(nueva.getFecha()), true))) {
            escritor.println(nueva.getId() + ";" + nueva.getPelicula().getTitulo() + ";"
                    + nueva.getSala() + ";" + nueva.getHora() + ";" + nueva.getMinuto() + ";"
                    + nueva.getObjetoSala().asientosATexto());
        }
    }

    /**
     * Guarda en el archivo el estado actual de los asientos de una funcion que
     * ya estaba registrada. Se usa despues de vender boletos, para que esos
     * asientos ya no esten disponibles.
     *
     * @param funcion funcion cuyos asientos cambiaron
     * @throws IOException si ocurre un error al leer o escribir el archivo
     */
    public void actualizarAsientos(Funcion funcion) throws IOException {
        File archivo = new File(Rutas.funciones(funcion.getFecha()));
        ArrayList<String> lineas = new ArrayList<>();
        try (BufferedReader lector = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = lector.readLine()) != null) {
                String[] datos = linea.split(";");
                if (datos[0].equals(funcion.getId())) {
                    linea = funcion.getId() + ";" + funcion.getPelicula().getTitulo() + ";"
                            + funcion.getSala() + ";" + funcion.getHora() + ";" + funcion.getMinuto() + ";"
                            + funcion.getObjetoSala().asientosATexto();
                }
                lineas.add(linea);
            }
        }
        try (PrintWriter escritor = new PrintWriter(new FileWriter(archivo, false))) {
            for (int indice = 0; indice < lineas.size(); indice++) {
                escritor.println(lineas.get(indice));
            }
        }
    }
}
