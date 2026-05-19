import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class VectorHeapTest {
    @Test
    public void addKeepsHighestPriorityPatientFirst() {
        VectorHeap<Paciente> heap = new VectorHeap<>();

        heap.add(new Paciente("Juan Perez", "fractura de pierna", 'C'));
        heap.add(new Paciente("Maria Ramirez", "apendicitis", 'A'));
        heap.add(new Paciente("Carmen Sarmientos", "dolores de parto", 'B'));

        assertEquals("Maria Ramirez", heap.getFirst().getNombre());
        assertEquals(3, heap.size());
    }

    @Test
    public void removeReturnsPatientsByEmergencyCode() {
        VectorHeap<Paciente> heap = new VectorHeap<>();

        heap.add(new Paciente("Juan Perez", "fractura de pierna", 'C'));
        heap.add(new Paciente("Maria Ramirez", "apendicitis", 'A'));
        heap.add(new Paciente("Lorenzo Toledo", "chikunguya", 'E'));
        heap.add(new Paciente("Carmen Sarmientos", "dolores de parto", 'B'));

        assertEquals('A', heap.remove().getCodigoEmergencia());
        assertEquals('B', heap.remove().getCodigoEmergencia());
        assertEquals('C', heap.remove().getCodigoEmergencia());
        assertEquals('E', heap.remove().getCodigoEmergencia());
        assertTrue(heap.isEmpty());
    }

    @Test
    public void removeOnEmptyHeapThrowsException() {
        VectorHeap<Paciente> heap = new VectorHeap<>();

        assertThrows(NoSuchElementException.class, heap::remove);
    }
}

