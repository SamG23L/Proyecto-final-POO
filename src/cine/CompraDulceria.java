package cine;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

/**
 * Compra en dulceria (punto 7.3 de la especificacion). Muestra los combos y la
 * orden personalizada, pide los sabores, simula el pago, muestra el resumen de
 * la orden y deja a un hilo preparando la orden en segundo plano.
 */
public class CompraDulceria {
    private Cliente cliente;
    private GestorCuentas gestor;
    private PreciosDulceria precios;

    /**
     * Crea la compra para un cliente.
     *
     * @param cliente cliente que compra
     * @param gestor  gestor de cuentas, de donde se eligen los vendedores
     */
    public CompraDulceria(Cliente cliente, GestorCuentas gestor) {
        this.cliente = cliente;
        this.gestor = gestor;
    }

    /**
     * Muestra el menu de dulceria, arma la orden que elija el cliente y la
     * compra. Si el cliente elige regresar, vuelve al menu del cliente.
     */
    public void comprar() {
        try {
            precios = new PreciosDulceria();
        } catch (IOException e) {
            System.out.println("No se pudo leer la lista de precios: " + e.getMessage());
            Entrada.esperarTecla();
            return;
        }

        System.out.println("\n--- Dulceria ---");
        System.out.println("A. Combo amix: palomitas y dos refrescos tamano jumbo");
        System.out.println("B. Combo nachos: palomitas, dos refrescos y nachos tamano jumbo");
        System.out.println("C. Combo buen trio: palomitas, tres refrescos y nachos tamano mega");
        System.out.println("D. Combo que me ves: palomitas, refresco y nachos jumbo");
        System.out.println("E. Orden personalizada");
        System.out.println("R. Regresar al menu del cliente");

        String opcion = "";
        while (!opcion.matches("[A-ER]")) {
            opcion = Entrada.leerTexto("Elige una opcion: ").trim().toUpperCase();
            if (!opcion.matches("[A-ER]")) {
                System.out.println("Opcion no valida.");
            }
        }

        String tipo;
        Combo contenido;
        if (opcion.equals("R")) {
            return;
        } else if (opcion.equals("A")) {
            tipo = OrdenDulceria.COMBO_AMIX;
            contenido = armarCombo("jumbo", 2, false);
        } else if (opcion.equals("B")) {
            tipo = OrdenDulceria.COMBO_NACHOS;
            contenido = armarCombo("jumbo", 2, true);
        } else if (opcion.equals("C")) {
            tipo = OrdenDulceria.COMBO_BUEN_TRIO;
            contenido = armarCombo("mega", 3, true);
        } else if (opcion.equals("D")) {
            tipo = OrdenDulceria.COMBO_QUE_ME_VES;
            contenido = armarCombo("jumbo", 1, true);
        } else {
            tipo = OrdenDulceria.PERSONALIZADA;
            contenido = armarPersonalizada();
        }

        if (contenido.estaVacio()) {
            System.out.println("\nNo elegiste ningun producto, la compra se cancelo.");
            Entrada.esperarTecla();
            return;
        }

        OrdenDulceria orden = new OrdenDulceria(tipo, contenido, cliente);

        SimulacionPago.simular();
        mostrarResumen(orden);
        guardarClaveDelCliente(orden);

        Thread hiloPreparacion = new Thread(new HiloPreparacionOrden(orden, gestor));
        hiloPreparacion.start();

        System.out.println("\nRevisa la seccion de notificaciones para saber cuando tu orden de dulceria este lista");
        Entrada.esperarTecla();
    }

