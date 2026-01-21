import java.io.*;
import java.util.*;

public class Main {
    // Build relative paths to datasets and log directories
    static String workingDir = System.getProperty("user.dir");
    static String datasetPath = normalizePath(workingDir + "../../../Datasets");
    static String logPath = normalizePath(workingDir + "../../../Logs/Java Logs");

    // Register available algorithms
    static Map<Integer, ISorter> algorithms = Map.of(
            1, new QuickSort(),
            2, new MergeSort(),
            3, new HeapSort()
    );

    public static void main(String[] args) {
        ensureDirectoryExists(logPath);

        // Load available dataset filenames
        File datasetFolder = new File(datasetPath);
        String[] datasets = datasetFolder.list((dir, name) -> name.endsWith(".txt"));

        if (datasets == null || datasets.length == 0) {
            System.out.println("No datasets found.");
            return;
        }

        // Print datasets
        System.out.println("\nAvailable datasets:");
        for (int i = 0; i < datasets.length; i++) {
            System.out.printf("%d - %s%n", i + 1, datasets[i]);
        }

        // User selects dataset
        Scanner scanner = new Scanner(System.in);
        System.out.print("\nSelect dataset by number: ");
        int datasetChoice = scanner.nextInt();
        if (datasetChoice < 1 || datasetChoice > datasets.length) {
            System.out.println("Invalid selection.");
            return;
        }

        String selectedDataset = datasets[datasetChoice - 1];
        String selectedDatasetFullPath = datasetPath + "/" + selectedDataset;

        // Algorithm options
        System.out.println("\nWhich algorithm do you wish to use:");
        System.out.println("1 - Quick Sort");
        System.out.println("2 - Merge Sort");
        System.out.println("3 - Heap Sort");

        System.out.print("\nSelect algorithm by number: ");
        int algoChoice = scanner.nextInt();
        ISorter sorter = algorithms.get(algoChoice);
        if (sorter == null) {
            System.out.println("Invalid algorithm selection.");
            return;
        }

        // Load dataset
        int[] data;
        try {
            data = DatasetReader.loadDataset(selectedDatasetFullPath);
        } catch (IOException e) {
            System.out.println("Error reading dataset.");
            return;
        }

        System.out.printf("%nLoaded %d values.%n", data.length);

        // Confirm before benchmarking
        System.out.print("\nDo you wish to run the sorting? (Y/N): ");
        String confirm = scanner.next().toUpperCase();
        if (!confirm.equals("Y")) {
            System.out.println("Operation cancelled.");
            return;
        }

        // Run benchmark
        BenchmarkLogger logger = new BenchmarkLogger(logPath);
        BenchmarkRunner.run(sorter, data, selectedDatasetFullPath, logger);
    }

    // Create directory if it doesn't exist
    private static void ensureDirectoryExists(String path) {
        File dir = new File(path);
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }

    // Normalize path to absolute
    private static String normalizePath(String path) {
        return new File(path).getAbsolutePath();
    }
}