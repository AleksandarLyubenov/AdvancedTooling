public class MergeSort implements ISorter {
    public String getName() {
        return "MergeSort";
    }

    public void sort(int[] array) {
        mergeSort(array);
    }

    // Recursive merge sort logic
    private void mergeSort(int[] array) {
        if (array.length <= 1)
            return; // Base case: already sorted or empty

        // Find the midpoint and split the array
        int mid = array.length / 2;

        // Create two subarrays for left and right halves
        int[] left = new int[mid];
        int[] right = new int[array.length - mid];

        // Copy data into left and right arrays
        System.arraycopy(array, 0, left, 0, mid); // More efficient
        System.arraycopy(array, mid, right, 0, array.length - mid);

        // Recursively sort both halves
        mergeSort(left);
        mergeSort(right);

        // Merge the sorted halves into the original array
        merge(array, left, right);
    }

    // Merge function to combine two sorted arrays into one sorted array
    private void merge(int[] array, int[] left, int[] right) {
        int i = 0, j = 0, k = 0;

        // Merge elements in sorted order
        while (i < left.length && j < right.length) {
            if (left[i] <= right[j])
                array[k++] = left[i++];
            else
                array[k++] = right[j++];
        }

        // Copy remaining elements of left (if any)
        while (i < left.length)
            array[k++] = left[i++];

        // Copy remaining elements of right (if any)
        while (j < right.length)
            array[k++] = right[j++];
    }
}
