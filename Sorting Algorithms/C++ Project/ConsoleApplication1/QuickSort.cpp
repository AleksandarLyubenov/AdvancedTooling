#include "QuickSort.hpp"

// Partition function for quicksort
int partition(std::vector<int>& arr, int low, int high) {
    int pivot = arr[high]; // Pivot element
    int i = (low - 1); // Index of smaller element

    for (int j = low; j < high; j++) {
        if (arr[j] <= pivot) {
            std::swap(arr[++i], arr[j]);
        }
    }

    std::swap(arr[i + 1], arr[high]); // Place pivot in the correct position
    return i + 1;
}

// Recursive quicksort
void quickSort(std::vector<int>& arr, int low, int high) {
    if (low < high) {
        int pi = partition(arr, low, high); // Partition index
        quickSort(arr, low, pi - 1); // Sort left
        quickSort(arr, pi + 1, high); // Sort right
    }
}

// Entry point
void QuickSort::sort(std::vector<int>& data) {
    quickSort(data, 0, static_cast<int>(data.size()) - 1);
}