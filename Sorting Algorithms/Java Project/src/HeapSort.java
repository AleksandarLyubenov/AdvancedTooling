public class HeapSort implements ISorter {

    public String getName() {
        return "HeapSort";
    }

    // Public method to perform the heap sort
    public void sort(int[] array) {
        int n = array.length;

        // Build a max heap (heapify the array bottom-up), starting from the last non-leaf node and heapify each node
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(array, n, i);
        }

        // Move the current root (maximum) to the end, then reduce the heap size
        for (int i = n - 1; i >= 0; i--) {
            // Swap root with the last element
            int temp = array[0];
            array[0] = array[i];
            array[i] = temp;

            // Heapify the reduced heap
            heapify(array, i, 0);
        }
    }

    // Maintains the max-heap property for the subtree rooted at index i
    private void heapify(int[] array, int n, int i) {
        int largest = i; // Assume root is the largest
        int left = 2 * i + 1; // Left child index
        int right = 2 * i + 2; // Right child index

        // Check if left child is larger than root
        if (left < n && array[left] > array[largest])
            largest = left;

        // Check if right child is larger than current largest
        if (right < n && array[right] > array[largest])
            largest = right;

        // If largest is not root, swap and continue heapifying
        if (largest != i) {
            int swap = array[i];
            array[i] = array[largest];
            array[largest] = swap;

            // Recursively heapify the affected subtree
            heapify(array, n, largest);
        }
    }
}
