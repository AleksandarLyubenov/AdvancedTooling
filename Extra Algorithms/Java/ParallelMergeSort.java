import java.util.concurrent.*;

public class ParallelMergeSort implements ISorter {
    public String getName() {
        return "ParallelMergeSort";
    }

    public void sort(int[] array) {
        ForkJoinPool.commonPool().invoke(new MergeSortTask(array));
    }

    static class MergeSortTask extends RecursiveAction {
        private static final int THRESHOLD = 100_000;
        private final int[] array;

        public MergeSortTask(int[] array) {
            this.array = array;
        }

        @Override
        protected void compute() {
            if (array.length <= 1)
                return;

            if (array.length < THRESHOLD) {
                serialMergeSort(array);
                return;
            }

            int mid = array.length / 2;
            int[] left = new int[mid];
            int[] right = new int[array.length - mid];
            System.arraycopy(array, 0, left, 0, mid);
            System.arraycopy(array, mid, right, 0, array.length - mid);

            invokeAll(new MergeSortTask(left), new MergeSortTask(right));
            merge(array, left, right);
        }

        private void serialMergeSort(int[] array) {
            if (array.length <= 1)
                return;

            int mid = array.length / 2;
            int[] left = new int[mid];
            int[] right = new int[array.length - mid];
            System.arraycopy(array, 0, left, 0, mid);
            System.arraycopy(array, mid, right, 0, array.length - mid);

            serialMergeSort(left);
            serialMergeSort(right);
            merge(array, left, right);
        }

        private void merge(int[] array, int[] left, int[] right) {
            int i = 0, j = 0, k = 0;

            while (i < left.length && j < right.length) {
                if (left[i] <= right[j])
                    array[k++] = left[i++];
                else
                    array[k++] = right[j++];
            }

            while (i < left.length)
                array[k++] = left[i++];

            while (j < right.length)
                array[k++] = right[j++];
        }
    }
}
