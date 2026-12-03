package cine;

import java.io.IOException;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.ArrayList;

/**
 * Muestra y controla las opciones del usuario Administrador (punto 6).
 */
public class MenuAdministrador {
    private Administrador administrador;
    private GestorCuentas gestorCuentas;
    private GestorPeliculas gestorPeliculas;
    private GestorFunciones gestorFunciones;

    /**
     * Crea el menu del administrador y carga las peliculas guardadas.
     *
     * @param administrador administrador que inicio sesion
     * @param gestorCuentas gestor para registrar nuevas cuentas de empleados
     * @throws IOException si ocurre un error al leer el archivo de peliculas
     */
    public MenuAdministrador(Administrador administrador, GestorCuentas gestorCuentas) throws IOException {
        this.administrador = administrador;
        this.gestorCuentas = gestorCuentas;
        gestorPeliculas = new GestorPeliculas();
        gestorPeliculas.cargar();
        gestorFunciones = new GestorFunciones(gestorPeliculas);
    }

    /**
     * Muestra el menu principal del administrador hasta que cierre sesion.
     */
    public void mostrar() {
        int opcion;
        do {
            System.out.println("\n\t--Menu Administrador--");
            System.out.println("Bienvenido(a) " + administrador.getNombreCompleto());
            System.out.println("1. Dar de alta una pelicula");
            System.out.println("2. Dar de alta una funcion");
            System.out.println("3. Registrar una nueva cuenta de empleado");
            System.out.println("4. Salir de sesion");
            opcion = Entrada.leerEnteroEnRango("Opcion: ", 1, 4);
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
                case 4:
                    System.out.println("Sesion cerrada.");
                    break;
            }
        } while (opcion != 4);
    }

    /**
     * Pide los datos de una pelicula nueva y la guarda en el archivo (punto 6.1).
     */
    private void altaPelicula() {
        System.out.println("\n\t--Alta de pelicula--");
        if (!Entrada.leerSiNo("Deseas continuar? (No = regresar al menu principal)")) {
            return;
        }
        String titulo = leerNoVacio("Nombre de la pelicula: ");
        if (gestorPeliculas.buscar(titulo) != null) {
            System.out.println("Esa pelicula ya esta registrada.");
            Entrada.esperarTecla();
            return;
        }
        String generos = leerNoVacio("Generos (separados por coma): ");
        String sinopsis = leerNoVacio("Sinopsis: ");
        System.out.println("Duracion (hh:mm)");
        int horas = Entrada.leerEnteroEnRango("Horas: ", 0, 5);
        int minutos = Entrada.leerEnteroEnRango("Minutos: ", 0, 59);
        if (horas == 0 && minutos == 0) {
            System.out.println("La duracion no puede ser 00:00.");
            Entrada.esperarTecla();
            return;
        }

        Pelicula pelicula = new Pelicula(titulo, generos, sinopsis, horas, minutos);
        System.out.println("\n" + pelicula);
        try {
            gestorPeliculas.registrar(pelicula);
            System.out.println("Pelicula registrada correctamente.");
        } catch (IOException e) {
            System.out.println("Error al guardar la pelicula: " + e.getMessage());
        }
        Entrada.esperarTecla();
    }

    /**
     * Programa una funcion eligiendo pelicula, fecha, sala y hora de inicio (punto 6.2).
     */
    private void altaFuncion() {
        System.out.println("\n\t--Alta de funcion--");
        ArrayList<Pelicula> peliculas = gestorPeliculas.getPeliculas();
        if (peliculas.isEmpty()) {
            System.out.println("No hay peliculas registradas.");
            Entrada.esperarTecla();
            return;
        }

        // 1. Elegir pelicula
        for (int i = 0; i < peliculas.size(); i++) {
            System.out.println((i + 1) + ". " + peliculas.get(i).getTitulo());
        }
        System.out.println("0. Regresar al menu principal");
        int numero = Entrada.leerEnteroEnRango("Numero de la pelicula: ", 0, peliculas.size());
        if (numero == 0) {
            return;
        }
        Pelicula pelicula = peliculas.get(numero - 1);

        // 2. Elegir fecha valida
        String fecha = pedirFechaValida();
        if (fecha == null) {
            return;
        }

        // 3. Elegir sala
        System.out.println("1. Sala A");
        System.out.println("2. Sala B");
        System.out.println("3. Sala VIP");
        System.out.println("0. Regresar al menu principal");
        int opcionSala = Entrada.leerEnteroEnRango("Sala: ", 0, 3);
        if (opcionSala == 0) {
            return;
        }
        String sala;
        if (opcionSala == 1) {
            sala = "A";
        } else if (opcionSala == 2) {
            sala = "B";
        } else {
            sala = "VIP";
        }

        // 4. Mostrar funciones ya registradas en esa sala y fecha
        try {
            ArrayList<Funcion> funciones = gestorFunciones.getFunciones(fecha, sala);
            System.out.println("\nFunciones programadas en la Sala " + sala + " para la fecha " + fecha + ":");
            if (funciones.isEmpty()) {
                System.out.println("(ninguna)");
            }
            for (int i = 0; i < funciones.size(); i++) {
                System.out.println(funciones.get(i));
            }
        } catch (IOException e) {
            System.out.println("Error al leer las funciones: " + e.getMessage());
            Entrada.esperarTecla();
            return;
        }

        // 5. Confirmar con Cancelar o Alta/Registrar
        boolean primerIntento = true;
        while (true) {
            String accion = primerIntento ? "Alta" : "Registrar";
            String respuesta = Entrada.leerTexto("\nEscribe Cancelar para regresar al menu principal o "
                    + accion + " para programar la funcion: ");
            if (respuesta.equalsIgnoreCase("Cancelar")) {
                return;
            }
            if (respuesta.equalsIgnoreCase(accion) || respuesta.equalsIgnoreCase("Alta")
                    || respuesta.equalsIgnoreCase("Registrar")) {
                int hora = Entrada.leerEnteroEnRango("Hora de inicio (00 a 23): ", 0, 23);
                int minuto = Entrada.leerEnteroEnRango("Minuto de inicio (00 a 59): ", 0, 59);
                Funcion funcion = new Funcion(pelicula, sala, fecha, hora, minuto);
                try {
                    gestorFunciones.registrar(funcion);
                    System.out.println("Funcion registrada con ID: " + funcion.getId());
                    Entrada.esperarTecla();
                    return;
                } catch (HorarioOcupadoException e) {
                    System.out.println("No se puede dar de alta la funcion. " + e.getMessage());
                    primerIntento = false;
                } catch (IOException e) {
                    System.out.println("Error al guardar la funcion: " + e.getMessage());
                    Entrada.esperarTecla();
                    return;
                }
            } else {
                System.out.println("Opcion no valida.");
            }
        }
    }

    /**
     * Pide dia, mes y anio validando que la fecha exista en el calendario.
     *
     * @return fecha con formato AAAAMMDD, o null si el usuario decide regresar
     */
    private String pedirFechaValida() {
        while (true) {
            System.out.println("Fecha de la funcion (ingresa 0 en dia para regresar al menu principal)");
            int dia = Entrada.leerEnteroEnRango("Dia: ", 0, 31);
            if (dia == 0) {
                return null;
            }
            int mes = Entrada.leerEnteroEnRango("Mes: ", 1, 12);
            int anio = Entrada.leerEnteroEnRango("Anio: ", 2026, 2030);
            try {
                LocalDate.of(anio, mes, dia);
                return String.format("%04d%02d%02d", anio, mes, dia);
            } catch (DateTimeException e) {
                System.out.println("La fecha ingresada no existe en el calendario. Intenta de nuevo.");
            }
        }
    }

    /**
     * Registra una cuenta de empleado Administrador o Vendedor de dulceria (punto 6.3).
     */
    private void registrarEmpleado() {
        System.out.println("\n\t--Registro de empleado--");
        if (!Entrada.leerSiNo("Deseas continuar? (No = regresar al menu principal)")) {
            return;
        }
        String nombre = leerNoVacio("Nombre(s): ");
        String apellidoP = leerNoVacio("Apellido paterno: ");
        String apellidoM = leerNoVacio("Apellido materno: ");
        String nickname = leerNoVacio("Nickname: ");
        String contrasenia = leerNoVacio("Contrasena: ");
        String correo = leerNoVacio("Correo electronico: ");
        String celular = leerNoVacio("Numero de celular: ");

        System.out.println("Turno: 1. Matutino  2. Vespertino  3. Nocturno");
        int opcionTurno = Entrada.leerEnteroEnRango("Opcion: ", 1, 3);
        String turno;
        if (opcionTurno == 1) {
            turno = Empleado.MATUTINO;
        } else if (opcionTurno == 2) {
            turno = Empleado.VESPERTINO;
        } else {
            turno = Empleado.NOCTURNO;
        }

        System.out.println("Tipo de empleado: 1. Administrador  2. Vendedor de dulceria");
        int tipo = Entrada.leerEnteroEnRango("Opcion: ", 1, 2);

        try {
            Empleado empleado;
            if (tipo == 1) {
                System.out.println("1. Administrador de fin de semana  2. Administrador de entre semana");
                int opcionAdmin = Entrada.leerEnteroEnRango("Opcion: ", 1, 2);
                String tipoAdmin;
                if (opcionAdmin == 1) {
                    tipoAdmin = Administrador.FIN_DE_SEMANA;
                } else {
                    tipoAdmin = Administrador.ENTRE_SEMANA;
                }
                empleado = new Administrador(nombre, apellidoP, apellidoM, nickname, contrasenia,
                        correo, celular, turno, tipoAdmin);
            } else {
                for (int i = 0; i < VendedorDulceria.DIAS.length; i++) {
                    System.out.println((i + 1) + ". " + VendedorDulceria.DIAS[i]);
                }
                int opcionDia = Entrada.leerEnteroEnRango("Dia de descanso: ", 1, 7);
                String dia = VendedorDulceria.DIAS[opcionDia - 1];
                empleado = new VendedorDulceria(nombre, apellidoP, apellidoM, nickname, contrasenia,
                        correo, celular, turno, dia);
            }

            if (gestorCuentas.registrar(empleado)) {
                System.out.println("Empleado registrado: " + empleado.getTipoDeCuenta());
            } else {
                System.out.println("Ya existe una cuenta con ese nickname y contrasena.");
            }
        } catch (ValorInvalidoException e) {
            System.out.println("Dato no valido: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Error al guardar la cuenta: " + e.getMessage());
        }
        Entrada.esperarTecla();
    }

    /**
     * Pide un texto que no quede vacio y reemplaza ';' para no danar los archivos.
     *
     * @param mensaje instruccion que se muestra al usuario
     * @return texto escrito por el usuario
     */
    private String leerNoVacio(String mensaje) {
        String texto = Entrada.leerTexto(mensaje);
        while (texto.isEmpty()) {
            System.out.println("Este dato no puede quedar vacio.");
            texto = Entrada.leerTexto(mensaje);
        }
        return texto.replace(";", ",");
    }
}