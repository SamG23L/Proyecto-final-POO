package cine;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Random;

/**
 * Hilo encargado de simular la asignacion y preparacion de una orden de dulceria
 * en segundo plano, actualizando el archivo de notificacion del cliente y el
 * historial del vendedor asignado (punto 8 de la especificacion).
 */
public class HiloPreparacionOrden implements Runnable {
    private static final DateTimeFormatter FORMATO_NOTIFICACION =
            DateTimeFormatter.ofPattern("yyyyMMdd:HHmm");

    private OrdenDulceria orden;
    private GestorCuentas gestorCuentas;
    private Random aleatorio;

    /**
     * Crea el hilo de preparacion para una orden de dulceria.
     *
     * @param orden         orden recien comprada por el cliente
     * @param gestorCuentas gestor de cuentas para obtener los vendedores registrados
     */
    public HiloPreparacionOrden(OrdenDulceria orden, GestorCuentas gestorCuentas) {
        this.orden = orden;
        this.gestorCuentas = gestorCuentas;
        this.aleatorio = new Random();
    }

    @Override
    public void run() {
        try {
            // 1. Crear archivo de notificacion inicial (en proceso)
            escribirNotificacion(
                    "Estamos trabajando arduamente para que tus alimentos sean deliciosos. "
                    + "Por favor, espera un poco mas =D");

            // 2. Pausa de 20 a 40 segundos antes de asignar la orden a un vendedor
            pausarSegundos(20, 40);
            VendedorDulceria vendedor = seleccionarVendedor();
            if (vendedor == null) {
                return; // No hay cuentas de vendedor registradas
            }
            LocalDateTime fechaAsignacion = LocalDateTime.now();

            // 3. Pausa de 20 a 30 segundos antes de empezar a preparar
            pausarSegundos(20, 30);
            LocalDateTime fechaInicio = LocalDateTime.now();
            atenderSegunTipo(vendedor);
            LocalDateTime fechaFin = LocalDateTime.now();

            // 4. Pausa de 10 a 15 segundos mientras se prepara la orden
            pausarSegundos(10, 15);
            LocalDateTime fechaFin = LocalDateTime.now();

            // 5. Actualizar inmediatamente la notificacion del cliente
            String mensajeListo = "Hola, soy " + vendedor.getNombreCompleto()
                    + ". Ya esta lista tu orden de dulceria. Puedes pasar a recogerla "
                    + "en la fila de dulceria para ventas de la app. "
                    + fechaFin.format(FORMATO_NOTIFICACION);
            escribirNotificacion(mensajeListo);

            // 6. Actualizar el historial del vendedor
            vendedor.registrarEnHistorial(orden, fechaAsignacion, fechaInicio, fechaFin);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (IOException e) {
            // Evitamos imprimir en consola para no interrumpir el menu del cliente
        }
    }

    /**
     * Elige aleatoriamente uno de los vendedores de dulceria registrados.
     *
     * @return vendedor seleccionado, o null si no existe ninguno
     */
    private VendedorDulceria seleccionarVendedor() {
        ArrayList<VendedorDulceria> vendedores = gestorCuentas.getVendedores();
        if (vendedores.isEmpty()) {
            return null;
        }
        int indice = aleatorio.nextInt(vendedores.size());
        return vendedores.get(indice);
    }

    /**
     * Invoca el metodo correspondiente del vendedor segun el tipo de orden.
     *
     * @param vendedor vendedor asignado
     */
    private void atenderSegunTipo(VendedorDulceria vendedor) throws InterruptedException {
        switch (orden.getTipoOrden()) {
            case OrdenDulceria.COMBO_AMIX:
                vendedor.prepararComboAmix(orden);
                break;
            case OrdenDulceria.COMBO_NACHOS:
                vendedor.prepararComboNachos(orden);
                break;
            case OrdenDulceria.COMBO_BUEN_TRIO:
                vendedor.prepararComboBuenTrio(orden);
                break;
            case OrdenDulceria.COMBO_QUE_ME_VES:
                vendedor.prepararComboQueMeVes(orden);
                break;
            default:
                vendedor.prepararOrdenPersonalizada(orden);
                break;
        }
    }

    /**
     * Pausa el hilo una cantidad aleatoria de segundos entre min y max (inclusive).
     *
     * @param minSegundos limite inferior en segundos
     * @param maxSegundos limite superior en segundos
     * @throws InterruptedException si el hilo es interrumpido
     */
    private void pausarSegundos(int minSegundos, int maxSegundos) throws InterruptedException {
        int segundos = minSegundos + aleatorio.nextInt(maxSegundos - minSegundos + 1);
        Thread.sleep(segundos * 1000L);
    }

    /**
     * Crea o sobrescribe el archivo de notificacion de esta orden.
     *
     * @param mensaje contenido a escribir
     * @throws IOException si ocurre un error de escritura
     */
    private void escribirNotificacion(String mensaje) throws IOException {
        Rutas.crearCarpeta();
        String ruta = Rutas.archivoNotificacion(orden.getClave());
        try (PrintWriter escritor = new PrintWriter(new FileWriter(ruta, false))) {
            escritor.println(mensaje);
        }
    }
}
