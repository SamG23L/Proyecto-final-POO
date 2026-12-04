package cine;

/**
 * Simula el pago con tarjeta de una compra: inicia concurrentemente el hilo del
 * banco y el de la barra de progreso, espera a que terminen y muestra la
 * pantalla 3 segundos mas. Se usa en la compra de boletos y en la de dulceria.
 */
public class SimulacionPago {

    /**
     * Ejecuta la simulacion y regresa cuando ya termino.
     */
    public static void simular() {
        HiloBanco banco = new HiloBanco();
        Thread hiloBanco = new Thread(banco);
        Thread hiloBarra = new Thread(new HiloBarraProgreso(banco));
        System.out.println("\nProcesando el pago...");
        hiloBanco.start();
        hiloBarra.start();
        try {
            hiloBanco.join();
            hiloBarra.join();
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
