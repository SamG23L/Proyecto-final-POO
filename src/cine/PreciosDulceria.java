package cine;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

/**
 * Lista de precios de los productos de la dulceria. Los precios se leen del
 * archivo de texto precios_dulceria.txt, una linea por producto con el formato
 * producto=precio. Si el archivo no existe, se crea con precios iniciales.
 */
public class PreciosDulceria {
    private ArrayList<String> productos;
    private ArrayList<Double> precios;

    /**
     * Carga los precios del archivo, y lo crea antes si todavia no existe.
     *
     * @throws IOException si no se puede crear o leer el archivo
     */
    public PreciosDulceria() throws IOException {
        productos = new ArrayList<>();
        precios = new ArrayList<>();
        File archivo = new File(Rutas.PRECIOS_DULCERIA);
        if (!archivo.exists()) {
            crearArchivoInicial();
        }
        cargar();
    }

    /**
     * Crea el archivo de precios con los precios que propone el equipo.
     *
     * @throws IOException si no se puede escribir el archivo
     */
    private void crearArchivoInicial() throws IOException {
        Rutas.crearCarpeta();
        try (PrintWriter escritor = new PrintWriter(new FileWriter(Rutas.PRECIOS_DULCERIA))) {
            escritor.println("palomitas mediana=50");
            escritor.println("palomitas grande=70");
            escritor.println("palomitas jumbo=90");
            escritor.println("palomitas mega=110");
            escritor.println("refresco mediano=30");
            escritor.println("refresco grande=40");
            escritor.println("refresco jumbo=50");
            escritor.println("refresco mega=60");
            escritor.println("nachos personal=45");
            escritor.println("nachos jumbo=80");
            escritor.println("nachos mega=110");
        }
    }

    /**
     * Lee el archivo de precios y llena las listas de productos y precios.
     *
     * @throws IOException si no se puede leer el archivo
     */
    private void cargar() throws IOException {
        try (BufferedReader lector = new BufferedReader(new FileReader(Rutas.PRECIOS_DULCERIA))) {
            String linea;
            while ((linea = lector.readLine()) != null) {
                String[] partes = linea.split("=");
                if (partes.length == 2) {
                    try {
                        precios.add(Double.parseDouble(partes[1].trim()));
                        productos.add(partes[0].trim());
                    } catch (NumberFormatException e) {
                        // linea con precio mal escrito: se ignora
                    }
                }
            }
        }
    }

    /**
     * Busca el precio de un producto.
     *
     * @param producto nombre del producto, por ejemplo "palomitas jumbo"
     * @return el precio, o 0 si el producto no esta en el archivo
     */
    public double getPrecio(String producto) {
        for (int indice = 0; indice < productos.size(); indice++) {
            if (productos.get(indice).equals(producto)) {
                return precios.get(indice);
            }
        }
        return 0;
    }

    /**
     * Muestra en pantalla todos los productos con su precio.
     */
    public void mostrarLista() {
        System.out.println("\nPrecios de los productos:");
        for (int indice = 0; indice < productos.size(); indice++) {
            System.out.println("  " + productos.get(indice) + ": $" + String.format("%.2f", precios.get(indice)));
        }
    }
}
