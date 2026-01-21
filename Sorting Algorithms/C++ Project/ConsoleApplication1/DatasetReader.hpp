#ifndef DATASETREADER_HPP
#define DATASETREADER_HPP

#include <string>
#include <vector>

class DatasetReader {
public:
    // Reads a file and returns vector of integers
    static std::vector<int> loadDataset(const std::string& filePath);
};

#endif
