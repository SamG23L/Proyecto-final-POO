package cine;

import java.io.File;

/**
 * Guarda las rutas de los archivos y carpetas que utiliza la aplicacion.
 */
public class Rutas {
    public static final String CARPETA = "ArchivosAplicacion";
    public static final String CUENTAS = CARPETA + File.separator + "cuentas.dat";
    public static final String PELICULAS = CARPETA + File.separator + "peliculas.txt";

    /**
     * Crea la carpeta principal ArchivosAplicacion si todavia no existe.
     */
    public static void crearCarpeta() {
        new File(CARPETA).mkdirs();
    }

    /**
     * Obtiene la ruta del archivo de funciones para una fecha especifica.
     *
     * @param fecha fecha con formato AAAAMMDD
     * @return ruta del archivo, por ejemplo ArchivosAplicacion/funciones_20261205.txt
     */
    public static String funciones(String fecha) {
        return CARPETA + File.separator + "funciones_" + fecha + ".txt";
    }

    /**
     * Obtiene la ruta del archivo con el historial de pedidos de un vendedor.
     *
     * @param nickname nombre de usuario del vendedor
     * @return ruta del archivo, por ejemplo ArchivosAplicacion/historial_anita.txt
     */
    public static String historial(String nickname) {
        return CARPETA + File.separator + "historial_" + nickname + ".txt";
    }
}