package cine;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;

/**
 * Compra de boletos para una funcion (punto 7.2 de la especificacion). Pide la
 * fecha, deja elegir una funcion, muestra los asientos, valida los lugares
 * elegidos, simula el pago, guarda los asientos como vendidos y muestra el
 * resumen con la clave de cada boleto.
 */
public class CompraBoletos {
    private static final double PRECIO_SALA_A = 70;
    private static final double PRECIO_SALA_B = 90;
    private static final double PRECIO_SALA_VIP = 140;

    private Cliente cliente;

    /**
     * Crea la compra de boletos para un cliente.
     *
     * @param cliente cliente que compra los boletos
     */
    public CompraBoletos(Cliente cliente) {
        this.cliente = cliente;
    }

    /**
     * Hace todo el proceso de compra. Si el cliente cancela, o si ocurre un
     * error con los archivos, regresa al menu del cliente.
     */
    public void comprar() {
        GestorFunciones gestorFunciones;
        try {
            GestorPeliculas gestorPeliculas = new GestorPeliculas();
            gestorPeliculas.cargar();
            gestorFunciones = new GestorFunciones(gestorPeliculas);

            ArrayList<Funcion> funciones = pedirFechaConFunciones(gestorFunciones);
            if (funciones == null) {
                return;
            }

            Funcion elegida = elegirFuncion(funciones);
            if (elegida == null) {
                return;
            }

            ArrayList<String> asientos = pedirAsientos(elegida);
            if (asientos == null) {
                return;
            }

            SimulacionPago.simular();
            marcarVendidos(elegida, asientos);
            gestorFunciones.actualizarAsientos(elegida);
            mostrarResumen(elegida, asientos);
            guardarCompra(elegida, asientos);
        } catch (IOException e) {
            System.out.println("Error con los archivos: " + e.getMessage());
        }
        Entrada.esperarTecla();
    }

    /**
     * Pide una fecha hasta que tenga funciones programadas.
     *
     * @param gestorFunciones gestor para leer las funciones
     * @return funciones de esa fecha, ordenadas por hora, o null si el cliente cancela
     * @throws IOException si ocurre un error al leer los archivos
     */
    private ArrayList<Funcion> pedirFechaConFunciones(GestorFunciones gestorFunciones) throws IOException {
        while (true) {
            String fecha = Entrada.leerTexto("\nPara que fecha quieres comprar entradas? (AAAAMMDD, 0 para cancelar): ").trim();
            if (fecha.equals("0")) {
                return null;
            }
            try {
                LocalDate.parse(fecha, DateTimeFormatter.BASIC_ISO_DATE);
            } catch (DateTimeParseException e) {
                System.out.println("Fecha no valida. Escribela con 8 digitos, por ejemplo 20261205.");
                continue;
            }
            ArrayList<Funcion> funciones = gestorFunciones.getFuncionesDelDia(fecha);
            if (funciones.isEmpty()) {
                System.out.println("No hay funciones programadas para esa fecha.");
            } else {
                ordenarPorHora(funciones);
                return funciones;
            }
        }
    }

    /**
     * Ordena las funciones de la hora de inicio mas temprana a la mas tardia.
     *
     * @param funciones lista que se ordena
     */
    private void ordenarPorHora(ArrayList<Funcion> funciones) {
        for (int pasada = 0; pasada < funciones.size() - 1; pasada++) {
            for (int indice = 0; indice < funciones.size() - 1 - pasada; indice++) {
                if (funciones.get(indice).getInicio() > funciones.get(indice + 1).getInicio()) {
                    Funcion auxiliar = funciones.get(indice);
                    funciones.set(indice, funciones.get(indice + 1));
                    funciones.set(indice + 1, auxiliar);
                }
            }
        }
    }

