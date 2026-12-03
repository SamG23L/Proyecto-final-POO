package cine;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Lee todo lo que se escribe en el teclado. Tiene un unico Scanner para todo
 * el programa y valida los numeros, para que nadie tenga que repetir esa
 * logica en su propia clase.
 */

public class Entrada {
    private static final Scanner entrada = new Scanner(System.in);


    /**
     * Muestra un mensaje y lee una linea de texto
     *
     * @param mensaje texto que se muestra antes de leer
     * @return lo que escribio el usuario, sin espacios al inicio ni al final
     */
    public static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return entrada.nextLine().trim();
    }

     /**
     * Pide un numero entero y repite la pregunta mientras el usuario escriba
     * algo que no sea un entero
     *
     * @param mensaje texto que se muestra antes de leer
     * @return el numero entero escrito
     */

    public static int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                int valor = entrada.nextInt();
                entrada.nextLine();
                return valor;
            } catch (InputMismatchException e) {
                entrada.nextLine();
                System.out.println("Dato no valido. Escribe un numero entero.");
            }
        }
    }

    /**
     * Pide un numero entero y repite la pregunta hasta que este dentro del rango.
     *
     * @param mensaje texto que se muestra antes de leer
     * @param min     valor minimo permitido
     * @param max     valor maximo permitido
     * @return un entero entre min y max, ambos incluidos
     */

    public static int leerEnteroEnRango(String mensaje, int min, int max) {
        while (true) {
            int valor = leerEntero(mensaje);
            if (valor >= min && valor <= max) {
                return valor;
            }
            System.out.println("Escribe un numero entre " + min + " y " + max + ".");
        }
    }

     /**
     * Hace una pregunta que se responde con si o no y repite hasta que la
     * respuesta sea una de las dos
     *
     * @param mensaje pregunta que se muestra
     * @return true si respondio si, false si respondio no
     */

    public static boolean leerSiNo(String mensaje) {
    while (true) {
        String respuesta = leerTexto(mensaje + " Si/No: ").toLowerCase();
        if (respuesta.equals("si")) {
            return true;
        }
        if (respuesta.equals("no")) {
            return false;
        }
        System.out.println("Si o no?");
    }
}

    /**
     * Muestra un aviso y espera a que el usuario presione Enter.
     */
    public static void esperarTecla() {
        leerTexto("Presiona Enter para seguir");
    }
}
