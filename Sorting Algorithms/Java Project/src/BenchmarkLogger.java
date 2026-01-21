import java.io.*;

public class BenchmarkLogger {
    private final String logDirectory; // Path where log file will be stored
    private final File csvFile; // Reference to the actual CSV log file

    public BenchmarkLogger(String logDirectory) {
        this.logDirectory = logDirectory;

        // Ensure the log directory exists (creates if missing)
        File dir = new File(logDirectory);
        if (!dir.exists()) {
            dir.mkdirs(); // Recursive creation of directory tree
        }

        // Define the log file inside the log directory
        this.csvFile = new File(dir, "benchmark_results.csv");

        // If this is the first time creating the file, write the header
        if (!csvFile.exists()) {
            writeHeader();
        }
    }

    // Writes the CSV header row (if file is new)
    private void writeHeader() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(csvFile, true))) {
            writer.println("Algorithm,Dataset File,Dataset Size,Wall Time (ms),CPU Time (ms),Managed Memory Delta (KB),Private Memory (KB)");
        } catch (IOException e) {
            e.printStackTrace(); // Print any errors during file creation
        }
    }

    // Logs one benchmark entry into the CSV
    public void log(String algorithmName, String datasetFile, int datasetSize,
                    double wallTimeMs, double cpuTimeMs, long managedMemoryKb, long privateMemoryKb) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(csvFile, true))) {
            // Escape commas in dataset path to preserve CSV structure
            writer.printf("%s,%s,%d,%.3f,%.3f,%d,%d%n",
                    algorithmName,
                    datasetFile.replace(",", ""), // Avoid breaking CSV formatting (this is more complicated)
                    datasetSize,
                    wallTimeMs,
                    cpuTimeMs,
                    managedMemoryKb,
                    privateMemoryKb
            );
        } catch (IOException e) {
            e.printStackTrace(); // Log any writing errors
        }
    }
}
