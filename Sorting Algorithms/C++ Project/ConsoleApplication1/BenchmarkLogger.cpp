#include "BenchmarkLogger.hpp"
#include <fstream>
#include <filesystem>
#include <iostream>

namespace fs = std::filesystem;

// Initialize logger and ensure header is in the CSV file
BenchmarkLogger::BenchmarkLogger(const std::string& logFilePath)
    : logFile(logFilePath) {
    ensureHeaderExists();
}

// Ensures the log file and directory exist and contain header row
void BenchmarkLogger::ensureHeaderExists() {
    fs::path filePath(logFile);
    fs::path parentDir = filePath.parent_path();

    if (!fs::exists(parentDir)) {
        fs::create_directories(parentDir);
    }

    if (!fs::exists(logFile)) {
        std::ofstream out(logFile);
        if (out) {
            out << "Algorithm,Dataset,Size,Wall Time (ms),CPU Time (ms),Memory Before (KB),Memory After (KB),Memory Delta (KB)\n";
            out.close();
        }
        else {
            std::cerr << "Failed to create log file: " << logFile << "\n";
        }
    }
}

// Append benchmark results to CSV log file
void BenchmarkLogger::log(const std::string& algorithm,
    const std::string& dataset,
    size_t size,
    double wallTimeMs,
    double cpuTimeMs,
    size_t memoryBeforeKb,
    size_t memoryAfterKb) {

    std::ofstream logStream(logFile, std::ios::app);
    if (!logStream) {
        std::cerr << "Failed to open log file: " << logFile << "\n";
        return;
    }

    size_t delta = (memoryAfterKb > memoryBeforeKb) ? (memoryAfterKb - memoryBeforeKb) : 0;

    logStream << algorithm << ","
        << dataset << ","
        << size << ","
        << wallTimeMs << ","
        << cpuTimeMs << ","
        << memoryBeforeKb << ","
        << memoryAfterKb << ","
        << delta << "\n";
}
