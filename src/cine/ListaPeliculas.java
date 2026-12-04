package cine;

import java.io.IOException;
import java.util.ArrayList;

/**
 * Lista de peliculas programadas (punto 7.1 de la especificacion). Muestra las
 * peliculas que tienen funciones y, al elegir una, su informacion completa.
 */
public class ListaPeliculas {

    /**
     * Muestra la lista de peliculas con funciones programadas y deja elegir una
     * para ver su informacion completa. Termina cuando el cliente escribe
     * Regresar.
     */
    public void mostrar() {
        ArrayList<Pelicula> programadas = new ArrayList<>();
        try {
            GestorPeliculas gestorPeliculas = new GestorPeliculas();
            gestorPeliculas.cargar();
            GestorFunciones gestorFunciones = new GestorFunciones(gestorPeliculas);
            ArrayList<Funcion> funciones = gestorFunciones.getTodasLasFunciones();
            for (int indice = 0; indice < funciones.size(); indice++) {
                Pelicula pelicula = funciones.get(indice).getPelicula();
                if (!estaEnLaLista(programadas, pelicula)) {
                    programadas.add(pelicula);
                }
            }
        } catch (IOException e) {
            System.out.println("Error al leer los archivos: " + e.getMessage());
            Entrada.esperarTecla();
            return;
        }

        if (programadas.isEmpty()) {
            System.out.println("\nTodavia no hay peliculas con funciones programadas.");
            Entrada.esperarTecla();
            return;
        }

        boolean regresar = false;
        while (!regresar) {
            System.out.println("\n--- Peliculas programadas ---");
            for (int indice = 0; indice < programadas.size(); indice++) {
                Pelicula pelicula = programadas.get(indice);
                System.out.println((indice + 1) + ". " + pelicula.getTitulo() + " (" + pelicula.getGeneros() + ")");
            }
            String respuesta = Entrada.leerTexto("Elige el numero de una pelicula o escribe Regresar: ").trim();

            if (respuesta.equalsIgnoreCase("Regresar")) {
                regresar = true;
            } else {
                try {
                    int numero = Integer.parseInt(respuesta);
                    if (numero >= 1 && numero <= programadas.size()) {
                        System.out.println("\n" + programadas.get(numero - 1));
                        Entrada.esperarTecla();
                    } else {
                        System.out.println("Ese numero no esta en la lista.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Escribe un numero o la palabra Regresar.");
                }
            }
        }
    }

    /**
     * Revisa si una pelicula ya esta en la lista, comparando por titulo.
     *
     * @param lista    lista de peliculas
     * @param pelicula pelicula que se busca
     * @return true si ya esta en la lista
     */
    private boolean estaEnLaLista(ArrayList<Pelicula> lista, Pelicula pelicula) {
        for (int indice = 0; indice < lista.size(); indice++) {
            if (lista.get(indice).getTitulo().equalsIgnoreCase(pelicula.getTitulo())) {
                return true;
            }
        }
        return false;
    }
}
