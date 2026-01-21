mod dataset; // Handles reading the dataset from disk
mod logger; // Handles logging results to a CSV
mod benchmark; // Runs the actual benchmarking logic
mod algorithms; // Contains the sorting algorithm implementations

// Bring in standard IO utilities
use std::io::{self, Write};

// Bring in algorithm implementations
use algorithms::{
    quick_sort::QuickSort,
    merge_sort::MergeSort,
    heap_sort::HeapSort,
};

fn main() {
    let working_dir = std::env::current_dir().unwrap();

    // Construct paths to the dataset and logging directories
    let dataset_dir = working_dir.join("../../Datasets");
    let log_dir = working_dir.join("../../Logs/Rust Logs");

    // Read all .txt files from the dataset directory
    let datasets: Vec<_> = std::fs::read_dir(&dataset_dir)
        .unwrap()
        .filter_map(|entry| entry.ok())  // Remove any I/O errors
        .filter(|entry| entry.file_name().to_str().unwrap().ends_with(".txt"))
        .collect();

    // Exit early if no datasets found
    if datasets.is_empty() {
        println!("No datasets found.");
        return;
    }

    // Show dataset file options to user
    println!("\nAvailable datasets:");
    for (i, entry) in datasets.iter().enumerate() {
        println!("{} - {}", i + 1, entry.file_name().to_str().unwrap());
    }

    // Read dataset selection
    print!("\nSelect dataset by number: ");
    io::stdout().flush().unwrap(); // Required in Rust to flush print buffer before user input
    let dataset_choice = read_choice(1, datasets.len());
    let selected_dataset = &datasets[dataset_choice - 1];
    let selected_path = selected_dataset.path();
    let filename_osstring = selected_dataset.file_name();
    let dataset_file = filename_osstring.to_string_lossy().to_string();  // Convert OS string to safe UTF-8 String

    println!("Selected dataset: {}", dataset_file);

    // Ask user to select sorting algorithm
    println!("\nSelect sorting algorithm:");
    println!("1 - Quick Sort");
    println!("2 - Merge Sort");
    println!("3 - Heap Sort");

    print!("\nSelect algorithm by number: ");
    io::stdout().flush().unwrap();
    let algo_choice = read_choice(1, 3); // Acceptable range is 1–3

    // Create the logger and load dataset
    let logger = logger::BenchmarkLogger::new(log_dir.to_str().unwrap());
    let mut data = dataset::load_dataset(&selected_path).unwrap();
    let dataset_size = data.len();

    // Map user input to string used for logging
    let algorithm_name = match algo_choice {
        1 => "QuickSort",
        2 => "MergeSort",
        3 => "HeapSort",
        _ => unreachable!(), // Rust safety (this branch is logically unreachable)
    };

    // Ask user for confirmation before running
    println!("\nDo you wish to run sorting? (Y/N): ");
    let mut confirm = String::new();
    io::stdin().read_line(&mut confirm).unwrap();
    if !confirm.trim().eq_ignore_ascii_case("Y") {
        println!("Cancelled.");
        return;
    }

    // Run the benchmark using the selected algorithm
    match algo_choice {
        1 => benchmark::run_benchmark(algorithm_name, &dataset_file, dataset_size, |d| QuickSort.sort(d), &logger, &mut data),
        2 => benchmark::run_benchmark(algorithm_name, &dataset_file, dataset_size, |d| MergeSort.sort(d), &logger, &mut data),
        3 => benchmark::run_benchmark(algorithm_name, &dataset_file, dataset_size, |d| HeapSort.sort(d), &logger, &mut data),
        _ => unreachable!(),  // Again, ensures no other value reaches this point
    }
}

// Helper function to read and validate numeric user input between min and max
fn read_choice(min: usize, max: usize) -> usize {
    loop {
        let mut input = String::new();
        io::stdin().read_line(&mut input).unwrap();
        if let Ok(num) = input.trim().parse::<usize>() {
            if num >= min && num <= max {
                return num;
            }
        }
        // If invalid, print a message and retry
        print!("Invalid choice. Enter a number between {} and {}: ", min, max);
        io::stdout().flush().unwrap();
    }
}