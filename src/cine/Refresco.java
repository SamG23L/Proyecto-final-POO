package cine;

/**
 * Refresco de la dulceria, con su tamano, su sabor y su precio.
 */
public class Refresco {

    /** Tamanos disponibles de refresco. */
    public static final String[] TAMANOS = {"mediano", "grande", "jumbo", "mega"};
    /** Sabores disponibles de refresco. */
    public static final String[] SABORES = {"cola", "cola-light", "naranja", "manzana", "toronja"};

    private String tamano;
    private String sabor;
    private double precio;

    /**
     * Crea un refresco y busca su precio en la lista de precios.
     *
     * @param tamano  uno de los tamanos de TAMANOS
     * @param sabor   uno de los sabores de SABORES
     * @param precios lista de precios de la dulceria
     */
    public Refresco(String tamano, String sabor, PreciosDulceria precios) {
        this.tamano = tamano;
        this.sabor = sabor;
        this.precio = precios.getPrecio("refresco " + tamano);
    }

    /**
     * Regresa el tamano.
     *
     * @return tamano del refresco
     */
    public String getTamano() {
        return tamano;
    }

    /**
     * Regresa el sabor.
     *
     * @return sabor del refresco
     */
    public String getSabor() {
        return sabor;
    }

    /**
     * Regresa el precio.
     *
     * @return precio del refresco
     */
    public double getPrecio() {
        return precio;
    }

    /**
     * Regresa el refresco como texto.
     *
     * @return texto con tamano y sabor
     */
    @Override
    public String toString() {
        return "Refresco " + tamano + " sabor " + sabor;
    }
}
