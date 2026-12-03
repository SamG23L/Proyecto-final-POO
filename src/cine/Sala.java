package cine;

/**
 * Representa una sala de cine y la distribucion de sus asientos.
 */
public class Sala {
    private String nombre;
    private boolean[][] asientos;

    /**
     * Crea una sala con la cantidad de filas y asientos que pide el sistema.
     *
     * @param nombre nombre de la sala ("A", "B" o "VIP")
     */
    public Sala(String nombre) {
        this.nombre = nombre;
        if (nombre.equalsIgnoreCase("A")) {
            // Filas A a J (10 filas), 15 lugares por fila
            asientos = new boolean[10][15];
        } else if (nombre.equalsIgnoreCase("B")) {
            // Filas A a D (4 filas) con 7 lugares; filas E a J (6 filas) con 15 lugares
            asientos = new boolean[10][];
            for (int i = 0; i < 4; i++) {
                asientos[i] = new boolean[7];
            }
            for (int i = 4; i < 10; i++) {
                asientos[i] = new boolean[15];
            }
        } else {
            // Sala VIP: filas A a H (8 filas), 6 lugares por fila
            asientos = new boolean[8][6];
        }
    }

    /**
     * Obtiene el nombre de la sala.
     *
     * @return nombre de la sala ("A", "B" o "VIP")
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Cambia el nombre de la sala.
     *
     * @param nombre nuevo nombre de la sala
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene la matriz de asientos (false = disponible, true = vendido).
     *
     * @return matriz con el estado de cada asiento
     */
    public boolean[][] getAsientos() {
        return asientos;
    }

    /**
     * Convierte los asientos de la sala a un texto para guardarlo en archivo.
     * Usa '0' para asiento disponible y '1' para asiento vendido, separando filas con '/'.
     *
     * @return texto con el estado de todos los asientos
     */
    public String asientosATexto() {
        StringBuilder texto = new StringBuilder();
        for (int i = 0; i < asientos.length; i++) {
            if (i > 0) {
                texto.append("/");
            }
            for (int j = 0; j < asientos[i].length; j++) {
                texto.append(asientos[i][j] ? '1' : '0');
            }
        }
        return texto.toString();
    }

    /**
     * Carga el estado de los asientos desde un texto guardado en archivo.
     *
     * @param texto texto con '0' y '1' separados por '/'
     */
    public void cargarAsientosDesdeTexto(String texto) {
        String[] filas = texto.split("/");
        for (int i = 0; i < filas.length && i < asientos.length; i++) {
            for (int j = 0; j < filas[i].length() && j < asientos[i].length; j++) {
                asientos[i][j] = (filas[i].charAt(j) == '1');
            }
        }
    }

    /**
     * Cuenta cuantos asientos siguen disponibles en la sala.
     *
     * @return numero de asientos libres
     */
    public int contarDisponibles() {
        int libres = 0;
        for (int i = 0; i < asientos.length; i++) {
            for (int j = 0; j < asientos[i].length; j++) {
                if (!asientos[i][j]) {
                    libres++;
                }
            }
        }
        return libres;
    }
}