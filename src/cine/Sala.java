package cine;

import java.util.Set;

/**
 * Salas del cine con su distribucion de asientos.
 * <ul>
 * <li>Sala A: filas A a J, 15 lugares por fila.</li>
 * <li>Sala B: filas A a D con 7 lugares y filas E a J con 15 lugares.</li>
 * <li>Sala VIP: filas A a H, 6 lugares por fila.</li>
 * </ul>
 */
public enum Sala {
    /** Sala A. */
    A("Sala A", "A", 'J'),
    /** Sala B. */
    B("Sala B", "B", 'J'),
    /** Sala VIP. */
    VIP("Sala VIP", "VIP", 'H');

    private final String nombre;
    private final String codigo;
    private final char ultimaFila;

    Sala(String nombre, String codigo, char ultimaFila) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.ultimaFila = ultimaFila;
    }

    /** @return nombre para mostrar, por ejemplo "Sala VIP" */
    public String getNombre() {
        return nombre;
    }

    /** @return codigo usado en los ID de funcion (A, B o VIP) */
    public String getCodigo() {
        return codigo;
    }

    /** @return letra de la ultima fila */
    public char getUltimaFila() {
        return ultimaFila;
    }

    /**
     * Numero de asientos de una fila.
     *
     * @param fila letra de la fila
     * @return cantidad de asientos, o 0 si la fila no existe en esta sala
     */
    public int getAsientosEnFila(char fila) {
        fila = Character.toUpperCase(fila);
        if (fila < 'A' || fila > ultimaFila) {
            return 0;
        }
        switch (this) {
            case A:
                return 15;
            case B:
                return fila <= 'D' ? 7 : 15;
            default:
                return 6;
        }
    }

    /** @return total de asientos de la sala */
    public int getCapacidad() {
        int total = 0;
        for (char fila = 'A'; fila <= ultimaFila; fila++) {
            total += getAsientosEnFila(fila);
        }
        return total;
    }

    /**
     * Indica si un asiento (por ejemplo "H7") existe en la sala.
     *
     * @param asiento clave del asiento
     * @return true si existe
     */
    public boolean existeAsiento(String asiento) {
        if (asiento == null || asiento.length() < 2) {
            return false;
        }
        char fila = Character.toUpperCase(asiento.charAt(0));
        try {
            int numero = Integer.parseInt(asiento.substring(1));
            return numero >= 1 && numero <= getAsientosEnFila(fila);
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Construye la distribucion de asientos de la sala marcando los vendidos con [XX].
     *
     * @param vendidos asientos vendidos (por ejemplo "H7")
     * @return texto con la distribucion
     */
    public String getDistribucion(Set<String> vendidos) {
        StringBuilder sb = new StringBuilder();
        sb.append("              ======= PANTALLA =======\n");
        for (char fila = 'A'; fila <= ultimaFila; fila++) {
            sb.append(fila).append("  ");
            int asientos = getAsientosEnFila(fila);
            for (int n = 1; n <= asientos; n++) {
                String clave = "" + fila + n;
                if (vendidos.contains(clave)) {
                    sb.append("[XX]");
                } else {
                    sb.append(String.format("[%02d]", n));
                }
            }
            sb.append('\n');
        }
        sb.append("[XX] = vendido");
        return sb.toString();
    }

    /**
     * Busca una sala por su codigo.
     *
     * @param codigo A, B o VIP
     * @return la sala correspondiente
     * @throws ValorInvalidoException si el codigo no existe
     */
    public static Sala desdeCodigo(String codigo) throws ValorInvalidoException {
        for (Sala s : values()) {
            if (s.codigo.equalsIgnoreCase(codigo.trim())) {
                return s;
            }
        }
        throw new ValorInvalidoException("Sala no valida: " + codigo);
    }
}
