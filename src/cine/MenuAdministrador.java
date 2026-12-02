package cine;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.ArrayList;

/**
 * Menu de la cuenta de tipo Administrador (punto 6 de la especificacion).
 * <ul>
 * <li>6.1 Dar de alta una pelicula</li>
 * <li>6.2 Dar de alta una funcion</li>
 * <li>6.3 Registrar una nueva cuenta de empleado</li>
 * <li>6.4 Salir de sesion</li>
 * </ul>
 * En cada pantalla se puede escribir "Regresar" para volver al menu del administrador.
 */
public class MenuAdministrador {
    /** Palabra para volver al menu principal del administrador. */
    public static final String REGRESAR = "Regresar";

    private static final DateTimeFormatter FORMATO_CAPTURA =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    private Administrador administrador;
    private GestorCuentas gestorCuentas;
    private GestorPeliculas gestorPeliculas;
    private GestorFunciones gestorFunciones;

    /**
     * Crea el menu y carga las peliculas registradas.
     *
     * @param administrador administrador que inicio sesion
     * @param gestorCuentas gestor de cuentas ya cargado (para registrar empleados)
     * @throws IOException si no se puede leer el archivo de peliculas
     */
    public MenuAdministrador(Administrador administrador, GestorCuentas gestorCuentas) throws IOException {
        this.administrador = administrador;
        this.gestorCuentas = gestorCuentas;
        this.gestorPeliculas = new GestorPeliculas();
        this.gestorPeliculas.cargar();
        this.gestorFunciones = new GestorFunciones(gestorPeliculas);
    }

    /** @return administrador de la sesion */
    public Administrador getAdministrador() {
        return administrador;
    }

    /** @param administrador administrador de la sesion */
    public void setAdministrador(Administrador administrador) {
        this.administrador = administrador;
    }

    /**
     * Muestra el menu principal del administrador hasta que cierre sesion.
     */
    public void mostrar() {
        int opcion;
        do {
            System.out.println("\n\t--Menu Administrador--");
            System.out.println("Bienvenido(a), " + administrador.getNombreCompleto());
            System.out.println("1.Dar de alta una pelicula");
            System.out.println("2.Dar de alta una funcion");
            System.out.println("3.Registrar una nueva cuenta de empleado");
            System.out.println("4.Salir de sesion");
            opcion = Entrada.leerEnteroEnRango("Opcion:", 1, 4);
            try {
                switch (opcion) {
                    case 1:
                        altaPelicula();
                        break;
                    case 2:
                        altaFuncion();
                        break;
                    case 3:
                        registrarEmpleado();
                        break;
                    default:
                        break;
                }
            } catch (RegresarMenuException e) {
                System.out.println(e.getMessage());
            }
        } while (opcion != 4);
        System.out.println("Sesion cerrada.");
    }

    // ------------------------------------------------------------------ 6.1

    /**
     * 6.1 Pide los datos de una pelicula y la guarda en el archivo de peliculas.
     *
     * @throws RegresarMenuException si el usuario escribe Regresar
     */
    private void altaPelicula() throws RegresarMenuException {
        System.out.println("\n\t--Alta de pelicula--");
        System.out.println("(Escribe " + REGRESAR + " en cualquier dato para volver al menu)");
        Pelicula pelicula = null;
        while (pelicula == null) {
            String titulo = leerCampo("Nombre de la pelicula: ");
            if (gestorPeliculas.buscar(titulo) != null) {
                System.out.println("Ya existe una pelicula con ese nombre.");
                continue;
            }
            ArrayList<String> generos = new ArrayList<>();
            String[] partes = leerCampo("Generos (separados por coma): ").split(",");
            for (int i = 0; i < partes.length; i++) {
                if (!partes[i].trim().isEmpty()) {
                    generos.add(partes[i].trim());
                }
            }
            String sinopsis = leerCampo("Sinopsis: ");
            int[] duracion = leerDuracion();
            try {
                pelicula = new Pelicula(titulo, generos, sinopsis, duracion[0], duracion[1]);
            } catch (ValorInvalidoException e) {
                System.out.println("Dato no valido: " + e.getMessage() + ". Vuelve a capturar la pelicula.");
                continue;
            }
            System.out.println("\n" + pelicula);
            if (!Entrada.leerSiNo("Los datos son correctos?")) {
                pelicula = null;
            }
        }
        try {
            gestorPeliculas.registrar(pelicula);
            System.out.println("Pelicula registrada correctamente.");
        } catch (IOException e) {
            System.out.println("No se pudo guardar la pelicula: " + e.getMessage());
        }
        Entrada.esperarTecla();
    }

