import java.util.concurrent.*;

public class ParallelBubbleSort implements ISorter {
    public String getName() {
        return "ParallelBubbleSort";
    }

    public void sort(int[] array) {
        int n = array.length;
        boolean swapped = true;
        ForkJoinPool pool = new ForkJoinPool();

        while (swapped) {
            swapped = false;

            swapped |= pool.invoke(new BubblePhaseTask(array, 1));
            swapped |= pool.invoke(new BubblePhaseTask(array, 0));
        }

        pool.shutdown();
    }

    static class BubblePhaseTask extends RecursiveTask<Boolean> {
        private final int[] array;
        private final int phase;

        public BubblePhaseTask(int[] array, int phase) {
            this.array = array;
            this.phase = phase;
        }

        @Override
        protected Boolean compute() {
            boolean localSwapped = false;
            for (int i = phase; i < array.length - 1; i += 2) {
                if (array[i] > array[i + 1]) {
                    int temp = array[i];
                    array[i] = array[i + 1];
                    array[i + 1] = temp;
                    localSwapped = true;
                }
            }
            return localSwapped;
        }
    }
}