    /**
     * Arma un combo: pregunta el sabor de las palomitas y de cada refresco.
     *
     * @param tamano            tamano de todos los productos del combo
     * @param cantidadRefrescos cuantos refrescos lleva
     * @param conNachos         true si el combo lleva nachos
     * @return el combo armado
     */
    private Combo armarCombo(String tamano, int cantidadRefrescos, boolean conNachos) {
        String saborPalomitas = elegirOpcion("Sabor de las palomitas", Palomitas.SABORES);
        Palomitas palomitas = new Palomitas(tamano, saborPalomitas, precios);

        ArrayList<Refresco> refrescos = new ArrayList<>();
        for (int indice = 1; indice <= cantidadRefrescos; indice++) {
            String saborRefresco = elegirOpcion("Sabor del refresco " + indice, Refresco.SABORES);
            refrescos.add(new Refresco(tamano, saborRefresco, precios));
        }

        Nachos nachos = null;
        if (conNachos) {
            nachos = new Nachos(tamano, precios);
        }
        return new Combo(palomitas, refrescos, nachos);
    }

    /**
     * Arma una orden personalizada: muestra los precios y pregunta producto por
     * producto si se quiere incluir.
     *
     * @return el combo con los productos elegidos, que puede quedar vacio
     */
    private Combo armarPersonalizada() {
        precios.mostrarLista();
        Palomitas palomitas = null;
        ArrayList<Refresco> refrescos = new ArrayList<>();
        Nachos nachos = null;

        if (Entrada.leerSiNo("\n¿Quieres palomitas?")) {
            String tamano = elegirOpcion("Tamano de las palomitas", Palomitas.TAMANOS);
            String sabor = elegirOpcion("Sabor de las palomitas", Palomitas.SABORES);
            palomitas = new Palomitas(tamano, sabor, precios);
        }
        if (Entrada.leerSiNo("¿Quieres refresco?")) {
            String tamano = elegirOpcion("Tamano del refresco", Refresco.TAMANOS);
            String sabor = elegirOpcion("Sabor del refresco", Refresco.SABORES);
            refrescos.add(new Refresco(tamano, sabor, precios));
        }
        if (Entrada.leerSiNo("¿Quieres nachos?")) {
            String tamano = elegirOpcion("Tamano de los nachos", Nachos.TAMANOS);
            nachos = new Nachos(tamano, precios);
        }
        return new Combo(palomitas, refrescos, nachos);
    }

    /**
     * Muestra una lista numerada y pide elegir una opcion.
     *
     * @param titulo   texto que se muestra antes de la lista
     * @param opciones opciones entre las que se elige
     * @return la opcion elegida
     */
    private String elegirOpcion(String titulo, String[] opciones) {
        System.out.println("\n" + titulo + ":");
        for (int indice = 0; indice < opciones.length; indice++) {
            System.out.println((indice + 1) + ". " + opciones[indice]);
        }
        int numero = Entrada.leerEnteroEnRango("Elige una opcion: ", 1, opciones.length);
        return opciones[numero - 1];
    }

    /**
     * Muestra la pantalla con el resumen de la orden.
     *
     * @param orden orden que se compro
     */
    private void mostrarResumen(OrdenDulceria orden) {
        System.out.println("\n--- Resumen de tu pedido de dulceria ---");
        System.out.println("Tipo de orden: " + orden.getTipoOrden());
        System.out.print(orden.getContenido().getDescripcion());
        if (!orden.getTipoOrden().equals(OrdenDulceria.PERSONALIZADA)) {
            System.out.println("(Incluye 10% de descuento por combo)");
        }
        System.out.println("Precio total: $" + String.format("%.2f", orden.getPrecioTotal()));
        System.out.println("Clave de compra: " + orden.getClave());
    }

    /**
     * Agrega la clave de la orden al archivo de ordenes de dulceria del cliente,
     * que se usa despues en la seccion de notificaciones.
     *
     * @param orden orden que se compro
     */
    private void guardarClaveDelCliente(OrdenDulceria orden) {
        try {
            Rutas.crearCarpeta();
            try (PrintWriter escritor = new PrintWriter(
                    new FileWriter(Rutas.ordenesDulceria(cliente.getNickname()), true))) {
                escritor.println(orden.getClave());
            }
        } catch (IOException e) {
            System.out.println("No se pudo guardar la orden en tu historial: " + e.getMessage());
        }
    }
}
