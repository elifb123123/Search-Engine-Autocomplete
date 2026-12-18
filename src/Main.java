import preprocess.DatasetLoader;
import preprocess.CompressedTrie;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CompressedTrie trie = null;

        System.out.println("Welcome to the Search Application!");
        System.out.println("Please enter 'exit' to quit the application at any time.");

        while (trie == null) {
            System.out.println("Please enter the name of the input file:");
            String fileName = nextLine(scanner);

            DatasetLoader loader = new DatasetLoader();
            trie = loader.loadDataset(fileName);

        }


//Choose the search method
        System.out.println("Choose method (1: Baseline, 2: Sparse Table, 3: Fischer-Heun):");
        int methodChoice = Integer.parseInt(nextLine(scanner));

// Start the search loop
        QueryProcessor queryProcessor = new QueryProcessor( trie );
        while (true) {
            System.out.println("Please enter the prefix to search for:");
            String prefix = nextLine(scanner);
            System.out.println("Please enter the number of suggestions to display:");
            int k = Integer.parseInt(nextLine(scanner));
            String results = queryProcessor.search(prefix, k, methodChoice);
            System.out.println(results);

        }
    }

    // Helper method to read the next line and handle 'exit' command.
    private static String nextLine(Scanner scanner) {
        String input = scanner.nextLine().trim();
        if (input.equalsIgnoreCase("exit")) {
            System.out.println("Exiting...");
            scanner.close();
            System.exit(0);
        }
        return input;
    }
}
