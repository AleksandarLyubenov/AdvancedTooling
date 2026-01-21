use std::fs::File;
use std::io::{self, BufRead}; // For buffered line-by-line reading
use std::path::Path;

pub fn load_dataset<P: AsRef<Path>>(path: P) -> io::Result<Vec<i32>> {
    let file = File::open(path)?;

    // Wrap the file in a buffered reader for efficient line-by-line processing.
    let reader = io::BufReader::new(file);

    // Vector to hold the final parsed integers.
    let mut dataset = Vec::new();

    // Read each line from the file
    for line in reader.lines() {
        let line = line?; // Use ? to exit early if there's a read error

        let trimmed = line.trim(); // Remove leading/trailing whitespace

        // Skip comment lines and empty lines
        if trimmed.starts_with('#') || trimmed.is_empty() {
            continue;
        }

        // Attempt to parse the line into a 32-bit integer
        if let Ok(num) = trimmed.parse::<i32>() {
            dataset.push(num);
        }
    }

    // Return the dataset vector wrapped in an Ok result
    Ok(dataset)
}
