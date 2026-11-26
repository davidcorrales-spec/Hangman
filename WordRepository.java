package model;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

public class WordRepository {
    private final Path filePath;
    private final Random random;

    public WordRepository(Path filePath) {
        this.filePath = filePath;
        this.random = new Random();
    }

    public String pickRandomWord() throws IOException {
        if (!Files.exists(filePath) || !Files.isReadable(filePath)) {
            throw new IOException("No se puede leer el archivo palabras.txt.");
        }

        List<String> words = Files.readAllLines(filePath, StandardCharsets.UTF_8).stream()
            .map(String::trim)
            .filter(line -> !line.isEmpty())
            .collect(Collectors.toList());

        if (words.isEmpty()) {
            throw new IOException("El archivo palabras.txt está vacío.");
        }

        return words.get(random.nextInt(words.size()));
    }
}