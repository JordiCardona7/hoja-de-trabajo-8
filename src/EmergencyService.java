import java.util.ArrayList;
import java.util.List;

public class EmergencyService {
    public List<Paciente> attendWithVectorHeap(List<Paciente> pacientes) {
        PriorityQueue<Paciente> queue = new VectorHeap<>();
        for (Paciente paciente : pacientes) {
            queue.add(paciente);
        }
        return drainCustomQueue(queue);
    }

    public List<Paciente> attendWithJavaPriorityQueue(List<Paciente> pacientes) {
        java.util.PriorityQueue<Paciente> queue = new java.util.PriorityQueue<>();
        queue.addAll(pacientes);

        List<Paciente> attended = new ArrayList<>();
        while (!queue.isEmpty()) {
            attended.add(queue.remove());
        }
        return attended;
    }

    private List<Paciente> drainCustomQueue(PriorityQueue<Paciente> queue) {
        List<Paciente> attended = new ArrayList<>();
        while (!queue.isEmpty()) {
            attended.add(queue.remove());
        }
        return attended;
    }
}

