import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class PacienteReader {
    public List<Paciente> read(Path path) throws IOException {
        if (!Files.exists(path)) {
            throw new IOException("No existe el archivo: " + path.toAbsolutePath());
        }

        List<Paciente> pacientes = new ArrayList<>();
        List<String> lines = Files.readAllLines(path);
        for (int index = 0; index < lines.size(); index++) {
            String line = lines.get(index).trim();
            if (line.isEmpty()) {
                continue;
            }
            pacientes.add(parseLine(line, index + 1));
        }
        return pacientes;
    }

    private Paciente parseLine(String line, int lineNumber) {
        String[] parts = line.split(",");
        if (parts.length != 3) {
            throw new IllegalArgumentException(
                    "Linea " + lineNumber + " invalida. Use: nombre, sintoma, codigo");
        }

        String code = parts[2].trim();
        if (code.length() != 1) {
            throw new IllegalArgumentException(
                    "Linea " + lineNumber + " invalida. El codigo debe ser una letra de A a E.");
        }

        return new Paciente(parts[0], parts[1], code.charAt(0));
    }
}

