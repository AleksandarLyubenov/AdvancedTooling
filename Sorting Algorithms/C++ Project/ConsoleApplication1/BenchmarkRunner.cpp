#include "BenchmarkRunner.hpp"
#include <chrono>
#include <fstream>
#include <iostream>
#include <windows.h>
#include <psapi.h>
#include <ctime>
#include <thread>

// Constructor initializes the logger with the log directory path
BenchmarkRunner::BenchmarkRunner(const std::string& logDir)
    : logger(logDir) {}

// Run benchmark on a given sorting algorithm and data
void BenchmarkRunner::runBenchmark(
    const std::string& algorithm,
    const std::string& datasetFile,
    const std::vector<int>& data,
    const std::function<void(std::vector<int>&)>& sortFunction
) {
    std::vector<int> workingCopy = data;  // Copy the dataset so original isn't modified

    size_t memBefore = getCurrentMemoryUsageKb();  // Memory before sorting

    auto wallStart = std::chrono::high_resolution_clock::now(); // Start wall clock
    std::clock_t cpuStart = std::clock(); // Start CPU time

    sortFunction(workingCopy); // Execute the sort

    auto wallEnd = std::chrono::high_resolution_clock::now(); // End wall clock
    std::clock_t cpuEnd = std::clock(); // End CPU time

    size_t memAfter = getCurrentMemoryUsageKb(); // Memory after sorting

    // Calculate time durations
    double wallTimeMs = std::chrono::duration<double, std::milli>(wallEnd - wallStart).count();
    double cpuTimeMs = 1000.0 * (cpuEnd - cpuStart) / CLOCKS_PER_SEC;

    // Log the benchmark results
    logger.log(
        algorithm,
        datasetFile,
        workingCopy.size(),
        wallTimeMs,
        cpuTimeMs,
        memBefore,
        memAfter
    );
}

// Get current memory usage in KB for the running process
size_t BenchmarkRunner::getCurrentMemoryUsageKb() {
    PROCESS_MEMORY_COUNTERS_EX pmc;
    if (GetProcessMemoryInfo(GetCurrentProcess(), (PROCESS_MEMORY_COUNTERS*)&pmc, sizeof(pmc))) {
        return static_cast<size_t>(pmc.PrivateUsage / 1024); // Convert bytes to KB
    }
    return 0;
}