    /**
     * Lee la duracion con formato hh:mm.
     *
     * @return arreglo {horas, minutos}
     * @throws RegresarMenuException si el usuario escribe Regresar
     */
    private int[] leerDuracion() throws RegresarMenuException {
        while (true) {
            String texto = leerCampo("Duracion (hh:mm): ");
            if (texto.matches("\\d{1,2}:\\d{2}")) {
                int horas = Integer.parseInt(texto.split(":")[0]);
                int minutos = Integer.parseInt(texto.split(":")[1]);
                if (horas <= 9 && minutos <= 59 && horas * 60 + minutos > 0) {
                    return new int[] {horas, minutos};
                }
            }
            System.out.println("Formato no valido. Ejemplo: 02:15");
        }
    }

    // ------------------------------------------------------------------ 6.2

    /**
     * 6.2 Da de alta una funcion: pelicula, fecha, sala, hora de inicio.
     * Valida que haya al menos media hora entre funciones de la misma sala y fecha.
     *
     * @throws RegresarMenuException si el usuario escribe Regresar o Cancelar
     */
    private void altaFuncion() throws RegresarMenuException {
        System.out.println("\n\t--Alta de funcion--");
        ArrayList<Pelicula> peliculas = gestorPeliculas.getPeliculas();
        if (peliculas.isEmpty()) {
            System.out.println("No hay peliculas registradas. Primero da de alta una pelicula.");
            Entrada.esperarTecla();
            return;
        }
        for (int i = 0; i < peliculas.size(); i++) {
            Pelicula p = peliculas.get(i);
            System.out.println((i + 1) + ". " + p.getTitulo() + " (" + p.getGenerosTexto()
                    + ") - " + p.getDuracionTexto());
        }
        System.out.println("0. Regresar");
        int numero = Entrada.leerEnteroEnRango("Numero de la pelicula:", 0, peliculas.size());
        if (numero == 0) {
            throw new RegresarMenuException();
        }
        Pelicula pelicula = peliculas.get(numero - 1);

        LocalDate fecha = leerFecha();
        Sala sala = leerSala();

        ArrayList<FuncionCine> programadas;
        try {
            programadas = gestorFunciones.getFunciones(fecha, sala);
        } catch (IOException e) {
            System.out.println("No se pudieron leer las funciones: " + e.getMessage());
            return;
        }
        System.out.println("\nFunciones programadas en la " + sala.getNombre() + " el "
                + fecha.format(FuncionCine.FORMATO_FECHA) + ":");
        if (programadas.isEmpty()) {
            System.out.println("  (ninguna)");
        }
        for (int i = 0; i < programadas.size(); i++) {
            FuncionCine f = programadas.get(i);
            System.out.println("  " + f.getHoraInicio() + " - " + f.getHoraFin() + "  "
                    + f.getPelicula().getTitulo());
        }

        while (true) {
            String accion = Entrada.leerTexto("\nEscribe Cancelar para no dar de alta la funcion o Alta para registrarla: ");
            if (accion.equalsIgnoreCase("Cancelar") || accion.equalsIgnoreCase(REGRESAR)) {
                throw new RegresarMenuException();
            }
            if (!accion.equalsIgnoreCase("Alta") && !accion.equalsIgnoreCase("Registrar")) {
                System.out.println("Opcion no valida.");
                continue;
            }
            int hora = leerDosDigitos("Hora de inicio (00 a 23): ", 23);
            int minuto = leerDosDigitos("Minuto de inicio (00 a 59): ", 59);
            FuncionCine funcion = new FuncionCine(pelicula, sala, fecha, LocalTime.of(hora, minuto));
            if (fecha.equals(LocalDate.now()) && funcion.getHoraInicio().isBefore(LocalTime.now())) {
                System.out.println("Esa hora ya paso. Elige una hora posterior.");
                continue;
            }
            try {
                gestorFunciones.registrar(funcion);
                System.out.println("Funcion registrada. ID: " + funcion.getId());
                System.out.println(funcion);
                Entrada.esperarTecla();
                return;
            } catch (HorarioOcupadoException e) {
                System.out.println("No es posible dar de alta la funcion. " + e.getMessage());
            } catch (IOException e) {
                System.out.println("No se pudo guardar la funcion: " + e.getMessage());
                return;
            }
        }
    }

