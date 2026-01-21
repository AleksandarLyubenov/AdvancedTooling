import java.io.*;
import java.util.*;

public class DatasetReader {
    public static int[] loadDataset(String filePath) throws IOException {
        List<Integer> dataList = new ArrayList<>(); // Temporary list to hold the values

        // Set up buffered reader for efficient line-by-line file reading
        BufferedReader reader = new BufferedReader(new FileReader(filePath));
        String line;

        // Read file line by line
        while ((line = reader.readLine()) != null) {
            // Skip lines that are comments or empty
            if (line.startsWith("#") || line.trim().isEmpty()) {
                continue;
            }

            // Parse the line into an integer and store it
            dataList.add(Integer.parseInt(line.trim()));
        }

        reader.close(); // Close file to release system resources

        // Convert List<Integer> to primitive int[] for performance
        return dataList.stream().mapToInt(i -> i).toArray();
    }
}