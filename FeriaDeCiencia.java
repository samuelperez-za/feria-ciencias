import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class FeriaDeCiencia {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Estudiante> estudiantes = new ArrayList<>();

        System.out.println(" Bienvenido a la fera de la ciencia");

        while (true) {
            try {
                System.out.print("\nNombre del participante: ");
                String nombre = scanner.nextLine();

                System.out.print("Edad de " + nombre + ": ");
                int edad = scanner.nextInt();

                System.out.print("Nivel de creatividad de " + nombre + " (1-100): ");
                int creatividad = scanner.nextInt();
                scanner.nextLine();

                System.out.print("Tipo de invento (1:Mecánica, 2:Software, 3:Química): ");
                String tipoCreacion = scanner.nextLine();
                
                Estudiante nuevoEstudiante = null;

                switch (tipoCreacion) {
                    case "1":
                        System.out.print("Nombre del invento: ");
                        String nombreMaquina = scanner.nextLine();
                        System.out.print("Materiales principales: ");
                        String materiales = scanner.nextLine();
                        nuevoEstudiante = new EstudianteMecanico(nombre, edad, creatividad, nombreMaquina, materiales);
                        break;
                    case "2":
                        System.out.print("Nombre del programa: ");
                        String nombrePrograma = scanner.nextLine();
                        System.out.print("Lenguaje de programación: ");
                        String lenguaje = scanner.nextLine();
                        nuevoEstudiante = new EstudianteSoftware(nombre, edad, creatividad, nombrePrograma, lenguaje);
                        break;
                    case "3":
                        System.out.print("Nombre del experimento: ");
                        String nombreExperimento = scanner.nextLine();
                        System.out.print("Tipo de reacción: ");
                        String reaccion = scanner.nextLine();
                        nuevoEstudiante = new EstudianteQuimico(nombre, edad, creatividad, nombreExperimento, reaccion);
                        break;
                    default:
                        System.out.println("Tipo de creación no válida. Intente de nuevo.");
                        continue;
                }

                estudiantes.add(nuevoEstudiante);
                System.out.println(nombre + " ha sido registrado exitosamente!");

                System.out.print("\n¿Desea registrar otro estudiante? (s/n): ");
                String continuar = scanner.nextLine().toLowerCase();
                if (!continuar.equals("s")) {
                    break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Por favor, ingrese un número válido para la edad y la creatividad.");
                scanner.nextLine(); 
            }
        }

        System.out.println("\n PONER PUNTOS EXTRA ");

        for (Estudiante estudiante : estudiantes) {
            try {
                System.out.print("¿Cuántos puntos de creatividad ganó " + estudiante.getNombre() + "?: ");
                int puntosGanados = scanner.nextInt();
                scanner.nextLine();
                estudiante.ganarPuntos(puntosGanados);
            } catch (InputMismatchException e) {
                System.out.println(" Error: Ingrese un número válido de puntos.");
                scanner.nextLine();
            }
        }

        System.out.println("\n ¡LOS INVENTO SE PRESENTARAN! ");

        for (Estudiante estudiante : estudiantes) {
            System.out.println("\n---------------------------------------------");
            System.out.println("Estado final -> " + estudiante.toString());
            estudiante.presentarCreacion();
        }

        System.out.println("\n\n¡fINALIZARON LAS PRESENTACIONES!");
        scanner.close();
    }
}

class Estudiante {
    private String nombre;
    private int edad;
    private int nivelDeCreatividad;

    public Estudiante(String nombre, int edad, int nivelDeCreatividad) {
        this.nombre = nombre;
        this.edad = edad;
        this.nivelDeCreatividad = nivelDeCreatividad;
    }

    public String getNombre() {
        return nombre;
    }

    public void ganarPuntos(int puntos) {
        if (puntos > 0) {
            this.nivelDeCreatividad += puntos;
            System.out.println("¡El Estudiante " + this.nombre + "! Ha ganado " + puntos + " puntos de creatividad.");
        } else {
            System.out.println("La cantidad de puntos debe ser positiva.");
        }
    }

    public void presentarCreacion() {
        System.out.println(this.nombre + " se prepara para exponer su invento...");
    }

    @Override
    public String toString() {
        return "Estudiante: " + this.nombre + ", Edad: " + this.edad + ", Creatividad: " + this.nivelDeCreatividad;
    }
}

class EstudianteMecanico extends Estudiante {
    private String nombreMaquina;
    private String materiales;

    public EstudianteMecanico(String nombre, int edad, int nivelDeCreatividad, String nombreMaquina, String materiales) {
        super(nombre, edad, nivelDeCreatividad);
        this.nombreMaquina = nombreMaquina;
        this.materiales = materiales;
    }

    @Override
    public void presentarCreacion() {
        System.out.println(" Soy " + getNombre() + " y les presento mi máquina: '" + this.nombreMaquina + "'.");
        System.out.println(" Construida con " + this.materiales );
    }
}

class EstudianteSoftware extends Estudiante {
    private String nombrePrograma;
    private String lenguaje;

    public EstudianteSoftware(String nombre, int edad, int nivelDeCreatividad, String nombrePrograma, String lenguaje) {
        super(nombre, edad, nivelDeCreatividad);
        this.nombrePrograma = nombrePrograma;
        this.lenguaje = lenguaje;
    }

    @Override
    public void presentarCreacion() {
        System.out.println(" Soy " + getNombre() + ". He desarrollado '" + this.nombrePrograma + "'.");
        System.out.println(" Es un algoritmo escrito en " + this.lenguaje );
    }
}

class EstudianteQuimico extends Estudiante {
    private String nombreExperimento;
    private String reaccion;

    public EstudianteQuimico(String nombre, int edad, int nivelDeCreatividad, String nombreExperimento, String reaccion) {
        super(nombre, edad, nivelDeCreatividad);
        this.nombreExperimento = nombreExperimento;
        this.reaccion = reaccion;
    }

    @Override
    public void presentarCreacion() {
        System.out.println(" Soy " + getNombre() + " y mi experimento es '" + this.nombreExperimento + "'.");
        System.out.println(" Presenciaremos una reacción de " + this.reaccion );
    }
}