public class SpanMergeSort implements ISorter {
    public String getName() {
        return "SpanMergeSort";
    }

    public void sort(int[] data) {
        mergeSort(data, 0, data.length - 1);
    }

    private void mergeSort(int[] array, int left, int right) {
        if (left >= right)
            return;

        int mid = (left + right) / 2;
        mergeSort(array, left, mid);
        mergeSort(array, mid + 1, right);
        merge(array, left, mid, right);
    }

    private void merge(int[] array, int left, int mid, int right) {
        int[] leftArray = new int[mid - left + 1];
        int[] rightArray = new int[right - mid];

        for (int i = 0; i < leftArray.length; i++)
            leftArray[i] = array[left + i];
        for (int i = 0; i < rightArray.length; i++)
            rightArray[i] = array[mid + 1 + i];

        int i = 0, j = 0, k = left;

        while (i < leftArray.length && j < rightArray.length) {
            if (leftArray[i] <= rightArray[j])
                array[k++] = leftArray[i++];
            else
                array[k++] = rightArray[j++];
        }

        while (i < leftArray.length)
            array[k++] = leftArray[i++];
        while (j < rightArray.length)
            array[k++] = rightArray[j++];
    }
}
