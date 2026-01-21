use sysinfo::{System, SystemExt, ProcessExt}; // Import the sysinfo crate for process and memory monitoring (this is the 4th crate I tried to use for memory logging that finally "worked")

pub fn run_benchmark<F>(
    algorithm_name: &str,
    dataset_file: &str,
    dataset_size: usize,
    sorter: F,
    logger: &crate::logger::BenchmarkLogger,
    data: &mut [i32],
) where
    F: Fn(&mut [i32]), // Sorter must be a function or closure taking &mut [i32]
{
    // Create a system object to inspect memory usage
    let mut sys = System::new();

    // Refresh process list to ensure we have up-to-date data
    sys.refresh_processes();

    // Get the current process's PID (process ID) and look it up
    let pid = sysinfo::Pid::from(std::process::id() as usize);
    let process = sys.process(pid).expect("Process not found");

    // Record memory usage before sorting (in kilobytes)
    let memory_before = process.memory();

    // Start high-resolution timer (nano seconds)
    let start = std::time::Instant::now();

    // Perform the actual sort operation
    sorter(data);

    // Measure elapsed wall-clock time
    let duration = start.elapsed();

    // Refresh memory info for current process again after sorting
    sys.refresh_process(pid);
    let process_after = sys.process(pid).expect("Process not found");

    // Get memory usage after sorting (in kilobytes)
    let memory_after = process_after.memory();

    // Calculate the change in memory usage
    let delta_memory_kb = (memory_after as i64 - memory_before as i64) as i64;

    println!("=========================================");
    println!("Dataset file: {}", dataset_file);
    println!("Dataset size: {} values", dataset_size);
    println!("Algorithm: {}", algorithm_name);
    println!("Wall time: {:.3} ms", duration.as_secs_f64() * 1000.0);
    println!("Private memory before: {} KB", memory_before);
    println!("Private memory after: {} KB", memory_after);
    println!("Memory delta: {} KB", delta_memory_kb);
    println!("=========================================");

    // Write results to CSV using the logger
    logger.log(
        algorithm_name,
        dataset_file,
        dataset_size,
        duration.as_secs_f64() * 1000.0,  // Convert seconds to milliseconds
        delta_memory_kb as u64,
        memory_after,
    );
}
