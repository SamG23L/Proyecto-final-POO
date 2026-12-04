package cine;

/**
 * Nachos de la dulceria, con su tamano y su precio.
 */
public class Nachos {

    /** Tamanos disponibles de nachos. */
    public static final String[] TAMANOS = {"personal", "jumbo", "mega"};

    private String tamano;
    private double precio;

    /**
     * Crea unos nachos y busca su precio en la lista de precios.
     *
     * @param tamano  uno de los tamanos de TAMANOS
     * @param precios lista de precios de la dulceria
     */
    public Nachos(String tamano, PreciosDulceria precios) {
        this.tamano = tamano;
        this.precio = precios.getPrecio("nachos " + tamano);
    }

    /**
     * Regresa el tamano.
     *
     * @return tamano de los nachos
     */
    public String getTamano() {
        return tamano;
    }

    /**
     * Regresa el precio.
     *
     * @return precio de los nachos
     */
    public double getPrecio() {
        return precio;
    }

    /**
     * Regresa los nachos como texto.
     *
     * @return texto con el tamano
     */
    @Override
    public String toString() {
        return "Nachos " + tamano;
    }
}
