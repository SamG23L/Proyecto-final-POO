package cine;

/**
 * Representa una pelicula registrada en la cartelera del cine.
 */
public class Pelicula {
    private String titulo;
    private String generos;
    private String sinopsis;
    private int horas;
    private int minutos;

    /**
     * Crea una pelicula con todos sus datos.
     *
     * @param titulo   nombre de la pelicula
     * @param generos  generos de la pelicula separados por coma
     * @param sinopsis resumen breve de la historia
     * @param horas    horas que dura la pelicula
     * @param minutos  minutos extra que dura la pelicula
     */
    public Pelicula(String titulo, String generos, String sinopsis, int horas, int minutos) {
        this.titulo = titulo;
        this.generos = generos;
        this.sinopsis = sinopsis;
        this.horas = horas;
        this.minutos = minutos;
    }

    /**
     * Obtiene el titulo de la pelicula.
     *
     * @return nombre de la pelicula
     */
    public String getTitulo() {
        return titulo;
    }

    /**
     * Cambia el titulo de la pelicula.
     *
     * @param titulo nuevo nombre de la pelicula
     */
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    /**
     * Obtiene los generos de la pelicula.
     *
     * @return texto con los generos
     */
    public String getGeneros() {
        return generos;
    }

    /**
     * Cambia los generos de la pelicula.
     *
     * @param generos nuevos generos
     */
    public void setGeneros(String generos) {
        this.generos = generos;
    }

    /**
     * Obtiene la sinopsis de la pelicula.
     *
     * @return texto con la sinopsis
     */
    public String getSinopsis() {
        return sinopsis;
    }

    /**
     * Cambia la sinopsis de la pelicula.
     *
     * @param sinopsis nueva sinopsis
     */
    public void setSinopsis(String sinopsis) {
        this.sinopsis = sinopsis;
    }

    /**
     * Obtiene las horas de duracion.
     *
     * @return numero de horas
     */
    public int getHoras() {
        return horas;
    }

    /**
     * Cambia las horas de duracion.
     *
     * @param horas nuevo numero de horas
     */
    public void setHoras(int horas) {
        this.horas = horas;
    }

    /**
     * Obtiene los minutos de duracion.
     *
     * @return numero de minutos
     */
    public int getMinutos() {
        return minutos;
    }

    /**
     * Cambia los minutos de duracion.
     *
     * @param minutos nuevo numero de minutos
     */
    public void setMinutos(int minutos) {
        this.minutos = minutos;
    }

    /**
     * Calcula la duracion total de la pelicula en minutos.
     *
     * @return duracion total en minutos
     */
    public int getDuracionEnMinutos() {
        return horas * 60 + minutos;
    }

    /**
     * Obtiene la primera letra de cada palabra del titulo en mayusculas.
     *
     * @return iniciales del titulo (por ejemplo, "ERL" para "El Rey Leon")
     */
    public String getIniciales() {
        String iniciales = "";
        String[] palabras = titulo.split(" ");
        for (int i = 0; i < palabras.length; i++) {
            if (!palabras[i].isEmpty()) {
                iniciales = iniciales + palabras[i].charAt(0);
            }
        }
        return iniciales.toUpperCase();
    }

    /**
     * Devuelve los datos de la pelicula listos para mostrarse en pantalla.
     *
     * @return texto con titulo, generos, sinopsis y duracion
     */
    @Override
    public String toString() {
        return "Titulo: " + titulo
                + "\nGeneros: " + generos
                + "\nSinopsis: " + sinopsis
                + "\nDuracion: " + String.format("%02d:%02d", horas, minutos);
    }
}