    /**
     * Muestra la lista numerada de funciones y pide elegir una.
     *
     * @param funciones funciones del dia
     * @return la funcion elegida, o null si el cliente ingresa 0 para cancelar
     */
    private Funcion elegirFuncion(ArrayList<Funcion> funciones) {
        System.out.println("\nFunciones programadas:");
        for (int indice = 0; indice < funciones.size(); indice++) {
            Funcion funcion = funciones.get(indice);
            System.out.println((indice + 1) + ". " + funcion.getPelicula().getTitulo()
                    + " | " + funcion.getPelicula().getGeneros()
                    + " | " + funcion.getHorario()
                    + " | Sala " + funcion.getSala());
        }
        int numero = Entrada.leerEnteroEnRango("Numero de la funcion (0 para cancelar la compra): ",
                0, funciones.size());
        if (numero == 0) {
            return null;
        }
        return funciones.get(numero - 1);
    }

    /**
     * Muestra la sala y pide los asientos hasta que todos existan y esten
     * disponibles.
     *
     * @param funcion funcion elegida
     * @return lista de asientos como "H7", o null si el cliente escribe 0 para cancelar
     */
    private ArrayList<String> pedirAsientos(Funcion funcion) {
        while (true) {
            mostrarSala(funcion.getObjetoSala());
            String texto = Entrada.leerTexto("Escribe los lugares que quieres separados por espacios "
                    + "(ejemplo: H7 H8 H9), o 0 para cancelar: ").trim().toUpperCase();
            if (texto.equals("0")) {
                return null;
            }
            try {
                return validarAsientos(funcion.getObjetoSala(), texto);
            } catch (ValorInvalidoException e) {
                System.out.println("\n" + e.getMessage());
            }
        }
    }

    /**
     * Revisa que cada asiento escrito exista, este disponible y no se repita.
     *
     * @param sala  sala de la funcion
     * @param texto asientos escritos por el cliente, separados por espacios o comas
     * @return lista de asientos validos
     * @throws ValorInvalidoException si algun asiento no existe, esta vendido o esta repetido
     */
    private ArrayList<String> validarAsientos(Sala sala, String texto) throws ValorInvalidoException {
        String[] partes = texto.replace(",", " ").split("\\s+");
        ArrayList<String> asientos = new ArrayList<>();
        boolean[][] matriz = sala.getAsientos();

        for (int indice = 0; indice < partes.length; indice++) {
            String asiento = partes[indice];
            if (asiento.length() < 2) {
                throw new ValorInvalidoException("El lugar \"" + asiento + "\" no tiene el formato correcto. Ejemplo: H7");
            }
            int fila = asiento.charAt(0) - 'A';
            int numero;
            try {
                numero = Integer.parseInt(asiento.substring(1));
            } catch (NumberFormatException e) {
                throw new ValorInvalidoException("El lugar \"" + asiento + "\" no tiene el formato correcto. Ejemplo: H7");
            }
            if (fila < 0 || fila >= matriz.length || numero < 1 || numero > matriz[fila].length) {
                throw new ValorInvalidoException("El lugar " + asiento + " no existe en esta sala.");
            }
            if (matriz[fila][numero - 1]) {
                throw new ValorInvalidoException("El lugar " + asiento + " ya esta vendido. Elige otros lugares.");
            }
            if (asientos.contains(asiento)) {
                throw new ValorInvalidoException("El lugar " + asiento + " esta repetido.");
            }
            asientos.add(asiento);
        }
        return asientos;
    }

    /**
     * Muestra en pantalla la distribucion de los asientos. Los disponibles
     * aparecen con su clave (por ejemplo H7) y los vendidos con XXX.
     *
     * @param sala sala que se muestra
     */
    private void mostrarSala(Sala sala) {
        boolean[][] matriz = sala.getAsientos();
        System.out.println("\n               ===== PANTALLA =====");
        for (int fila = 0; fila < matriz.length; fila++) {
            String linea = "";
            for (int columna = 0; columna < matriz[fila].length; columna++) {
                if (matriz[fila][columna]) {
                    linea = linea + String.format("%-5s", "XXX");
                } else {
                    linea = linea + String.format("%-5s", "" + (char) ('A' + fila) + (columna + 1));
                }
            }
            System.out.println(linea);
        }
        System.out.println("(XXX = lugar vendido)");
    }

