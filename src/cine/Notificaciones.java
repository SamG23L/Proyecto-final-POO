package cine;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Seccion de notificaciones del cliente (punto 7.4 de la especificacion).
 * Permite revisar las compras de boletos y el estado de las ordenes de
 * dulceria que ha hecho el cliente.
 */
public class Notificaciones {
    private Cliente cliente;

    /**
     * Crea la seccion de notificaciones de un cliente.
     *
     * @param cliente cliente que revisa sus notificaciones
     */
    public Notificaciones(Cliente cliente) {
        this.cliente = cliente;
    }

    /**
     * Muestra las dos opciones de notificaciones hasta que el cliente elija
     * regresar al menu del cliente.
     */
    public void mostrar() {
        boolean regresar = false;
        while (!regresar) {
            System.out.println("\n--- Notificaciones ---");
            System.out.println("A. Revisar ordenes de compra para una funcion");
            System.out.println("B. Revisar notificaciones de dulceria");
            System.out.println("R. Regresar al menu del cliente");
            String opcion = Entrada.leerTexto("Elige una opcion: ").trim().toUpperCase();

            if (opcion.equals("A")) {
                revisarBoletos();
            } else if (opcion.equals("B")) {
                revisarDulceria();
            } else if (opcion.equals("R")) {
                regresar = true;
            } else {
                System.out.println("Opcion no valida.");
            }
        }
    }

    /**
     * Lee las lineas de un archivo de texto.
     *
     * @param ruta ruta del archivo
     * @return lista con las lineas que no estan vacias; vacia si el archivo no existe
     */
    private ArrayList<String> leerLineas(String ruta) {
        ArrayList<String> lineas = new ArrayList<>();
        File archivo = new File(ruta);
        if (!archivo.exists()) {
            return lineas;
        }
        try (BufferedReader lector = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = lector.readLine()) != null) {
                if (!linea.trim().isEmpty()) {
                    lineas.add(linea);
                }
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
        return lineas;
    }

    /**
     * Opcion A: lista las funciones para las que el cliente compro boletos y
     * muestra los datos de la compra de la que elija.
     * Cada linea del archivo de boletos tiene los campos separados por |:
     * idFuncion|titulo|AAAAMMDD|hhmm|sala|asientos|precioTotal|claves
     */
    private void revisarBoletos() {
        ArrayList<String> compras = leerLineas(Rutas.boletosCliente(cliente.getNickname()));
        if (compras.isEmpty()) {
            System.out.println("\nTodavia no has comprado boletos para ninguna funcion.");
            Entrada.esperarTecla();
            return;
        }

        int numero = -1;
        while (numero != 0) {
            System.out.println("\nFunciones para las que has comprado boletos:");
            for (int indice = 0; indice < compras.size(); indice++) {
                String[] campos = compras.get(indice).split("\\|");
                System.out.println((indice + 1) + ". " + campos[1] + " - " + formatearFecha(campos[2])
                        + " " + formatearHora(campos[3]) + " - " + campos[4]);
            }
            numero = Entrada.leerEnteroEnRango("Elige el numero de una funcion (0 para regresar): ",
                    0, compras.size());
            if (numero != 0) {
                String[] campos = compras.get(numero - 1).split("\\|");
                System.out.println("\nPelicula: " + campos[1]);
                System.out.println("Horario: " + formatearFecha(campos[2]) + " " + formatearHora(campos[3])
                        + " (" + campos[4] + ")");
                System.out.println("Asientos: " + campos[5]);
                System.out.println("Precio total: $" + campos[6]);
                System.out.println("Claves de los boletos:");
                String[] claves = campos[7].split(",");
                for (int indice = 0; indice < claves.length; indice++) {
                    System.out.println("  " + claves[indice]);
                }
                Entrada.esperarTecla();
            }
        }
    }

    /**
     * Opcion B: lista las claves de las ordenes de dulceria del cliente y
     * muestra el contenido del archivo de notificacion de la que elija.
     */
    private void revisarDulceria() {
        ArrayList<String> claves = leerLineas(Rutas.ordenesDulceria(cliente.getNickname()));
        if (claves.isEmpty()) {
            System.out.println("\nTodavia no has hecho ninguna orden de dulceria.");
            Entrada.esperarTecla();
            return;
        }

        int numero = -1;
        while (numero != 0) {
            System.out.println("\nTus ordenes de dulceria:");
            for (int indice = 0; indice < claves.size(); indice++) {
                System.out.println((indice + 1) + ". " + claves.get(indice));
            }
            numero = Entrada.leerEnteroEnRango("Elige el numero de una orden (0 para regresar): ",
                    0, claves.size());
            if (numero != 0) {
                String clave = claves.get(numero - 1);
                ArrayList<String> mensaje = leerLineas(Rutas.archivoNotificacion(clave));
                System.out.println("\nOrden " + clave + ":");
                if (mensaje.isEmpty()) {
                    System.out.println("Estamos trabajando arduamente para que tus alimentos sean "
                            + "deliciosos. Por favor, espera un poco mas =D");
                } else {
                    for (int indice = 0; indice < mensaje.size(); indice++) {
                        System.out.println(mensaje.get(indice));
                    }
                }
                Entrada.esperarTecla();
            }
        }
    }

    /**
     * Convierte una fecha AAAAMMDD a dd/mm/aaaa.
     *
     * @param fecha fecha con formato AAAAMMDD
     * @return fecha con formato dd/mm/aaaa
     */
    private String formatearFecha(String fecha) {
        return fecha.substring(6, 8) + "/" + fecha.substring(4, 6) + "/" + fecha.substring(0, 4);
    }

    /**
     * Convierte una hora hhmm a hh:mm.
     *
     * @param hora hora con formato hhmm
     * @return hora con formato hh:mm
     */
    private String formatearHora(String hora) {
        return hora.substring(0, 2) + ":" + hora.substring(2, 4);
    }
}
