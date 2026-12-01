package cine;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Entrada {
    private static final Scanner entrada = new Scanner(System.in);

    public static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return entrada.nextLine().trim();
    }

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

    public static int leerEnteroEnRango(String mensaje, int min, int max) {
        while (true) {
            int valor = leerEntero(mensaje);
            if (valor >= min && valor <= max) {
                return valor;
            }
            System.out.println("Escribe un numero entre " + min + " y " + max + ".");
        }
    }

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
    public static void esperarTecla() {
        leerTexto("Presiona Enter para seguir");
    }
}
