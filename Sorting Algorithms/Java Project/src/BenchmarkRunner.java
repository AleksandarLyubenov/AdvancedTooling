import java.lang.management.ManagementFactory;
import java.lang.management.ThreadMXBean;

public class BenchmarkRunner {
    public static void run(ISorter sorter, int[] dataset, String datasetPath, BenchmarkLogger logger) {
        // Clone dataset to avoid modifying original input
        int[] dataToSort = dataset.clone();
        int datasetSize = dataToSort.length;

        // Memory measurement
        Runtime runtime = Runtime.getRuntime();

        // For tracking CPU time specific to current thread
        ThreadMXBean bean = ManagementFactory.getThreadMXBean();

        // Benchmark start

        // Total memory used before sorting
        long memoryBefore = runtime.totalMemory() - runtime.freeMemory();

        // CPU time used by this thread before sort (in nanoseconds)
        long cpuBefore = bean.getCurrentThreadCpuTime();

        // Start wall clock timer (nano time, as some sorting was less than a millisecond with a 100 number dataset)
        long start = System.nanoTime();

        // Execute the sorting algorithm
        sorter.sort(dataToSort);

        // Stop wall clock timer
        long end = System.nanoTime();

        // After benchmark ends

        // Total memory used after sorting
        long memoryAfter = runtime.totalMemory() - runtime.freeMemory();

        // CPU time used by this thread after sort
        long cpuAfter = bean.getCurrentThreadCpuTime();

        // Memory delta during sort (KB)
        long managedMemoryDelta = (memoryAfter - memoryBefore) / 1024;

        // Final memory usage (KB)
        long privateMemory = memoryAfter / 1024;

        // Wall time and CPU time in milliseconds
        long wallTimeNs = end - start;
        long cpuTimeNs = cpuAfter - cpuBefore;
        double wallTimeMs = wallTimeNs / 1_000_000.0;
        double cpuTimeMs = cpuTimeNs / 1_000_000.0;

        System.out.println("=========================================");
        System.out.printf("Dataset file: %s%n", datasetPath);
        System.out.printf("Dataset size: %d values%n", datasetSize);
        System.out.printf("Algorithm: %s%n", sorter.getName());

        // Show precise wall time (ms or µs)
        if (wallTimeMs >= 1)
            System.out.printf("Wall time: %.3f ms%n", wallTimeMs);
        else
            System.out.printf("Wall time: %.3f µs%n", wallTimeNs / 1000.0);

        // Show precise CPU time (ms or µs)
        if (cpuTimeMs >= 1)
            System.out.printf("CPU time: %.3f ms%n", cpuTimeMs);
        else
            System.out.printf("CPU time: %.3f µs%n", cpuTimeNs / 1000.0);

        System.out.printf("Managed memory delta: %d KB%n", managedMemoryDelta);
        System.out.printf("Private memory used: %d KB%n", privateMemory);
        System.out.println("=========================================");

        // Log benchmark results to CSV
        logger.log(sorter.getName(), datasetPath, datasetSize, wallTimeMs, cpuTimeMs, managedMemoryDelta, privateMemory);
    }
}