package cine;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

/**
 * Administra el guardado y la lectura de las peliculas en el archivo peliculas.txt.
 */
public class GestorPeliculas {
    private ArrayList<Pelicula> peliculas;

    /**
     * Crea un gestor con una lista vacia de peliculas.
     */
    public GestorPeliculas() {
        peliculas = new ArrayList<>();
    }

    /**
     * Devuelve la lista completa de peliculas cargadas.
     *
     * @return lista de peliculas
     */
    public ArrayList<Pelicula> getPeliculas() {
        return peliculas;
    }

    /**
     * Busca una pelicula por su nombre sin importar mayusculas o minusculas.
     *
     * @param titulo nombre de la pelicula a buscar
     * @return la pelicula encontrada, o null si no existe
     */
    public Pelicula buscar(String titulo) {
        for (int i = 0; i < peliculas.size(); i++) {
            if (peliculas.get(i).getTitulo().equalsIgnoreCase(titulo)) {
                return peliculas.get(i);
            }
        }
        return null;
    }

    /**
     * Guarda una pelicula nueva en el archivo de texto y la agrega a la lista.
     *
     * @param p pelicula que se va a registrar
     * @throws IOException si ocurre un error al escribir en el archivo
     */
    public void registrar(Pelicula p) throws IOException {
        Rutas.crearCarpeta();
        try (PrintWriter escritor = new PrintWriter(new FileWriter(Rutas.PELICULAS, true))) {
            escritor.println(p.getTitulo() + ";" + p.getGeneros() + ";" + p.getSinopsis()
                    + ";" + p.getHoras() + ";" + p.getMinutos());
        }
        peliculas.add(p);
    }

    /**
     * Lee todas las peliculas desde el archivo peliculas.txt.
     *
     * @throws IOException si ocurre un error al leer el archivo
     */
    public void cargar() throws IOException {
        peliculas.clear();
        File archivo = new File(Rutas.PELICULAS);
        if (!archivo.exists()) {
            return;
        }
        try (BufferedReader lector = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = lector.readLine()) != null) {
                String[] datos = linea.split(";");
                if (datos.length == 5) {
                    int horas = Integer.parseInt(datos[3]);
                    int minutos = Integer.parseInt(datos[4]);
                    peliculas.add(new Pelicula(datos[0], datos[1], datos[2], horas, minutos));
                }
            }
        }
    }
}