package cine;

import java.io.*;

/**
 * Centraliza las rutas de los archivos que usa la aplicacion.
 * Todos los archivos se guardan dentro de la carpeta ArchivosAplicacion,
 * ubicada en el directorio desde donde se ejecuta el programa.
 */
public class Rutas {
    /** Carpeta raiz de los archivos de la aplicacion. */
    public static final String CARPETA = "ArchivosAplicacion";
    /** Archivo de bytes con las cuentas de usuario. */
    public static final String CUENTAS = CARPETA + File.separator + "cuentas.dat";
    /** Archivo de bytes con las peliculas dadas de alta. */
    public static final String PELICULAS = CARPETA + File.separator + "peliculas.dat";
    /** Carpeta con un archivo de texto de funciones por cada fecha. */
    public static final String CARPETA_FUNCIONES = CARPETA + File.separator + "Funciones";
    /** Carpeta con el historial de ordenes de cada vendedor de dulceria. */
    public static final String CARPETA_HISTORIALES = CARPETA + File.separator + "Historiales";
    /** Carpeta con las notificaciones de ordenes de dulceria para los clientes. */
    public static final String CARPETA_NOTIFICACIONES = CARPETA + File.separator + "Notificaciones";

    /**
     * Crea la carpeta principal y sus subcarpetas si no existen.
     */
    public static void crearCarpeta() {
        new File(CARPETA).mkdirs();
        new File(CARPETA_FUNCIONES).mkdirs();
        new File(CARPETA_HISTORIALES).mkdirs();
        new File(CARPETA_NOTIFICACIONES).mkdirs();
    }

    /**
     * Ruta del archivo de funciones de una fecha.
     *
     * @param fechaAAAAMMDD fecha con formato AAAAMMDD
     * @return ruta del archivo, por ejemplo ArchivosAplicacion/Funciones/funciones_20261203.txt
     */
    public static String archivoFunciones(String fechaAAAAMMDD) {
        return CARPETA_FUNCIONES + File.separator + "funciones_" + fechaAAAAMMDD + ".txt";
    }

    /**
     * Ruta del archivo de historial de ordenes de un vendedor de dulceria.
     *
     * @param nickname nickname del vendedor
     * @return ruta del archivo de historial
     */
    public static String archivoHistorial(String nickname) {
        return CARPETA_HISTORIALES + File.separator + "historial_" + nickname + ".txt";
    }
}
