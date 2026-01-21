#include "DatasetReader.hpp"
#include <fstream>
#include <sstream>
#include <stdexcept>

// Load a dataset from a text file into a vector of integers
std::vector<int> DatasetReader::loadDataset(const std::string& filePath) {
    std::ifstream file(filePath);
    if (!file) throw std::runtime_error("Failed to open file: " + filePath); // Check

    std::vector<int> data;
    std::string line;

    // Read file line by line
    while (std::getline(file, line)) {
        std::istringstream ss(line);
        int num;
        // Read integers from the line and add to data
        while (ss >> num) {
            data.push_back(num);
        }
    }

    return data;
}