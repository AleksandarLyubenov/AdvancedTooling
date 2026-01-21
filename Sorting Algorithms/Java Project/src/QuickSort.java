public class QuickSort implements ISorter {
    public String getName() {
        return "QuickSort";
    }

    // Public method to sort the full array
    public void sort(int[] array) {
        // Call the recursive quickSort method with the full range
        quickSort(array, 0, array.length - 1);
    }

    // Recursive quick sort function
    private void quickSort(int[] array, int low, int high) {
        if (low < high) {
            // Partition the array and get pivot index
            int pi = partition(array, low, high);

            quickSort(array, low, pi - 1); // Left side
            quickSort(array, pi + 1, high); // Right side
        }
    }

    // Places pivot in the correct position in sorted array, all elements less than pivot to the left, greater to the right
    private int partition(int[] array, int low, int high) {
        int pivot = array[high]; // Choose the last element as pivot

        int i = low - 1; // Index of smaller element (where the next smaller value will be placed)
        for (int j = low; j < high; j++) {
            // If current element is less than or equal to pivot
            if (array[j] <= pivot) {
                i++; // Move the smaller element index up
                swap(array, i, j); // Swap current element to its correct position
            }
        }

        // Swap pivot element to its correct sorted location
        swap(array, i + 1, high);

        return i + 1; // Return pivot index
    }

    // Swaps two elements in the array
    private void swap(int[] array, int i, int j) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
}
