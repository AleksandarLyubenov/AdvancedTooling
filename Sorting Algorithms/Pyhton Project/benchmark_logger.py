import os
import csv

class BenchmarkLogger:
    def __init__(self, log_directory):
        self.log_directory = log_directory
        os.makedirs(self.log_directory, exist_ok=True)
        self.csv_file = os.path.join(self.log_directory, "benchmark_results.csv")

        if not os.path.exists(self.csv_file):
            self.write_header()

    def write_header(self):
        with open(self.csv_file, mode='w', newline='') as f:
            writer = csv.writer(f)
            writer.writerow([
                "Algorithm",
                "Dataset File",
                "Dataset Size",
                "Wall Time (ms)",
                "CPU Time (ms)",
                "Managed Memory Delta (KB)",
                "Private Memory (KB)"
            ])

    def log(self, algorithm_name, dataset_file, dataset_size, wall_time_ms, cpu_time_ms, managed_memory_kb, private_memory_kb):
        with open(self.csv_file, mode='a', newline='') as f:
            writer = csv.writer(f)
            writer.writerow([
                algorithm_name,
                os.path.basename(dataset_file),
                dataset_size,
                f"{wall_time_ms:.3f}",
                f"{cpu_time_ms:.3f}",
                managed_memory_kb,
                private_memory_kb
            ])
