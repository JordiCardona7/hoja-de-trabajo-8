import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) {
        Path file = args.length > 0 ? Path.of(args[0]) : Path.of("pacientes.txt");

        try {
            List<Paciente> pacientes = new PacienteReader().read(file);

            System.out.println("Pacientes cargados desde: " + file.toAbsolutePath());
            boolean running = true;
            while (running) {
                printImplementationMenu();
                int option = readInt("Seleccione una opcion: ");

                switch (option) {
                    case 1 -> runVectorHeapProgram(pacientes);
                    case 2 -> runJavaPriorityQueueProgram(pacientes);
                    case 3 -> running = false;
                    default -> System.out.println("Opcion invalida.");
                }
            }
            System.out.println("Programa finalizado.");
        } catch (IOException | IllegalArgumentException exception) {
            System.out.println("Error: " + exception.getMessage());
        }
    }

    private static void printImplementationMenu() {
        System.out.println();
        System.out.println("1. Usar VectorHeap");
        System.out.println("2. Usar Java PriorityQueue");
        System.out.println("3. Salir");
    }

    private static void runVectorHeapProgram(List<Paciente> pacientes) {
        PriorityQueue<Paciente> queue = new VectorHeap<>();
        for (Paciente paciente : pacientes) {
            queue.add(paciente);
        }

        boolean changingImplementation = false;
        while (!changingImplementation) {
            printAttentionMenu("VectorHeap", queue.size());
            int option = readInt("Seleccione una opcion: ");

            switch (option) {
                case 1 -> attendNextPatient(queue);
                case 2 -> attendPatients(new EmergencyService().attendWithVectorHeap(pacientes));
                case 3 -> changingImplementation = true;
                default -> System.out.println("Opcion invalida.");
            }
        }
    }

    private static void runJavaPriorityQueueProgram(List<Paciente> pacientes) {
        java.util.PriorityQueue<Paciente> queue = new java.util.PriorityQueue<>();
        queue.addAll(pacientes);

        boolean changingImplementation = false;
        while (!changingImplementation) {
            printAttentionMenu("Java PriorityQueue", queue.size());
            int option = readInt("Seleccione una opcion: ");

            switch (option) {
                case 1 -> attendNextPatient(queue);
                case 2 -> attendPatients(new EmergencyService().attendWithJavaPriorityQueue(pacientes));
                case 3 -> changingImplementation = true;
                default -> System.out.println("Opcion invalida.");
            }
        }
    }

    private static void printAttentionMenu(String implementation, int pendingPatients) {
        System.out.println();
        System.out.println("Implementacion: " + implementation);
        System.out.println("Pacientes pendientes: " + pendingPatients);
        System.out.println("1. Atender siguiente paciente");
        System.out.println("2. Mostrar orden completo de atencion");
        System.out.println("3. Cambiar implementacion");
    }

    private static void attendNextPatient(PriorityQueue<Paciente> queue) {
        if (queue.isEmpty()) {
            System.out.println("No hay pacientes por atender.");
            return;
        }
        System.out.println("Siguiente paciente: " + queue.remove());
    }

    private static void attendNextPatient(java.util.PriorityQueue<Paciente> queue) {
        if (queue.isEmpty()) {
            System.out.println("No hay pacientes por atender.");
            return;
        }
        System.out.println("Siguiente paciente: " + queue.remove());
    }

    private static void attendPatients(List<Paciente> pacientes) {
        if (pacientes.isEmpty()) {
            System.out.println("No hay pacientes por atender.");
            return;
        }

        System.out.println();
        System.out.println("Orden de atencion:");
        for (Paciente paciente : pacientes) {
            System.out.println(paciente);
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = SCANNER.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException exception) {
                System.out.println("Ingrese un numero entero.");
            }
        }
    }
}
