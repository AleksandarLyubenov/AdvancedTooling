import time
import os
import psutil  # Used for memory and CPU tracking

class BenchmarkRunner:
    @staticmethod
    def run(sorter, dataset, dataset_path, logger):
        dataset_size = len(dataset)
        data_to_sort = dataset.copy()  # Make a copy so original isn't modified

        process = psutil.Process(os.getpid())  # Python's way to access current process info

        # Get memory and CPU info before sorting
        gc_before = process.memory_info().rss  # Resident Set Size (RAM)
        cpu_time_before = process.cpu_times().user + process.cpu_times().system

        # Start high-resolution timer (nanoseconds, similar to Java and C++ chrono)
        start = time.perf_counter_ns()
        sorter.sort(data_to_sort)  # Execute sorting
        end = time.perf_counter_ns()

        # Memory and CPU after sort
        gc_after = process.memory_info().rss
        cpu_time_after = process.cpu_times().user + process.cpu_times().system

        # Calculate memory usage and timing
        managed_memory_kb = (gc_after - gc_before) // 1024
        private_memory_kb = gc_after // 1024
        wall_time_ns = end - start
        wall_time_ms = wall_time_ns / 1_000_000
        cpu_time_ms = (cpu_time_after - cpu_time_before) * 1000

        # Display result to user (more verbose than C++)
        print("=========================================")
        print(f"Dataset file: {dataset_path}")
        print(f"Dataset size: {dataset_size} values")
        print(f"Algorithm: {sorter.name}")

        if wall_time_ms >= 1:
            print(f"Wall time: {wall_time_ms:.3f} ms")
        else:
            print(f"Wall time: {wall_time_ns / 1000:.3f} µs")

        if cpu_time_ms >= 1:
            print(f"CPU time: {cpu_time_ms:.3f} ms")
        else:
            print(f"CPU time: {cpu_time_ms * 1000:.3f} µs")

        print(f"Managed memory delta: {managed_memory_kb} KB")
        print(f"Private memory used: {private_memory_kb} KB")
        print("=========================================")

        # Log results to CSV
        logger.log(sorter.name, dataset_path, dataset_size, wall_time_ms, cpu_time_ms, managed_memory_kb, private_memory_kb)
