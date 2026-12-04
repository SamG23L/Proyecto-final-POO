package cine;

import java.util.ArrayList;

/**
 * Conjunto de productos de dulceria: unas palomitas, uno o mas refrescos y
 * unos nachos. Sirve para los combos y tambien para la orden personalizada,
 * en la que alguno de los productos puede no estar incluido.
 */
public class Combo {
    private Palomitas palomitas;
    private ArrayList<Refresco> refrescos;
    private Nachos nachos;

    /**
     * Crea un combo.
     *
     * @param palomitas palomitas del combo, o null si no lleva
     * @param refrescos lista de refrescos, vacia si no lleva
     * @param nachos    nachos del combo, o null si no lleva
     */
    public Combo(Palomitas palomitas, ArrayList<Refresco> refrescos, Nachos nachos) {
        this.palomitas = palomitas;
        this.refrescos = refrescos;
        this.nachos = nachos;
    }

    /**
     * Regresa las palomitas.
     *
     * @return las palomitas, o null si no lleva
     */
    public Palomitas getPalomitas() {
        return palomitas;
    }

    /**
     * Regresa los refrescos.
     *
     * @return lista de refrescos, vacia si no lleva
     */
    public ArrayList<Refresco> getRefrescos() {
        return refrescos;
    }

    /**
     * Regresa los nachos.
     *
     * @return los nachos, o null si no lleva
     */
    public Nachos getNachos() {
        return nachos;
    }

    /**
     * Indica si el combo no tiene ningun producto.
     *
     * @return true si no lleva palomitas, refrescos ni nachos
     */
    public boolean estaVacio() {
        return palomitas == null && refrescos.isEmpty() && nachos == null;
    }

    /**
     * Suma el precio de cada producto, sin descuento.
     *
     * @return suma de los precios de los productos
     */
    public double getSubtotal() {
        double suma = 0;
        if (palomitas != null) {
            suma = suma + palomitas.getPrecio();
        }
        for (int indice = 0; indice < refrescos.size(); indice++) {
            suma = suma + refrescos.get(indice).getPrecio();
        }
        if (nachos != null) {
            suma = suma + nachos.getPrecio();
        }
        return suma;
    }

    /**
     * Regresa lo que contiene el combo, un producto por linea.
     *
     * @return texto con los productos
     */
    public String getDescripcion() {
        String texto = "";
        if (palomitas != null) {
            texto = texto + "  - " + palomitas + "\n";
        }
        for (int indice = 0; indice < refrescos.size(); indice++) {
            texto = texto + "  - " + refrescos.get(indice) + "\n";
        }
        if (nachos != null) {
            texto = texto + "  - " + nachos + "\n";
        }
        return texto;
    }
}
