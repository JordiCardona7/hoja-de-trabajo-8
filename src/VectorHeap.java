import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Implementacion de una cola con prioridad usando un heap binario minimo.
 *
 * <p>El elemento con menor valor segun {@link Comparable#compareTo(Object)} es
 * atendido primero. En el caso de los pacientes, la prioridad A es menor que B,
 * por lo que sale antes de la cola.</p>
 *
 * @param <E> tipo de dato comparable que se almacenara en el heap
 */
public class VectorHeap<E extends Comparable<E>> implements PriorityQueue<E> {
    private final ArrayList<E> data;

    /**
     * Crea un heap vacio.
     */
    public VectorHeap() {
        this.data = new ArrayList<>();
    }

    /**
     * Crea un heap con los valores recibidos y reorganiza los datos para
     * conservar la propiedad de heap.
     *
     * @param values valores iniciales del heap
     */
    public VectorHeap(List<E> values) {
        this.data = new ArrayList<>(values);
        buildHeap();
    }

    /**
     * Inserta un valor en la cola con prioridad.
     *
     * @param value valor a insertar
     */
    @Override
    public void add(E value) {
        if (value == null) {
            throw new IllegalArgumentException("No se puede insertar null en el heap.");
        }

        data.add(value);
        percolateUp(data.size() - 1);
    }

    /**
     * Retira y devuelve el elemento de mayor prioridad.
     *
     * @return elemento con mayor prioridad
     * @throws NoSuchElementException si el heap esta vacio
     */
    @Override
    public E remove() {
        if (isEmpty()) {
            throw new NoSuchElementException("La cola con prioridad esta vacia.");
        }

        E result = data.get(0);
        E last = data.remove(data.size() - 1);
        if (!data.isEmpty()) {
            data.set(0, last);
            percolateDown(0);
        }
        return result;
    }

    /**
     * Devuelve el elemento de mayor prioridad sin retirarlo.
     *
     * @return elemento con mayor prioridad
     * @throws NoSuchElementException si el heap esta vacio
     */
    @Override
    public E getFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("La cola con prioridad esta vacia.");
        }
        return data.get(0);
    }

    /**
     * Indica si el heap esta vacio.
     *
     * @return true si no hay elementos
     */
    @Override
    public boolean isEmpty() {
        return data.isEmpty();
    }

    /**
     * Devuelve la cantidad de elementos almacenados.
     *
     * @return cantidad de elementos
     */
    @Override
    public int size() {
        return data.size();
    }

    /**
     * Elimina todos los elementos del heap.
     */
    @Override
    public void clear() {
        data.clear();
    }

    private void buildHeap() {
        for (int index = parent(data.size() - 1); index >= 0; index--) {
            percolateDown(index);
        }
    }

    private void percolateUp(int index) {
        while (index > 0) {
            int parentIndex = parent(index);
            if (data.get(index).compareTo(data.get(parentIndex)) >= 0) {
                break;
            }
            swap(index, parentIndex);
            index = parentIndex;
        }
    }

    private void percolateDown(int index) {
        while (leftChild(index) < data.size()) {
            int childIndex = leftChild(index);
            int rightIndex = rightChild(index);

            if (rightIndex < data.size()
                    && data.get(rightIndex).compareTo(data.get(childIndex)) < 0) {
                childIndex = rightIndex;
            }

            if (data.get(index).compareTo(data.get(childIndex)) <= 0) {
                break;
            }

            swap(index, childIndex);
            index = childIndex;
        }
    }

    private int parent(int index) {
        return (index - 1) / 2;
    }

    private int leftChild(int index) {
        return (2 * index) + 1;
    }

    private int rightChild(int index) {
        return (2 * index) + 2;
    }

    private void swap(int firstIndex, int secondIndex) {
        E temporary = data.get(firstIndex);
        data.set(firstIndex, data.get(secondIndex));
        data.set(secondIndex, temporary);
    }
}

