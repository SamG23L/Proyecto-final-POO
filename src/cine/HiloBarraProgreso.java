package cine;

/**
 * Hilo que imprime un caracter cada medio segundo, simulando una barra de
 * progreso. Termina cuando el hilo del banco termina.
 */
public class HiloBarraProgreso implements Runnable {
    private HiloBanco banco;

    /**
     * Crea la barra de progreso.
     *
     * @param banco hilo del banco; la barra termina cuando este termine
     */
    public HiloBarraProgreso(HiloBanco banco) {
        this.banco = banco;
    }

    /**
     * Imprime un caracter cada medio segundo mientras el banco no termine.
     */
    @Override
    public void run() {
        try {
            while (!banco.isTerminado()) {
                System.out.print("#");
                System.out.flush();
                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println();
    }
}
