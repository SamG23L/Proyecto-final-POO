package cine;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Administra las peliculas registradas y su almacenamiento en un archivo de bytes
 * (ArchivosAplicacion/peliculas.dat).
 */
public class GestorPeliculas {
    private ArrayList<Pelicula> peliculas;

    /** Crea un gestor vacio. Usar {@link #cargar()} para leer el archivo. */
    public GestorPeliculas() {
        peliculas = new ArrayList<>();
    }

    /** @return copia de la lista de peliculas */
    public ArrayList<Pelicula> getPeliculas() {
        return new ArrayList<>(peliculas);
    }

    /**
     * Busca una pelicula por titulo (sin distinguir mayusculas).
     *
     * @param titulo titulo a buscar
     * @return la pelicula o null si no existe
     */
    public Pelicula buscar(String titulo) {
        for (int i = 0; i < peliculas.size(); i++) {
            if (peliculas.get(i).getTitulo().equalsIgnoreCase(titulo.trim())) {
                return peliculas.get(i);
            }
        }
        return null;
    }

    /**
     * Registra una pelicula y guarda el archivo.
     *
     * @param pelicula pelicula nueva
     * @return false si ya existia una pelicula con el mismo titulo
     * @throws IOException si no se pudo guardar
     */
    public boolean registrar(Pelicula pelicula) throws IOException {
        if (buscar(pelicula.getTitulo()) != null) {
            return false;
        }
        peliculas.add(pelicula);
        guardar();
        return true;
    }

    /**
     * Escribe todas las peliculas en el archivo de bytes.
     *
     * @throws IOException si ocurre un error de escritura
     */
    public void guardar() throws IOException {
        Rutas.crearCarpeta();
        try (DataOutputStream salida = new DataOutputStream(new FileOutputStream(Rutas.PELICULAS))) {
            salida.writeInt(peliculas.size());
            for (int i = 0; i < peliculas.size(); i++) {
                Pelicula p = peliculas.get(i);
                salida.writeUTF(p.getTitulo());
                ArrayList<String> generos = p.getGeneros();
                salida.writeInt(generos.size());
                for (int g = 0; g < generos.size(); g++) {
                    salida.writeUTF(generos.get(g));
                }
                salida.writeUTF(p.getSinopsis());
                salida.writeInt(p.getDuracionHoras());
                salida.writeInt(p.getDuracionMinutos());
            }
        }
    }

    /**
     * Lee las peliculas del archivo de bytes. Si el archivo no existe la lista queda vacia.
     *
     * @throws IOException si el archivo no se puede leer o tiene datos no validos
     */
    public void cargar() throws IOException {
        peliculas.clear();
        File archivo = new File(Rutas.PELICULAS);
        if (!archivo.exists()) {
            return;
        }
        try (DataInputStream lectura = new DataInputStream(new FileInputStream(archivo))) {
            int cantidad = lectura.readInt();
            for (int i = 0; i < cantidad; i++) {
                String titulo = lectura.readUTF();
                int numGeneros = lectura.readInt();
                ArrayList<String> generos = new ArrayList<>();
                for (int g = 0; g < numGeneros; g++) {
                    generos.add(lectura.readUTF());
                }
                String sinopsis = lectura.readUTF();
                int horas = lectura.readInt();
                int minutos = lectura.readInt();
                peliculas.add(new Pelicula(titulo, generos, sinopsis, horas, minutos));
            }
        } catch (ValorInvalidoException e) {
            throw new IOException("Archivo de peliculas con datos no validos: " + e.getMessage());
        }
    }
}
