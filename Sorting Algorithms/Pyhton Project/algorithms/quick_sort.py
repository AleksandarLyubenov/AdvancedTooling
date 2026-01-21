class QuickSort:
    name = "QuickSort"

    def sort(self, array):
        # This is a wrapper function that starts the recursion
        self._quick_sort(array, 0, len(array) - 1)

    def _quick_sort(self, arr, low, high):
        if low < high:
            # Partition the array and get the pivot index
            pi = self._partition(arr, low, high)

            # Recursively apply to subarrays
            self._quick_sort(arr, low, pi - 1) # Left partition
            self._quick_sort(arr, pi + 1, high) # Right partition

    def _partition(self, arr, low, high):
        pivot = arr[high] # Choose pivot

        i = low - 1  # Index of smaller element (pivot's correct position tracker)
        for j in range(low, high):
            if arr[j] <= pivot:
                i += 1
                # Swap arr[i] and arr[j]
                arr[i], arr[j] = arr[j], arr[i]

        # Final swap to put pivot in correct sorted position
        arr[i + 1], arr[high] = arr[high], arr[i + 1]

        return i + 1  # Return partition index
