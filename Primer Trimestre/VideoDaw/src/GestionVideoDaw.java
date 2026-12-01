import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class GestionVideoDaw {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        VideoDaw videoDaw = null;
        int opcion;

        do {
            mostrarMenu();
            opcion = leerOpcion(entrada, 1, 8);

            if (opcion >= 2 && opcion <= 7 && videoDaw == null) {
                System.out.println("Primero debes registrar un videoclub.");
                continue;
            }

            switch (opcion) {

                case 1: {

                    if (videoDaw == null) {

                        String cif = pedirCif(entrada);
                        String direccion = pedirTexto(entrada,
                                "Introduce la direccion (Ej: Calle Mayor 15):");

                        videoDaw = new VideoDaw(cif, direccion);

                        System.out.println("Videoclub registrado correctamente.");
                        System.out.println(videoDaw.mostrarInfoVideoClub());

                    } else {
                        System.out.println("Ya existe un videoclub registrado.");
                    }

                    break;
                }

                case 2: {

                    String codigo = pedirCodigoPelicula(entrada);
                    String titulo = pedirTexto(entrada,
                            "Introduce el titulo (Ej: Titanic):");

                    Genero genero = pedirGenero(entrada);

                    Pelicula pelicula = new Pelicula(codigo, titulo, genero);

                    if (videoDaw.registrarPelicula(pelicula)) {
                        System.out.println("Pelicula registrada correctamente.");
                    } else {
                        System.out.println("Pelicula duplicada o videoclub lleno.");
                    }

                    break;
                }

                case 3: {

                    String dni = pedirDni(entrada);

                    String nombre = pedirTexto(entrada,
                            "Introduce el nombre (Ej: Pedro Garcia):");

                    String direccion = pedirTexto(entrada,
                            "Introduce la direccion (Ej: Calle Mayor 15):");

                    LocalDate fechaNacimiento = pedirFechaNacimiento(entrada);

                    Cliente cliente = new Cliente(nombre, dni, direccion, fechaNacimiento);

                    if (videoDaw.registrarCliente(cliente)) {
                        System.out.println("Cliente registrado correctamente.");
                        System.out.println(cliente.mostrarInfoCliente());
                    } else {
                        System.out.println("Cliente duplicado o videoclub lleno.");
                    }

                    break;
                }

                case 4: {

                    String clientes = videoDaw.mostrarClientesActivos();
                    String peliculas = videoDaw.mostrarPeliculasDisponibles();

                    if (clientes.isEmpty()) {
                        System.out.println("No hay clientes activos.");
                        break;
                    }

                    if (peliculas.isEmpty()) {
                        System.out.println("No hay peliculas disponibles para alquilar.");
                        break;
                    }

                    System.out.println(clientes);

                    String dni = pedirDni(entrada);
                    Cliente cliente = videoDaw.buscarCliente(dni);

                    if (cliente == null || cliente.getFechaBaja() != null) {
                        System.out.println("El cliente no existe o esta dado de baja.");
                        break;
                    }

                    System.out.println(peliculas);

                    String codigo = pedirCodigoPelicula(entrada);
                    Pelicula pelicula = videoDaw.buscarPelicula(codigo);

                    if (videoDaw.alquilarPelicula(pelicula, cliente)) {
                        System.out.println("Pelicula alquilada correctamente.");
                    } else {
                        System.out.println("No se puede alquilar la pelicula.");
                    }

                    break;
                }

                case 5: {

                    String clientes = videoDaw.mostrarClientesConAlquileres();

                    if (clientes.isEmpty()) {
                        System.out.println("No hay clientes con peliculas alquiladas.");
                        break;
                    }

                    System.out.println(clientes);

                    String dni = pedirDni(entrada);
                    Cliente cliente = videoDaw.buscarCliente(dni);

                    if (cliente == null) {
                        System.out.println("El cliente no existe.");
                        break;
                    }

                    if (!cliente.tienePeliculasAlquiladas()) {
                        System.out.println("El cliente no tiene peliculas alquiladas.");
                        break;
                    }

                    System.out.println(cliente.mostrarPeliculasAlquiladas());

                    String codigo = pedirCodigoPelicula(entrada);
                    Pelicula pelicula = videoDaw.buscarPelicula(codigo);

                    if (pelicula == null) {
                        System.out.println("La pelicula no existe.");
                        break;
                    }

                    LocalDateTime fechaAlquiler = pelicula.getFechaAlquiler();

                    if (videoDaw.devolverPelicula(pelicula, cliente)) {

                        if (fechaAlquiler != null &&
                                LocalDateTime.now().isAfter(fechaAlquiler.plusHours(48))) {

                            System.out.println("ADVERTENCIA: Has superado las 48 horas de alquiler.");
                        }

                        System.out.println("Pelicula devuelta correctamente.");

                    } else {
                        System.out.println("No se puede devolver la pelicula.");
                    }

                    break;
                }

                case 6: {

                    String clientes = videoDaw.mostrarClientesParaBaja();

                    if (clientes.isEmpty()) {
                        System.out.println("No hay clientes disponibles para dar de baja.");
                        break;
                    }

                    System.out.println(clientes);

                    String dni = pedirDni(entrada);
                    Cliente cliente = videoDaw.buscarCliente(dni);

                    if (videoDaw.darBajaCliente(cliente)) {
                        System.out.println("Cliente dado de baja correctamente.");
                    } else {
                        System.out.println("No se puede dar de baja al cliente.");
                    }

                    break;
                }

                case 7: {

                    String peliculas = videoDaw.mostrarPeliculasDisponibles();

                    if (peliculas.isEmpty()) {
                        System.out.println("No hay peliculas disponibles para dar de baja.");
                        break;
                    }

                    System.out.println(peliculas);

                    String codigo = pedirCodigoPelicula(entrada);
                    Pelicula pelicula = videoDaw.buscarPelicula(codigo);

                    if (videoDaw.darBajaPelicula(pelicula)) {
                        System.out.println("Pelicula dada de baja correctamente.");
                    } else {
                        System.out.println("No se puede dar de baja la pelicula.");
                    }

                    break;
                }

                case 8: {

                    System.out.println("Saliendo del programa...");
                    break;
                }
            }

        } while (opcion != 8);

        entrada.close();
    }

    // MOSTRAR MENU PRINCIPAL

    private static void mostrarMenu() {

        System.out.println("\n========== VIDEODAW ==========");
        System.out.println("1. Crear y registrar videoclub.");
        System.out.println("2. Registrar pelicula.");
        System.out.println("3. Crear y registrar cliente.");
        System.out.println("4. Alquilar pelicula.");
        System.out.println("5. Devolver pelicula.");
        System.out.println("6. Dar de baja cliente.");
        System.out.println("7. Dar de baja pelicula.");
        System.out.println("8. Salir.");
    }

    // VALIDAR OPCIONES DEL MENU

    private static int leerOpcion(Scanner entrada, int minimo, int maximo) {

        int opcion;

        do {
            System.out.println("Introduce una opcion: ");

            String texto = entrada.nextLine().trim();

            if (texto.matches("[0-9]")) {

                opcion = Integer.parseInt(texto);

                if (opcion >= minimo && opcion <= maximo) {
                    return opcion;
                }
            }

            System.out.println("Error: introduce una opcion valida.");

            if (minimo == 1 && maximo == 8) {
                mostrarMenu();
            } else {
                mostrarGeneros();
            }

        } while (true);
    }

    // PEDIR TEXTO NO VACIO

    private static String pedirTexto(Scanner entrada, String mensaje) {

        String texto;

        do {
            System.out.println(mensaje);
            texto = entrada.nextLine().trim();

            if (texto.isEmpty()) {
                System.out.println("Error: el campo no puede estar vacio.");
            }

        } while (texto.isEmpty());

        return texto;
    }

    // PEDIR DNI

    private static String pedirDni(Scanner entrada) {

        String dni;

        do {
            System.out.println("Introduce el DNI (Ej: 12345678Z):");

            dni = entrada.nextLine().trim().toUpperCase();

            if (!validarDni(dni)) {
                System.out.println("Error: DNI incorrecto.");
            }

        } while (!validarDni(dni));

        return dni;
    }

    // VALIDAR DNI

    private static boolean validarDni(String dni) {

        if (!dni.matches("[0-9]{8}[A-Z]")) {
            return false;
        }

        String letras = "TRWAGMYFPDXBNJZSQVHLCKE";

        int numero = Integer.parseInt(dni.substring(0, 8));

        return dni.charAt(8) == letras.charAt(numero % 23);
    }

    // PEDIR CIF

    private static String pedirCif(Scanner entrada) {

        String cif;

        do {
            System.out.println("Introduce el CIF (Ej: B12345674):");

            cif = entrada.nextLine().trim().toUpperCase();

            if (!validarCif(cif)) {
                System.out.println("Error: CIF incorrecto.");
            }

        } while (!validarCif(cif));

        return cif;
    }

    // VALIDAR CIF

    private static boolean validarCif(String cif) {

        if (!cif.matches("[ABCDEFGHJNPQRSUVW][0-9]{7}[0-9A-J]")) {
            return false;
        }

        int suma = 0;

        for (int i = 1; i <= 7; i++) {

            int numero = Integer.parseInt(cif.substring(i, i + 1));

            if (i % 2 != 0) {

                numero = numero * 2;
                suma += numero / 10 + numero % 10;

            } else {

                suma += numero;
            }
        }

        int control = (10 - suma % 10) % 10;

        char letraControl = "JABCDEFGHI".charAt(control);
        char numeroControl = "0123456789".charAt(control);

        char inicial = cif.charAt(0);
        char ultimo = cif.charAt(8);

        if ("ABEH".indexOf(inicial) != -1) {
            return ultimo == numeroControl;
        }

        if ("PQRSNW".indexOf(inicial) != -1) {
            return ultimo == letraControl;
        }

        return ultimo == numeroControl || ultimo == letraControl;
    }

    // PEDIR Y VALIDAR CODIGO DE PELICULA

    private static String pedirCodigoPelicula(Scanner entrada) {

        String codigo;

        do {
            System.out.println("Introduce el codigo de la pelicula (Ej: P-0001):");

            codigo = entrada.nextLine().trim().toUpperCase();

            if (!codigo.matches("P-[0-9]{4}")) {
                System.out.println("Error: formato de codigo incorrecto.");
            }

        } while (!codigo.matches("P-[0-9]{4}"));

        return codigo;
    }

    private static void mostrarGeneros() {

        Genero[] generos = Genero.values();

        System.out.println("\n========== GENEROS ==========");

        for (int i = 0; i < generos.length; i++) {
            System.out.println((i + 1) + ". " + generos[i]);
        }
    }

    private static Genero pedirGenero(Scanner entrada) {

        Genero[] generos = Genero.values();

        mostrarGeneros();

        int opcion = leerOpcion(entrada, 1, generos.length);

        return generos[opcion - 1];
    }

    private static LocalDate pedirFechaNacimiento(Scanner entrada) {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        do {
            System.out.println("Introduce la fecha de nacimiento (Ej: 15/05/2000):");

            String fecha = entrada.nextLine().trim();

            try {

                LocalDate fechaNacimiento = LocalDate.parse(fecha, formatter);

                if (!fechaNacimiento.format(formatter).equals(fecha)) {

                    System.out.println("Error: fecha incorrecta.");

                } else if (fechaNacimiento.plusYears(18).isAfter(LocalDate.now())) {

                    System.out.println("Error: el cliente debe ser mayor de edad.");

                } else {

                    return fechaNacimiento;
                }

            } catch (DateTimeParseException e) {

                System.out.println("Error: introduce una fecha valida.");
            }

        } while (true);
    }
}