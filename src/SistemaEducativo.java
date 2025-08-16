import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;
import java.text.SimpleDateFormat;

public class SistemaEducativo {
    private static ArrayList<Estudiante> estudiantes = new ArrayList<>();
    private static ArrayList<Grado> grados = new ArrayList<>();
    private static ArrayList<Seccion> secciones = new ArrayList<>();
    private static ArrayList<Inscripcion> inscripciones = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void registrarEstudiante() {
        try {
            System.out.println("\n=== REGISTRO DE ESTUDIANTE ===");
            System.out.print("Ingrese el carné: ");
            String carnet = scanner.nextLine();
            System.out.print("Ingrese el nombre: ");
            String nombre = scanner.nextLine();
            System.out.print("Ingrese el apellido: ");
            String apellido = scanner.nextLine();
            System.out.print("Ingrese la fecha de nacimiento (dd/MM/yyyy): ");
            String fechaStr = scanner.nextLine();
            SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
            Date fechaNacimiento = dateFormat.parse(fechaStr);
            System.out.print("Ingrese el correo electrónico: ");
            String correo = scanner.nextLine();
            System.out.print("Ingrese el teléfono: ");
            String telefono = scanner.nextLine();

            Estudiante estudiante = new Estudiante(carnet, nombre, apellido,
                    fechaNacimiento, correo, telefono);
            estudiantes.add(estudiante);
            System.out.println("Estudiante registrado exitosamente!");
        } catch (Exception e) {
            System.out.println("Error al registrar estudiante: " + e.getMessage());
        }
    }

    public static void registrarGrado() {
        System.out.println("\n=== REGISTRO DE GRADO ===");
        System.out.print("Ingrese el código del grado: ");
        String codigo = scanner.nextLine();
        System.out.print("Ingrese la descripción del grado: ");
        String descripcion = scanner.nextLine();

        Grado grado = new Grado(codigo, descripcion);
        grados.add(grado);
        System.out.println("Grado registrado exitosamente!");
    }

    public static void registrarSeccion() {
        System.out.println("\n=== REGISTRO DE SECCIÓN ===");
        System.out.print("Ingrese el código de la sección: ");
        String codigo = scanner.nextLine();
        System.out.print("Ingrese la descripción de la sección: ");
        String descripcion = scanner.nextLine();

        Seccion seccion = new Seccion(codigo, descripcion);
        secciones.add(seccion);
        System.out.println("Sección registrada exitosamente!");
    }

    public static void realizarInscripcion() {
        try {
            System.out.println("\n=== REGISTRO DE INSCRIPCIÓN ===");

            if (estudiantes.isEmpty() || grados.isEmpty() || secciones.isEmpty()) {
                System.out.println("Error: Debe haber al menos un estudiante, grado y sección registrados");
                return;
            }

            // Mostrar estudiantes disponibles
            System.out.println("\nEstudiantes disponibles:");
            for (int i = 0; i < estudiantes.size(); i++) {
                Estudiante e = estudiantes.get(i);
                System.out.println(i + ". " + e.getNombre() + " " + e.getApellido());
            }
            System.out.print("Seleccione el número del estudiante: ");
            int estIndex = Integer.parseInt(scanner.nextLine());

            // Mostrar grados disponibles
            System.out.println("\nGrados disponibles:");
            for (int i = 0; i < grados.size(); i++) {
                Grado g = grados.get(i);
                System.out.println(i + ". " + g.getDescripcion());
            }
            System.out.print("Seleccione el número del grado: ");
            int gradoIndex = Integer.parseInt(scanner.nextLine());

            // Mostrar secciones disponibles
            System.out.println("\nSecciones disponibles:");
            for (int i = 0; i < secciones.size(); i++) {
                Seccion s = secciones.get(i);
                System.out.println(i + ". " + s.getDescripcion());
            }
            System.out.print("Seleccione el número de la sección: ");
            int seccionIndex = Integer.parseInt(scanner.nextLine());

            System.out.print("Ingrese el código de inscripción: ");
            String codigoInscripcion = scanner.nextLine();

            Inscripcion inscripcion = new Inscripcion(
                    codigoInscripcion,
                    estudiantes.get(estIndex),
                    grados.get(gradoIndex),
                    secciones.get(seccionIndex),
                    new Date()
            );

            inscripciones.add(inscripcion);
            System.out.println("Inscripción realizada exitosamente!");
        } catch (Exception e) {
            System.out.println("Error al realizar la inscripción: " + e.getMessage());
        }
    }

    public static void mostrarInscripciones() {
        System.out.println("\n=== INSCRIPCIONES REALIZADAS ===");
        if (inscripciones.isEmpty()) {
            System.out.println("No hay inscripciones registradas.");
            return;
        }

        for (Inscripcion i : inscripciones) {
            System.out.println("\nCódigo de inscripción: " + i.getCodigoInscripcion());
            System.out.println("Estudiante: " + i.getEstudiante().getNombre() + " " +
                    i.getEstudiante().getApellido());
            System.out.println("Grado: " + i.getGrado().getDescripcion());
            System.out.println("Sección: " + i.getSeccion().getDescripcion());
            System.out.println("Fecha: " + new SimpleDateFormat("dd/MM/yyyy").format(i.getFechaInscripcion()));
        }
    }

    public static void mostrarMenu() {
        System.out.println("\n=== SISTEMA EDUCATIVO ===");
        System.out.println("1. Registrar Estudiante");
        System.out.println("2. Registrar Grado");
        System.out.println("3. Registrar Sección");
        System.out.println("4. Realizar Inscripción");
        System.out.println("5. Mostrar Inscripciones");
        System.out.println("6. Salir");
        System.out.print("Seleccione una opción: ");
    }

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            try {
                opcion = Integer.parseInt(scanner.nextLine());
                switch (opcion) {
                    case 1:
                        registrarEstudiante();
                        break;
                    case 2:
                        registrarGrado();
                        break;
                    case 3:
                        registrarSeccion();
                        break;
                    case 4:
                        realizarInscripcion();
                        break;
                    case 5:
                        mostrarInscripciones();
                        break;
                    case 6:
                        System.out.println("¡Gracias por usar el sistema!");
                        break;
                    default:
                        System.out.println("Opción no válida");
                }
            } catch (NumberFormatException e) {
                System.out.println("Por favor, ingrese un número válido");
                opcion = 0;
            }
        } while (opcion != 6);

        scanner.close();
    }
}
