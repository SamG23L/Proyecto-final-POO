package cine;

/**
 * Palomitas de la dulceria, con su tamano, su sabor y su precio.
 */
public class Palomitas {

    /** Tamanos disponibles de palomitas. */
    public static final String[] TAMANOS = {"mediana", "grande", "jumbo", "mega"};
    /** Sabores disponibles de palomitas. */
    public static final String[] SABORES = {"mantequilla", "queso", "jalapeño"};

    private String tamano;
    private String sabor;
    private double precio;

    /**
     * Crea unas palomitas y busca su precio en la lista de precios.
     *
     * @param tamano  uno de los tamanos de TAMANOS
     * @param sabor   uno de los sabores de SABORES
     * @param precios lista de precios de la dulceria
     */
    public Palomitas(String tamano, String sabor, PreciosDulceria precios) {
        this.tamano = tamano;
        this.sabor = sabor;
        this.precio = precios.getPrecio("palomitas " + tamano);
    }

    /**
     * Regresa el tamano.
     *
     * @return tamano de las palomitas
     */
    public String getTamano() {
        return tamano;
    }

    /**
     * Regresa el sabor.
     *
     * @return sabor de las palomitas
     */
    public String getSabor() {
        return sabor;
    }

    /**
     * Regresa el precio.
     *
     * @return precio de las palomitas
     */
    public double getPrecio() {
        return precio;
    }

    /**
     * Regresa las palomitas como texto.
     *
     * @return texto con tamano y sabor
     */
    @Override
    public String toString() {
        return "Palomitas " + tamano + " sabor " + sabor;
    }
}
