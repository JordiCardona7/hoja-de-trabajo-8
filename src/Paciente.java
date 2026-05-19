public class Paciente implements Comparable<Paciente> {
    private final String nombre;
    private final String sintoma;
    private final char codigoEmergencia;

    public Paciente(String nombre, String sintoma, char codigoEmergencia) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio.");
        }
        if (sintoma == null || sintoma.trim().isEmpty()) {
            throw new IllegalArgumentException("El sintoma no puede estar vacio.");
        }

        char normalizedCode = Character.toUpperCase(codigoEmergencia);
        if (normalizedCode < 'A' || normalizedCode > 'E') {
            throw new IllegalArgumentException("El codigo de emergencia debe estar entre A y E.");
        }

        this.nombre = nombre.trim();
        this.sintoma = sintoma.trim();
        this.codigoEmergencia = normalizedCode;
    }

    public String getNombre() {
        return nombre;
    }

    public String getSintoma() {
        return sintoma;
    }

    public char getCodigoEmergencia() {
        return codigoEmergencia;
    }

    @Override
    public int compareTo(Paciente other) {
        int priorityComparison = Character.compare(this.codigoEmergencia, other.codigoEmergencia);
        if (priorityComparison != 0) {
            return priorityComparison;
        }
        return this.nombre.compareToIgnoreCase(other.nombre);
    }

    @Override
    public String toString() {
        return nombre + ", " + sintoma + ", " + codigoEmergencia;
    }
}

