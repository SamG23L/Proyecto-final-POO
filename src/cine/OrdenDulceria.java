package cine;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Orden de dulceria que compra un cliente. Se compone de un combo (o de los
 * productos de una orden personalizada), y guarda el tipo de orden, su precio
 * y la clave de compra, que se arma con las iniciales del comprador y la fecha
 * y hora de la compra.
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
    private Combo contenido;
    private double precioTotal;
    private String nicknameComprador;
    private LocalDateTime fechaHoraCreacion;
    private String clave;

    /**
     * Crea una orden de dulceria. La fecha de creacion es el momento en que se
     * crea el objeto y con ella se genera la clave de compra. Si es un combo se
     * descuenta el 10% a la suma de sus productos; si es personalizada no.
     *
     * @param tipoOrden una de las constantes de tipo de esta clase
     * @param contenido productos de la orden
     * @param comprador cliente que hace la compra
     */
    public OrdenDulceria(String tipoOrden, Combo contenido, Cliente comprador) {
        this.tipoOrden = tipoOrden;
        this.contenido = contenido;
        this.precioTotal = contenido.getSubtotal();
        if (!tipoOrden.equals(PERSONALIZADA)) {
            this.precioTotal = this.precioTotal * 0.9;
        }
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
     * Regresa los productos de la orden.
     *
     * @return el combo con los productos
     */
    public Combo getContenido() {
        return contenido;
    }

    /**
     * Regresa el precio total, ya con descuento si es un combo.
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
