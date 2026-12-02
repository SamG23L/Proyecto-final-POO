package cine;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.Set;
import java.util.TreeSet;

/**
 * Funcion de cine. Se compone de una pelicula, una sala, una fecha, un horario
 * de inicio y el conjunto de asientos vendidos.
 */
public class FuncionCine implements Comparable<FuncionCine> {
    /** Formato AAAAMMDD usado en ID y archivos. */
    public static final DateTimeFormatter FORMATO_ID_FECHA = DateTimeFormatter.ofPattern("yyyyMMdd");
    /** Formato hhmm usado en ID y archivos. */
    public static final DateTimeFormatter FORMATO_ID_HORA = DateTimeFormatter.ofPattern("HHmm");
    /** Formato dd/MM/yyyy para mostrar fechas. */
    public static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private Pelicula pelicula;
    private Sala sala;
    private LocalDate fecha;
    private LocalTime horaInicio;
    private Set<String> asientosVendidos;

    /**
     * Crea una funcion sin asientos vendidos.
     *
     * @param pelicula   pelicula que se exhibe
     * @param sala       sala de la funcion
     * @param fecha      fecha de la funcion
     * @param horaInicio hora de inicio
     */
    public FuncionCine(Pelicula pelicula, Sala sala, LocalDate fecha, LocalTime horaInicio) {
        this.pelicula = pelicula;
        this.sala = sala;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.asientosVendidos = new TreeSet<>();
    }

    /** @return pelicula de la funcion */
    public Pelicula getPelicula() {
        return pelicula;
    }

    /** @param pelicula nueva pelicula */
    public void setPelicula(Pelicula pelicula) {
        this.pelicula = pelicula;
    }

    /** @return sala de la funcion */
    public Sala getSala() {
        return sala;
    }

    /** @param sala nueva sala */
    public void setSala(Sala sala) {
        this.sala = sala;
    }

    /** @return fecha de la funcion */
    public LocalDate getFecha() {
        return fecha;
    }

    /** @param fecha nueva fecha */
    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    /** @return hora de inicio */
    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    /** @param horaInicio nueva hora de inicio */
    public void setHoraInicio(LocalTime horaInicio) {
        this.horaInicio = horaInicio;
    }

    /** @return minuto del dia en que inicia (0 a 1439) */
    public int getMinutoInicio() {
        return horaInicio.getHour() * 60 + horaInicio.getMinute();
    }

    /** @return minuto del dia en que termina (puede pasar de 1440 si acaba despues de medianoche) */
    public int getMinutoFin() {
        return getMinutoInicio() + pelicula.getDuracionEnMinutos();
    }

    /** @return hora de termino */
    public LocalTime getHoraFin() {
        return horaInicio.plusMinutes(pelicula.getDuracionEnMinutos());
    }

    /**
     * ID de la funcion: InicialesDelTituloDeLaPelicula:AAAAMMDD:hhmm:Sala
     *
     * @return ID de la funcion
     */
    public String getId() {
        return pelicula.getIniciales() + ":" + fecha.format(FORMATO_ID_FECHA) + ":"
                + horaInicio.format(FORMATO_ID_HORA) + ":" + sala.getCodigo();
    }

    /**
     * Clave de un boleto: InicialesDelTituloDeLaPelicula:AAAAMMDD:hhmm:Sala:Asiento
     *
     * @param asiento asiento del boleto, por ejemplo H7
     * @return clave del boleto
     */
    public String getClaveBoleto(String asiento) {
        return getId() + ":" + asiento.toUpperCase();
    }

    /** @return conjunto (solo lectura) de asientos vendidos */
    public Set<String> getAsientosVendidos() {
        return Collections.unmodifiableSet(asientosVendidos);
    }

    /**
     * @param asiento asiento a consultar
     * @return true si el asiento existe y no ha sido vendido
     */
    public boolean estaDisponible(String asiento) {
        return sala.existeAsiento(asiento) && !asientosVendidos.contains(asiento.toUpperCase());
    }

    /**
     * Marca un asiento como vendido.
     *
     * @param asiento asiento a vender
     * @throws ValorInvalidoException si el asiento no existe o ya fue vendido
     */
    public void venderAsiento(String asiento) throws ValorInvalidoException {
        if (!sala.existeAsiento(asiento)) {
            throw new ValorInvalidoException("El asiento " + asiento + " no existe en la " + sala.getNombre());
        }
        if (!asientosVendidos.add(asiento.toUpperCase())) {
            throw new ValorInvalidoException("El asiento " + asiento + " ya fue vendido");
        }
    }

    /** @return numero de asientos disponibles */
    public int getAsientosDisponibles() {
        return sala.getCapacidad() - asientosVendidos.size();
    }

    /**
     * Indica si esta funcion y otra en la misma sala y fecha respetan al menos
     * media hora de separacion.
     *
     * @param otra otra funcion
     * @return true si hay conflicto de horario
     */
    public boolean seTraslapaCon(FuncionCine otra) {
        final int SEPARACION = 30;
        boolean despues = getMinutoInicio() >= otra.getMinutoFin() + SEPARACION;
        boolean antes = getMinutoFin() + SEPARACION <= otra.getMinutoInicio();
        return !(despues || antes);
    }

    @Override
    public int compareTo(FuncionCine otra) {
        return horaInicio.compareTo(otra.horaInicio);
    }

    @Override
    public String toString() {
        return pelicula.getTitulo() + " (" + pelicula.getGenerosTexto() + ") | "
                + sala.getNombre() + " | " + fecha.format(FORMATO_FECHA) + " | "
                + horaInicio + " - " + getHoraFin() + " | ID: " + getId()
                + " | Disponibles: " + getAsientosDisponibles() + "/" + sala.getCapacidad();
    }
}
