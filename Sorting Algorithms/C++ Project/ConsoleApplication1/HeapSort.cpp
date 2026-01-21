#include "HeapSort.hpp"

// Heapify subtree at index i for a heap of size n
void heapify(std::vector<int>& arr, int n, int i) {
    int largest = i; // Initialize largest as root
    int l = 2 * i + 1; // Left child
    int r = 2 * i + 2; // Right child

    // Compare left child
    if (l < n && arr[l] > arr[largest])
        largest = l;

    // Compare right child
    if (r < n && arr[r] > arr[largest])
        largest = r;

    // Swap and continue heapifying if root isn't largest
    if (largest != i) {
        std::swap(arr[i], arr[largest]);
        heapify(arr, n, largest);
    }
}

// Main sort function
void HeapSort::sort(std::vector<int>& arr) {
    int n = static_cast<int>(arr.size());

    // Build heap
    for (int i = n / 2 - 1; i >= 0; i--)
        heapify(arr, n, i);

    // One by one extract elements from heap
    for (int i = n - 1; i >= 0; i--) {
        std::swap(arr[0], arr[i]); // Move current root to end
        heapify(arr, i, 0); // Heapify reduced heap
    }
}