    /**
     * Lee una fecha dd/mm/aaaa que no sea anterior a hoy.
     *
     * @return fecha capturada
     * @throws RegresarMenuException si el usuario escribe Regresar
     */
    private LocalDate leerFecha() throws RegresarMenuException {
        while (true) {
            String texto = leerCampo("Fecha de la funcion (dd/mm/aaaa): ");
            try {
                LocalDate fecha = LocalDate.parse(texto, FORMATO_CAPTURA);
                if (fecha.isBefore(LocalDate.now())) {
                    System.out.println("La fecha no puede ser anterior a hoy.");
                } else {
                    return fecha;
                }
            } catch (DateTimeParseException e) {
                System.out.println("Fecha no valida. Ejemplo: 05/12/2026");
            }
        }
    }

    /**
     * Pide la sala de la funcion.
     *
     * @return sala elegida
     * @throws RegresarMenuException si el usuario elige regresar
     */
    private Sala leerSala() throws RegresarMenuException {
        Sala[] salas = Sala.values();
        System.out.println("Salas:");
        for (int i = 0; i < salas.length; i++) {
            System.out.println((i + 1) + ". " + salas[i].getNombre() + " (" + salas[i].getCapacidad() + " lugares)");
        }
        System.out.println("0. Regresar");
        int opcion = Entrada.leerEnteroEnRango("Sala:", 0, salas.length);
        if (opcion == 0) {
            throw new RegresarMenuException();
        }
        return salas[opcion - 1];
    }

    /**
     * Lee un numero de exactamente dos digitos entre 00 y el maximo indicado.
     *
     * @param mensaje mensaje a mostrar
     * @param maximo  valor maximo permitido
     * @return numero capturado
     */
    private int leerDosDigitos(String mensaje, int maximo) {
        while (true) {
            String texto = Entrada.leerTexto(mensaje);
            if (texto.matches("\\d{2}") && Integer.parseInt(texto) <= maximo) {
                return Integer.parseInt(texto);
            }
            System.out.println("Escribe dos digitos entre 00 y " + maximo + ".");
        }
    }

    // ------------------------------------------------------------------ 6.3

    /**
     * 6.3 Registra una cuenta de empleado (Administrador o Vendedor de dulceria).
     *
     * @throws RegresarMenuException si el usuario escribe Regresar
     */
    private void registrarEmpleado() throws RegresarMenuException {
        System.out.println("\n\t--Registro de empleado--");
        System.out.println("(Escribe " + REGRESAR + " en cualquier dato para volver al menu)");
        Empleado empleado = null;
        while (empleado == null) {
            String nombre = leerCampo("Nombre(s): ");
            String apellidoP = leerCampo("Apellido paterno: ");
            String apellidoM = leerCampo("Apellido materno: ");
            String nickname = leerCampo("Nickname: ");
            String contrasenia = leerCampo("Contrasena: ");
            String correo = leerCorreo();
            String celular = leerCelular();
            String turno = elegir("Turno", new String[] {Empleado.MATUTINO, Empleado.VESPERTINO, Empleado.NOCTURNO});
            String tipo = elegir("Tipo de empleado", new String[] {"Administrador", "Vendedor de dulceria"});
            try {
                if (tipo.equals("Administrador")) {
                    String tipoAdmin = elegir("Administrador de",
                            new String[] {Administrador.FIN_DE_SEMANA, Administrador.ENTRE_SEMANA});
                    empleado = new Administrador(nombre, apellidoP, apellidoM, nickname, contrasenia,
                            correo, celular, turno, tipoAdmin);
                } else {
                    String dia = elegir("Dia de descanso", VendedorDulceria.DIAS);
                    empleado = new VendedorDulceria(nombre, apellidoP, apellidoM, nickname, contrasenia,
                            correo, celular, turno, dia);
                }
            } catch (ValorInvalidoException e) {
                System.out.println("Dato no valido: " + e.getMessage() + ". Vuelve a capturar los datos.");
                continue;
            }
            System.out.println("\n" + resumenEmpleado(empleado));
            if (!Entrada.leerSiNo("Los datos son correctos?")) {
                empleado = null;
            }
        }
        try {
            if (gestorCuentas.registrar(empleado)) {
                System.out.println("Empleado registrado correctamente.");
            } else {
                System.out.println("No se pudo registrar: ya existe una cuenta con ese nickname y contrasena.");
            }
        } catch (IOException e) {
            System.out.println("No se pudo guardar la cuenta: " + e.getMessage());
        }
        Entrada.esperarTecla();
    }

