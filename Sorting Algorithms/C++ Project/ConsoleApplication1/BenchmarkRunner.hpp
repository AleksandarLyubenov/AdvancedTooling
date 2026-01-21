#pragma once

#include <string>
#include <vector>
#include <functional>
#include "BenchmarkLogger.hpp"

class BenchmarkRunner {
public:
    BenchmarkRunner(const std::string& logDir);

    // Runs a benchmark for the specified algorithm
    void runBenchmark(
        const std::string& algorithm,
        const std::string& datasetFile,
        const std::vector<int>& data,
        const std::function<void(std::vector<int>&)>& sortFunction
    );

private:
    BenchmarkLogger logger;
    size_t getCurrentMemoryUsageKb();  // Helper to get process memory usage
};
