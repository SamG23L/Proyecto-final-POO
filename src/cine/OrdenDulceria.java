package cine;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Orden de dulceria que compra un cliente. Guarda el tipo de orden (alguno de
 * los combos o una orden personalizada), lo que contiene, su precio y la clave
 * de compra, que se arma con las iniciales del comprador y la fecha y hora de
 * la compra.
 */
public class OrdenDulceria {

    /** Tipo de orden: combo amix. */
    public static final String COMBO_AMIX = "Combo amix";
    /** Tipo de orden: combo nachos. */
    public static final String COMBO_NACHOS = "Combo nachos";
    /** Tipo de orden: combo buen trio. */
    public static final String COMBO_BUEN_TRIO = "Combo buen trio";
    /** Tipo de orden: combo que me ves. */
    public static final String COMBO_QUE_ME_VES = "Combo que me ves";
    /** Tipo de orden: orden personalizada. */
    public static final String PERSONALIZADA = "Orden personalizada";

    private static final DateTimeFormatter FORMATO_CLAVE = DateTimeFormatter.ofPattern("yyyyMMdd:HHmm");

    private String tipoOrden;
    private String descripcion;
    private double precioTotal;
    private String nicknameComprador;
    private LocalDateTime fechaHoraCreacion;
    private String clave;

    /**
     * Crea una orden de dulceria. La fecha de creacion es el momento en que se
     * crea el objeto y con ella se genera la clave de compra.
     *
     * @param tipoOrden   una de las constantes de tipo de esta clase
     * @param descripcion texto con lo que contiene la orden
     * @param precioTotal precio total de la orden
     * @param comprador   cliente que hace la compra
     */
    public OrdenDulceria(String tipoOrden, String descripcion, double precioTotal, Cliente comprador) {
        this.tipoOrden = tipoOrden;
        this.descripcion = descripcion;
        this.precioTotal = precioTotal;
        this.nicknameComprador = comprador.getNickname();
        this.fechaHoraCreacion = LocalDateTime.now();
        this.clave = comprador.getIniciales() + ":" + fechaHoraCreacion.format(FORMATO_CLAVE);
    }

    /**
     * Regresa el tipo de orden.
     *
     * @return uno de los tipos definidos como constantes en esta clase
     */
    public String getTipoOrden() {
        return tipoOrden;
    }

    /**
     * Regresa lo que contiene la orden.
     *
     * @return descripcion de la orden
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Regresa el precio total.
     *
     * @return precio total de la orden
     */
    public double getPrecioTotal() {
        return precioTotal;
    }

    /**
     * Regresa el nickname del cliente que compro la orden.
     *
     * @return nickname del comprador
     */
    public String getNicknameComprador() {
        return nicknameComprador;
    }

    /**
     * Regresa la fecha y hora en que se genero la orden.
     *
     * @return fecha y hora de creacion
     */
    public LocalDateTime getFechaHoraCreacion() {
        return fechaHoraCreacion;
    }

    /**
     * Regresa la clave de compra, con el formato
     * InicialesDelComprador:AAAAMMDD:hhmm.
     *
     * @return clave de la orden
     */
    public String getClave() {
        return clave;
    }
}
