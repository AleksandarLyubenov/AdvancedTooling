use std::fs::OpenOptions;
use std::path::Path;
use csv::Writer;

pub struct BenchmarkLogger {
    file_path: String, // Path to the CSV log file
}

impl BenchmarkLogger {
    pub fn new(log_dir: &str) -> Self {
        std::fs::create_dir_all(log_dir).unwrap(); // Ensure directory exists

        let file_path = format!("{}/benchmark_results.csv", log_dir);

        // If the CSV file doesn't exist, create it with header row
        if !Path::new(&file_path).exists() {
            let mut writer = Writer::from_path(&file_path).unwrap();
            writer.write_record(&[
                "Algorithm",
                "Dataset File",
                "Dataset Size",
                "Wall Time (ms)",
                "Managed Memory (KB)",
                "Private Memory (KB)",
            ]).unwrap();
            writer.flush().unwrap(); // Ensure data is written to disk
        }

        // Return logger with file path stored
        Self { file_path }
    }

    // Logs a single benchmark record to the CSV file
    pub fn log(
        &self,
        algorithm: &str,
        dataset_file: &str,
        dataset_size: usize,
        wall_time_ms: f64,
        managed_memory_kb: u64,
        private_memory_kb: u64,
    ) {
        // Open the file in append mode
        let mut writer = Writer::from_writer(
            OpenOptions::new().append(true).open(&self.file_path).unwrap()
        );

        // Write a single line of results
        writer.write_record(&[
            algorithm,
            dataset_file,
            &dataset_size.to_string(),
            &format!("{:.3}", wall_time_ms),
            &managed_memory_kb.to_string(),
            &private_memory_kb.to_string(),
        ]).unwrap();

        writer.flush().unwrap(); // Make sure the write is committed
    }
}
