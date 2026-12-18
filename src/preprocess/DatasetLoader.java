package preprocess;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;



public class DatasetLoader {
    public CompressedTrie loadDataset(String fileName) {
        // Read file and parse
        try (BufferedReader br = new BufferedReader(new FileReader(fileName, StandardCharsets.UTF_8))) {
            CompressedTrie trie = new CompressedTrie();
            String line;
            while ((line = br.readLine()) != null) {
                if (line.isBlank()) continue;
                String[] parts = line.split("\t");
                if (parts.length < 2) continue;
                String key = parts[0].trim();
                String value = parts[1].trim();

                // Insert into CompressedTrie

                trie.insert(key, Long.parseLong(value));
            }
            trie.buildIndex();
            System.out.println(fileName + " loaded successfully.");
            return trie;
        } catch (IOException e) {
            System.out.println("Error reading file.");
            return null;
        }

    }
}