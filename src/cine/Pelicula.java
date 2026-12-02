package cine;

import java.util.ArrayList;

/**
 * Representa una pelicula de la cartelera del cine.
 */
public class Pelicula {
    private String titulo;
    private ArrayList<String> generos;
    private String sinopsis;
    private int duracionHoras;
    private int duracionMinutos;

    /**
     * Crea una pelicula validando sus datos.
     *
     * @param titulo          titulo de la pelicula
     * @param generos         lista de generos (al menos uno)
     * @param sinopsis        sinopsis de la pelicula
     * @param duracionHoras   horas de duracion
     * @param duracionMinutos minutos de duracion (0 a 59)
     * @throws ValorInvalidoException si algun dato no es valido
     */
    public Pelicula(String titulo, ArrayList<String> generos, String sinopsis,
            int duracionHoras, int duracionMinutos) throws ValorInvalidoException {
        setTitulo(titulo);
        setGeneros(generos);
        setSinopsis(sinopsis);
        setDuracion(duracionHoras, duracionMinutos);
    }

    /** @return titulo de la pelicula */
    public String getTitulo() {
        return titulo;
    }

    /**
     * @param titulo titulo no vacio y sin el caracter '|'
     * @throws ValorInvalidoException si el titulo no es valido
     */
    public void setTitulo(String titulo) throws ValorInvalidoException {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new ValorInvalidoException("El titulo no puede estar vacio");
        }
        if (titulo.contains("|")) {
            throw new ValorInvalidoException("El titulo no puede contener el caracter |");
        }
        this.titulo = titulo.trim();
    }

    /** @return copia de la lista de generos */
    public ArrayList<String> getGeneros() {
        return new ArrayList<>(generos);
    }

    /**
     * @param generos lista con al menos un genero
     * @throws ValorInvalidoException si la lista esta vacia
     */
    public void setGeneros(ArrayList<String> generos) throws ValorInvalidoException {
        if (generos == null || generos.isEmpty()) {
            throw new ValorInvalidoException("La pelicula debe tener al menos un genero");
        }
        this.generos = new ArrayList<>(generos);
    }

    /** @return generos separados por coma */
    public String getGenerosTexto() {
        return String.join(", ", generos);
    }

    /** @return sinopsis de la pelicula */
    public String getSinopsis() {
        return sinopsis;
    }

    /**
     * @param sinopsis sinopsis no vacia
     * @throws ValorInvalidoException si esta vacia
     */
    public void setSinopsis(String sinopsis) throws ValorInvalidoException {
        if (sinopsis == null || sinopsis.trim().isEmpty()) {
            throw new ValorInvalidoException("La sinopsis no puede estar vacia");
        }
        this.sinopsis = sinopsis.trim();
    }

    /** @return horas de duracion */
    public int getDuracionHoras() {
        return duracionHoras;
    }

    /** @return minutos de duracion */
    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    /**
     * Asigna la duracion de la pelicula.
     *
     * @param horas   horas (0 a 9)
     * @param minutos minutos (0 a 59)
     * @throws ValorInvalidoException si la duracion no es valida o es cero
     */
    public void setDuracion(int horas, int minutos) throws ValorInvalidoException {
        if (horas < 0 || horas > 9 || minutos < 0 || minutos > 59 || horas * 60 + minutos == 0) {
            throw new ValorInvalidoException("Duracion no valida: " + horas + ":" + minutos);
        }
        this.duracionHoras = horas;
        this.duracionMinutos = minutos;
    }

    /** @return duracion total en minutos */
    public int getDuracionEnMinutos() {
        return duracionHoras * 60 + duracionMinutos;
    }

    /** @return duracion con formato hh:mm */
    public String getDuracionTexto() {
        return String.format("%02d:%02d", duracionHoras, duracionMinutos);
    }

    /**
     * Obtiene las iniciales del titulo (primera letra o digito de cada palabra, en mayusculas).
     * Por ejemplo, "El Rey Leon" devuelve "ERL".
     *
     * @return iniciales del titulo
     */
    public String getIniciales() {
        StringBuilder iniciales = new StringBuilder();
        String[] palabras = titulo.split("\\s+");
        for (int i = 0; i < palabras.length; i++) {
            String palabra = palabras[i];
            for (int j = 0; j < palabra.length(); j++) {
                char c = palabra.charAt(j);
                if (Character.isLetterOrDigit(c)) {
                    iniciales.append(Character.toUpperCase(c));
                    break;
                }
            }
        }
        return iniciales.toString();
    }

    @Override
    public String toString() {
        return "Titulo: " + titulo
                + "\nGeneros: " + getGenerosTexto()
                + "\nDuracion: " + getDuracionTexto()
                + "\nSinopsis: " + sinopsis;
    }
}
