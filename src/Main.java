import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Please enter the name of the input file:");
        Scanner scanner = new Scanner(System.in);
        String fileName = scanner.nextLine();

        DatasetLoader loader = new DatasetLoader();
        loader.loadDataset(fileName);
        System.out.println(fileName + " loaded successfully.");

//Choose the search method
        System.out.println("Choose method (1: Baseline, 2: Sparse Table, 3: Fischer-Heun):");
        int methodChoice = Integer.parseInt(scanner.nextLine());

// Start the search loop
while (true ) {
            System.out.println("Please enter the prefix to search for(or 'exit' to quit) :");
            String prefix = scanner.nextLine();

            if (prefix.equals("exit")) {
                break;
            }

            System.out.println("Please enter the number of suggestions to display:");
            int k = Integer.parseInt(scanner.nextLine());
            QueryProcessor queryProcessor = new QueryProcessor();
            String results = queryProcessor.search(prefix, k, methodChoice);
            System.out.println(results);
        }
        scanner.close();
    }
}
