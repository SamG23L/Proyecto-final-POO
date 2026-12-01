package cine;

import java.io.*;

public class Rutas {
    public static final String CARPETA = "ArchivosAplicacion";
    public static final String CUENTAS = CARPETA + File.separator + "cuentas.dat";

    public static void crearCarpeta() {
        new File(CARPETA).mkdirs();
    }
}
