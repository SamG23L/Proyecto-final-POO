package cine;

/**
 * Representa una funcion de cine con su pelicula, sala, fecha, hora y asientos.
 */
public class Funcion {
    private Pelicula pelicula;
    private Sala sala;
    private String fecha;
    private int hora;
    private int minuto;

    /**
     * Crea una funcion nueva con todos sus asientos disponibles.
     *
     * @param pelicula pelicula que se va a proyectar
     * @param nombreSala nombre de la sala ("A", "B" o "VIP")
     * @param fecha    fecha con formato AAAAMMDD
     * @param hora     hora de inicio (0 a 23)
     * @param minuto   minuto de inicio (0 a 59)
     */
    public Funcion(Pelicula pelicula, String nombreSala, String fecha, int hora, int minuto) {
        this.pelicula = pelicula;
        this.sala = new Sala(nombreSala);
        this.fecha = fecha;
        this.hora = hora;
        this.minuto = minuto;
    }

    /**
     * Obtiene la pelicula de la funcion.
     *
     * @return objeto Pelicula asignado
     */
    public Pelicula getPelicula() {
        return pelicula;
    }

    /**
     * Cambia la pelicula de la funcion.
     *
     * @param pelicula nueva pelicula
     */
    public void setPelicula(Pelicula pelicula) {
        this.pelicula = pelicula;
    }

    /**
     * Obtiene el objeto Sala de la funcion.
     *
     * @return objeto Sala con los asientos
     */
    public Sala getObjetoSala() {
        return sala;
    }

    /**
     * Obtiene el nombre de la sala ("A", "B" o "VIP").
     *
     * @return nombre de la sala
     */
    public String getSala() {
        return sala.getNombre();
    }

    /**
     * Cambia la sala de la funcion.
     *
     * @param nombreSala nuevo nombre de sala ("A", "B" o "VIP")
     */
    public void setSala(String nombreSala) {
        this.sala = new Sala(nombreSala);
    }

    /**
     * Obtiene la fecha de la funcion.
     *
     * @return fecha en formato AAAAMMDD
     */
    public String getFecha() {
        return fecha;
    }

    /**
     * Cambia la fecha de la funcion.
     *
     * @param fecha nueva fecha en formato AAAAMMDD
     */
    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    /**
     * Obtiene la hora de inicio.
     *
     * @return hora de inicio (0 a 23)
     */
    public int getHora() {
        return hora;
    }

    /**
     * Cambia la hora de inicio.
     *
     * @param hora nueva hora (0 a 23)
     */
    public void setHora(int hora) {
        this.hora = hora;
    }

    /**
     * Obtiene el minuto de inicio.
     *
     * @return minuto de inicio (0 a 59)
     */
    public int getMinuto() {
        return minuto;
    }

    /**
     * Cambia el minuto de inicio.
     *
     * @param minuto nuevo minuto (0 a 59)
     */
    public void setMinuto(int minuto) {
        this.minuto = minuto;
    }

    /**
     * Calcula en que minuto del dia empieza la funcion.
     *
     * @return minuto de inicio contado desde las 00:00
     */
    public int getInicio() {
        return hora * 60 + minuto;
    }

    /**
     * Calcula en que minuto del dia termina la pelicula.
     *
     * @return minuto de termino contado desde las 00:00
     */
    public int getFin() {
        return getInicio() + pelicula.getDuracionEnMinutos();
    }

    /**
     * Revisa si esta funcion y otra no tienen al menos 30 minutos libres entre ellas.
     *
     * @param otra otra funcion de la misma sala y fecha
     * @return true si los horarios se empalman o tienen menos de 30 minutos de diferencia
     */
    public boolean seEmpalmaCon(Funcion otra) {
        boolean empiezaDespues = this.getInicio() >= otra.getFin() + 30;
        boolean terminaAntes = this.getFin() + 30 <= otra.getInicio();
        return !empiezaDespues && !terminaAntes;
    }

    /**
     * Genera el identificador unico de la funcion.
     *
     * @return ID con formato InicialesDelTitulo:AAAAMMDD:hhmm:Sala
     */
    public String getId() {
        return pelicula.getIniciales() + ":" + fecha + ":"
                + String.format("%02d%02d", hora, minuto) + ":" + sala.getNombre();
    }

    /**
     * Devuelve el horario de inicio y fin con formato "hh:mm - hh:mm".
     *
     * @return texto con el horario de la funcion
     */
    public String getHorario() {
        int fin = getFin() % (24 * 60);
        return String.format("%02d:%02d - %02d:%02d", hora, minuto, fin / 60, fin % 60);
    }

    /**
     * Devuelve la informacion resumida de la funcion para mostrar en listas.
     *
     * @return texto con horario, titulo de la pelicula, asientos libres e ID
     */
    @Override
    public String toString() {
        return getHorario() + "  " + pelicula.getTitulo()
                + "  [Disponibles: " + sala.contarDisponibles() + "]"
                + "  (ID: " + getId() + ")";
    }
}