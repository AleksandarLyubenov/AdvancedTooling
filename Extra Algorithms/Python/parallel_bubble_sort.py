import multiprocessing

class ParallelBubbleSort:
    name = "ParallelBubbleSort"

    def sort(self, array):
        n = len(array)
        swapped = True

        pool = multiprocessing.Pool()

        while swapped:
            swapped = False

            # Odd phase
            indices = [(i, array) for i in range(1, n - 1, 2)]
            results = pool.map(self._compare_and_swap, indices)
            if any(results):
                swapped = True

            # Even phase
            indices = [(i, array) for i in range(0, n - 1, 2)]
            results = pool.map(self._compare_and_swap, indices)
            if any(results):
                swapped = True

        pool.close()
        pool.join()

    @staticmethod
    def _compare_and_swap(args):
        i, array = args
        if array[i] > array[i + 1]:
            array[i], array[i + 1] = array[i + 1], array[i]
            return True
        return False