    /**
     * Construye el texto con los datos del empleado para confirmarlos.
     *
     * @param empleado empleado capturado
     * @return datos del empleado
     */
    private String resumenEmpleado(Empleado empleado) {
        String texto = "Tipo: " + empleado.getTipoDeCuenta() + "\n" + empleado
                + "\nTurno: " + empleado.getTurno();
        if (empleado instanceof Administrador) {
            texto += "\nAdministrador de: " + ((Administrador) empleado).getTipo();
        } else if (empleado instanceof VendedorDulceria) {
            texto += "\nDia de descanso: " + ((VendedorDulceria) empleado).getDiaDescanso();
        }
        return texto;
    }

    /**
     * Lee un correo con formato basico usuario@dominio.ext.
     *
     * @return correo capturado
     * @throws RegresarMenuException si el usuario escribe Regresar
     */
    private String leerCorreo() throws RegresarMenuException {
        while (true) {
            String correo = leerCampo("Correo electronico: ");
            if (correo.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")) {
                return correo;
            }
            System.out.println("Correo no valido. Ejemplo: nombre@correo.com");
        }
    }

    /**
     * Lee un numero de celular de 10 digitos.
     *
     * @return celular capturado
     * @throws RegresarMenuException si el usuario escribe Regresar
     */
    private String leerCelular() throws RegresarMenuException {
        while (true) {
            String celular = leerCampo("Numero de celular (10 digitos): ");
            if (celular.matches("\\d{10}")) {
                return celular;
            }
            System.out.println("El celular debe tener 10 digitos.");
        }
    }

    /**
     * Muestra una lista numerada de opciones y regresa la elegida.
     *
     * @param titulo   titulo de la lista
     * @param opciones opciones a mostrar
     * @return opcion elegida
     * @throws RegresarMenuException si el usuario elige regresar
     */
    private String elegir(String titulo, String[] opciones) throws RegresarMenuException {
        System.out.println(titulo + ":");
        for (int i = 0; i < opciones.length; i++) {
            System.out.println((i + 1) + ". " + opciones[i]);
        }
        System.out.println("0. Regresar");
        int opcion = Entrada.leerEnteroEnRango("Opcion:", 0, opciones.length);
        if (opcion == 0) {
            throw new RegresarMenuException();
        }
        return opciones[opcion - 1];
    }

    /**
     * Lee un texto no vacio. Si el usuario escribe Regresar se lanza la excepcion
     * para volver al menu del administrador.
     *
     * @param mensaje mensaje a mostrar
     * @return texto capturado
     * @throws RegresarMenuException si el usuario escribe Regresar
     */
    private String leerCampo(String mensaje) throws RegresarMenuException {
        while (true) {
            String texto = Entrada.leerTexto(mensaje);
            if (texto.equalsIgnoreCase(REGRESAR)) {
                throw new RegresarMenuException();
            }
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("Este dato no puede quedar vacio.");
        }
    }
}
