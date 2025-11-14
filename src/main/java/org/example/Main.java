package org.example;
import dao.UsuarioDAO;
import dao.EntrenadorDAO;
import dao.RutinaDAO;
import dao.EjercicioDAO;
import model.Usuario;
import model.Entrenador;
import model.Rutina;
import model.Ejercicio;
import java.util.List;
import java.util.Scanner;
public class Main {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {

        UsuarioDAO usuarioDAO = new UsuarioDAO();
        EntrenadorDAO entrenadorDAO = new EntrenadorDAO();
        RutinaDAO rutinaDAO = new RutinaDAO();
        EjercicioDAO ejercicioDAO = new EjercicioDAO();

        int opcion;

        do {
            System.out.println("\n==== MENU PRINCIPAL - GIMNASIO ====");
            System.out.println("1. Usuarios");
            System.out.println("2. Entrenadores");
            System.out.println("3. Rutinas");
            System.out.println("4. Ejercicios");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = leerInt();

            switch (opcion) {
                case 1: menuUsuarios(usuarioDAO); break;
                case 2: menuEntrenadores(entrenadorDAO); break;
                case 3: menuRutinas(rutinaDAO); break;
                case 4: menuEjercicios(ejercicioDAO); break;
                case 0: System.out.println("Saliendo..."); break;
                default: System.out.println("Opción inválida.");
            }

        } while (opcion != 0);
    }
    public static void menuUsuarios(UsuarioDAO dao) {
        int opc;
        do {
            System.out.println("\n--- SUBMENÚ USUARIOS ---");
            System.out.println("1. Crear Usuario");
            System.out.println("2. Listar Usuarios");
            System.out.println("0. Volver");
            opc = leerInt();

            switch (opc) {
                case 1 -> crearUsuario(dao);
                case 2 -> listarUsuarios(dao);
                case 0 -> System.out.println("Volviendo...");
                default -> System.out.println("Opción inválida.");
            }

        } while (opc != 0);
    }

    public static void menuEntrenadores(EntrenadorDAO dao) {
        int opc;
        do {
            System.out.println("\n--- SUBMENÚ ENTRENADORES ---");
            System.out.println("1. Crear Entrenador");
            System.out.println("2. Listar Entrenadores");
            System.out.println("0. Volver");
            opc = leerInt();

            switch (opc) {
                case 1 -> crearEntrenador(dao);
                case 2 -> listarEntrenadores(dao);
                case 0 -> System.out.println("Volviendo...");
                default -> System.out.println("Opción inválida.");
            }

        } while (opc != 0);
    }

    public static void menuRutinas(RutinaDAO dao) {
        int opc;
        do {
            System.out.println("\n--- SUBMENÚ RUTINAS ---");
            System.out.println("1. Crear Rutina");
            System.out.println("2. Listar Rutinas");
            System.out.println("0. Volver");
            opc = leerInt();

            switch (opc) {
                case 1 -> crearRutina(dao);
                case 2 -> listarRutinas(dao);
                case 0 -> System.out.println("Volviendo...");
                default -> System.out.println("Opción inválida.");
            }

        } while (opc != 0);
    }

    public static void menuEjercicios(EjercicioDAO dao) {
        int opc;
        do {
            System.out.println("\n--- SUBMENÚ EJERCICIOS ---");
            System.out.println("1. Crear Ejercicio");
            System.out.println("2. Listar Ejercicios");
            System.out.println("0. Volver");
            opc = leerInt();

            switch (opc) {
                case 1 -> crearEjercicio(dao);
                case 2 -> listarEjercicios(dao);
                case 0 -> System.out.println("Volviendo...");
                default -> System.out.println("Opción inválida.");
            }

        } while (opc != 0);
    }

    private static void crearUsuario(UsuarioDAO dao) {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Edad: ");
        int edad = leerInt();

        System.out.print("Peso: ");
        double peso = leerDouble();

        Usuario u = new Usuario(nombre, edad, peso);
        dao.insertar(u);

        System.out.println("Usuario creado");
    }

    private static void listarUsuarios(UsuarioDAO dao) {
        System.out.println("------ LISTA DE USUARIOS ------");
        List<Usuario> lista = dao.listar();
        lista.forEach(System.out::println);
    }

    private static void crearEntrenador(EntrenadorDAO dao) {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Especialidad: ");
        String esp = sc.nextLine();

        Entrenador e = new Entrenador(nombre, esp);
        dao.insertar(e);

        System.out.println(" Entrenador creado");
    }
    private static void listarEntrenadores(EntrenadorDAO dao) {
        System.out.println("------ LISTA DE ENTRENADORES ------");
        List<Entrenador> lista = dao.listar();
        lista.forEach(System.out::println);
    }
    private static void crearRutina(RutinaDAO dao) {
        System.out.print("Nombre rutina: ");
        String nombre = sc.nextLine();

        System.out.print("Descripción: ");
        String descripcion = sc.nextLine();

        System.out.print("ID usuario: ");
        int usuarioId = leerInt();

        System.out.print("ID entrenador: ");
        int entrenadorId = leerInt();

        Rutina r = new Rutina(nombre, descripcion, usuarioId, entrenadorId);
        dao.insertar(r);

        System.out.println("Rutina creada");
    }
    private static void listarRutinas(RutinaDAO dao) {
        System.out.println("------ LISTA DE RUTINAS ------");
        List<Rutina> lista = dao.listar();
        lista.forEach(System.out::println);
    }
    private static void crearEjercicio(EjercicioDAO dao) {
        System.out.print("Nombre ejercicio: ");
        String nombre = sc.nextLine();

        System.out.print("Series: ");
        int series = leerInt();

        System.out.print("Repeticiones: ");
        int rep = leerInt();

        System.out.print("ID rutina: ");
        int rutinaId = leerInt();

        Ejercicio e = new Ejercicio(nombre, series, rep, rutinaId);
        dao.insertar(e);

        System.out.println("Ejercicio creado");
    }
    private static void listarEjercicios(EjercicioDAO dao) {
        System.out.println("------ LISTA DE EJERCICIOS ------");
        List<Ejercicio> lista = dao.listar();
        lista.forEach(System.out::println);
    }
    public static int leerInt() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.print("Número inválido, intente de nuevo: ");
            }
        }
    }
    public static double leerDouble() {
        while (true) {
            try {
                return Double.parseDouble(sc.nextLine());
            } catch (Exception e) {
                System.out.print("Valor decimal inválido, intente de nuevo: ");
            }
        }
    }
}
