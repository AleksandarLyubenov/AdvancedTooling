#pragma once
#include <string>

class BenchmarkLogger {
public:
    BenchmarkLogger(const std::string& logFilePath);

    void log(const std::string& algorithm,
        const std::string& dataset,
        size_t size,
        double wallTimeMs,
        double cpuTimeMs,
        size_t memoryBeforeKb,
        size_t memoryAfterKb);

private:
    std::string logFile;
    void ensureHeaderExists();  // Ensures header is written to CSV
};
