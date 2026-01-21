class HeapSort:
    name = "HeapSort"

    def sort(self, data):
        n = len(data)

        # Start from the last non-leaf node and heapify each one
        for i in range(n // 2 - 1, -1, -1):
            self._heapify(data, n, i)

        # Extract elements from heap one by one and swap root (max element) to the end and reduce heap size
        for i in range(n - 1, 0, -1):
            data[0], data[i] = data[i], data[0]  # (std::swap equivalent)
            self._heapify(data, i, 0)  # Re-heapify the reduced heap

    def _heapify(self, arr, n, i):
        # Heapify subtree rooted at index i
        largest = i # Assume current node is largest
        left = 2 * i + 1 # Left child index
        right = 2 * i + 2 # Right child index

        # If left child exists and is greater than current largest
        if left < n and arr[left] > arr[largest]:
            largest = left

        # If right child exists and is greater than current largest
        if right < n and arr[right] > arr[largest]:
            largest = right

        # If root is not largest, swap with largest and heapify affected subtree
        if largest != i:
            arr[i], arr[largest] = arr[largest], arr[i] # Pythonic tuple swap
            self._heapify(arr, n, largest) # Recurse to maintain heap