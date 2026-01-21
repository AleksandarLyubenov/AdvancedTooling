#include <iostream>
#include <string>
#include <vector>
#include <filesystem>
#include "DatasetReader.hpp"
#include "BenchmarkRunner.hpp"
#include "MergeSort.hpp"
#include "QuickSort.hpp"
#include "HeapSort.hpp"

namespace fs = std::filesystem; // REQUIRES C++17, do not make the same mistake as I did.

// Prompt user for choice (within range)
int readChoice(int min, int max) {
    int choice;
    while (true) {
        std::cout << "Enter choice [" << min << "-" << max << "]: ";
        std::cin >> choice;
        if (choice >= min && choice <= max) break;
        std::cout << "Invalid input. Try again.\n";
    }
    return choice;
}

int main() {
    // Paths for dataset and logs
    fs::path datasetDir = fs::current_path() / "../../../Datasets";
    fs::path logDir = fs::current_path() / "../../../Logs/C++ Logs";

    // Check dataset directory
    if (!fs::exists(datasetDir)) {
        std::cerr << "Dataset directory not found: " << datasetDir << "\n";
        return 1;
    }

    // Load .txt dataset files
    std::vector<fs::directory_entry> datasetFiles;
    for (const auto& entry : fs::directory_iterator(datasetDir)) {
        if (entry.path().extension() == ".txt")
            datasetFiles.push_back(entry);
    }

    // If directory empty
    if (datasetFiles.empty()) {
        std::cerr << "No dataset files found in " << datasetDir << "\n";
        return 1;
    }

    // Let user pick dataset
    std::cout << "\nAvailable Datasets:\n";
    for (size_t i = 0; i < datasetFiles.size(); ++i) {
        std::cout << i + 1 << " - " << datasetFiles[i].path().filename().string() << "\n";
    }

    int datasetChoice = readChoice(1, datasetFiles.size());
    std::string selectedFile = datasetFiles[datasetChoice - 1].path().string();
    std::string datasetName = datasetFiles[datasetChoice - 1].path().filename().string();

    // Load dataset
    std::vector<int> data;
    try {
        data = DatasetReader::loadDataset(selectedFile);
    }
    catch (const std::exception& e) {
        std::cerr << "Failed to load dataset: " << e.what() << "\n";
        return 1;
    }

    // Let user choose algorithm
    std::cout << "\nChoose sorting algorithm:\n";
    std::cout << "1 - Merge Sort\n";
    std::cout << "2 - Quick Sort\n";
    std::cout << "3 - Heap Sort\n";

    int algoChoice = readChoice(1, 3);

    // Create benchmark runner
    BenchmarkRunner runner((logDir / "benchmark_log.csv").string());

    // Run selected algorithm
    switch (algoChoice) {
    case 1:
        runner.runBenchmark("MergeSort", datasetName, data, [](std::vector<int>& d) { MergeSort::sort(d); });
        break;
    case 2:
        runner.runBenchmark("QuickSort", datasetName, data, [](std::vector<int>& d) { QuickSort::sort(d); });
        break;
    case 3:
        runner.runBenchmark("HeapSort", datasetName, data, [](std::vector<int>& d) { HeapSort::sort(d); });
        break;
    }

    std::cout << "\nBenchmark complete. Check logs in: " << logDir << "\n";
    return 0;
}