    /**
     * Marca los asientos como vendidos en la sala de la funcion.
     *
     * @param funcion  funcion elegida
     * @param asientos asientos comprados, como "H7"
     */
    private void marcarVendidos(Funcion funcion, ArrayList<String> asientos) {
        boolean[][] matriz = funcion.getObjetoSala().getAsientos();
        for (int indice = 0; indice < asientos.size(); indice++) {
            String asiento = asientos.get(indice);
            int fila = asiento.charAt(0) - 'A';
            int numero = Integer.parseInt(asiento.substring(1));
            matriz[fila][numero - 1] = true;
        }
    }

    /**
     * Regresa el precio de un boleto segun la sala.
     *
     * @param sala nombre de la sala ("A", "B" o "VIP")
     * @return precio de un boleto
     */
    private double precioBoleto(String sala) {
        if (sala.equalsIgnoreCase("VIP")) {
            return PRECIO_SALA_VIP;
        } else if (sala.equalsIgnoreCase("B")) {
            return PRECIO_SALA_B;
        }
        return PRECIO_SALA_A;
    }

    /**
     * Muestra el resumen de la compra: pelicula, horario, asientos, precio total
     * y la clave de cada boleto.
     *
     * @param funcion  funcion comprada
     * @param asientos asientos comprados
     */
    private void mostrarResumen(Funcion funcion, ArrayList<String> asientos) {
        double total = precioBoleto(funcion.getSala()) * asientos.size();
        System.out.println("\n--- Resumen de tu compra ---");
        System.out.println("Pelicula: " + funcion.getPelicula().getTitulo());
        System.out.println("Horario: " + formatearFecha(funcion.getFecha()) + " " + funcion.getHorario()
                + " (Sala " + funcion.getSala() + ")");
        System.out.println("Asientos: " + unir(asientos, ", "));
        System.out.println("Precio total: $" + String.format("%.2f", total));
        System.out.println("Claves de los boletos:");
        for (int indice = 0; indice < asientos.size(); indice++) {
            System.out.println("  " + funcion.getId() + ":" + asientos.get(indice));
        }
    }

    /**
     * Guarda la compra en el archivo de boletos del cliente, que se usa en la
     * seccion de notificaciones. Cada compra es una linea con los campos
     * separados por |: idFuncion|titulo|AAAAMMDD|hhmm|sala|asientos|precioTotal|claves
     *
     * @param funcion  funcion comprada
     * @param asientos asientos comprados
     * @throws IOException si ocurre un error al escribir el archivo
     */
    private void guardarCompra(Funcion funcion, ArrayList<String> asientos) throws IOException {
        double total = precioBoleto(funcion.getSala()) * asientos.size();
        ArrayList<String> claves = new ArrayList<>();
        for (int indice = 0; indice < asientos.size(); indice++) {
            claves.add(funcion.getId() + ":" + asientos.get(indice));
        }
        String hora = String.format("%02d%02d", funcion.getHora(), funcion.getMinuto());
        Rutas.crearCarpeta();
        try (PrintWriter escritor = new PrintWriter(
                new FileWriter(Rutas.boletosCliente(cliente.getNickname()), true))) {
            escritor.println(funcion.getId() + "|" + funcion.getPelicula().getTitulo() + "|"
                    + funcion.getFecha() + "|" + hora + "|Sala " + funcion.getSala() + "|"
                    + unir(asientos, ",") + "|" + String.format("%.2f", total) + "|" + unir(claves, ","));
        }
    }

    /**
     * Une los textos de una lista con un separador.
     *
     * @param lista     textos que se unen
     * @param separador texto que va entre un elemento y otro
     * @return los textos unidos en uno solo
     */
    private String unir(ArrayList<String> lista, String separador) {
        String resultado = "";
        for (int indice = 0; indice < lista.size(); indice++) {
            if (indice > 0) {
                resultado = resultado + separador;
            }
            resultado = resultado + lista.get(indice);
        }
        return resultado;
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
}
