package cine;

import java.util.Random;

/**
 * Hilo que simula el cargo a la tarjeta bancaria del cliente. Imprime tres
 * leyendas con una pausa de entre 2 y 5 segundos entre cada una.
 */
public class HiloBanco implements Runnable {
    private volatile boolean terminado;

    /**
     * Crea el hilo del banco, todavia sin terminar.
     */
    public HiloBanco() {
        terminado = false;
    }

    /**
     * Indica si el hilo ya termino la transaccion.
     *
     * @return true cuando se imprimio "transaccion finalizada"
     */
    public boolean isTerminado() {
        return terminado;
    }

    /**
     * Imprime las leyendas de la transaccion con pausas entre ellas.
     */
    @Override
    public void run() {
        String[] leyendas = {"estableciendo conexion con el banco",
                "haciendo el cargo correspondiente",
                "transaccion finalizada"};
        Random aleatorio = new Random();
        try {
            for (int indice = 0; indice < leyendas.length; indice++) {
                System.out.println("\n" + leyendas[indice]);
                if (indice < leyendas.length - 1) {
                    Thread.sleep(2000 + aleatorio.nextInt(3001));
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        terminado = true;
    }
}
