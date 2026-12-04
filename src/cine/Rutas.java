package cine;

import java.io.File;

/**
 * Guarda las rutas de los archivos y carpetas que utiliza la aplicacion.
 */
public class Rutas {
    /** Carpeta donde se guardan todos los archivos de la aplicacion. */
    public static final String CARPETA = "ArchivosAplicacion";
    /** Archivo de bytes con las cuentas de usuario. */
    public static final String CUENTAS = CARPETA + File.separator + "cuentas.dat";
    /** Archivo de texto con las peliculas registradas. */
    public static final String PELICULAS = CARPETA + File.separator + "peliculas.txt";
    /** Archivo de texto con los precios de los productos de la dulceria. */
    public static final String PRECIOS_DULCERIA = CARPETA + File.separator + "precios_dulceria.txt";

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
     * Igual que {@link #funciones(String)}; existe porque otras clases usan este nombre.
     *
     * @param fecha fecha con formato AAAAMMDD
     * @return ruta del archivo de funciones de esa fecha
     */
    public static String archivoFunciones(String fecha) {
        return funciones(fecha);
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

    /**
     * Igual que {@link #historial(String)}; existe porque otras clases usan este nombre.
     *
     * @param nickname nombre de usuario del vendedor
     * @return ruta del archivo de historial de ese vendedor
     */
    public static String archivoHistorial(String nickname) {
        return historial(nickname);
    }

    /**
     * Obtiene la ruta del archivo de notificacion de una orden de dulceria. La
     * clave lleva dos puntos, que Windows no permite en nombres de archivo, por
     * eso se cambian por guiones bajos.
     *
     * @param clave clave de la orden, por ejemplo HFG:20261203:1747
     * @return ruta del archivo, por ejemplo ArchivosAplicacion/notificacion_HFG_20261203_1747.txt
     */
    public static String archivoNotificacion(String clave) {
        return CARPETA + File.separator + "notificacion_" + clave.replace(":", "_") + ".txt";
    }

    /**
     * Obtiene la ruta del archivo con las claves de las ordenes de dulceria
     * que ha comprado un cliente.
     *
     * @param nickname nombre de usuario del cliente
     * @return ruta del archivo, por ejemplo ArchivosAplicacion/ordenes_dulceria_juanp.txt
     */
    public static String ordenesDulceria(String nickname) {
        return CARPETA + File.separator + "ordenes_dulceria_" + nickname + ".txt";
    }

    /**
     * Obtiene la ruta del archivo con las compras de boletos de un cliente.
     *
     * @param nickname nombre de usuario del cliente
     * @return ruta del archivo, por ejemplo ArchivosAplicacion/boletos_juanp.txt
     */
    public static String boletosCliente(String nickname) {
        return CARPETA + File.separator + "boletos_" + nickname + ".txt";
    }
    public static String archivoNotificacion(String claveOrden) {
    String nombreSeguro = claveOrden.replace(":", "_");
    return CARPETA + File.separator + "notif_" + nombreSeguro + ".txt";
}
}
