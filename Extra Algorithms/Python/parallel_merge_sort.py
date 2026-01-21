import multiprocessing

class ParallelMergeSort:
    name = "ParallelMergeSort"
    THRESHOLD = 100_000

    def sort(self, array):
        self._merge_sort(array)

    def _merge_sort(self, array):
        if len(array) <= 1:
            return array

        mid = len(array) // 2
        if len(array) < self.THRESHOLD:
            left = self._merge_sort(array[:mid])
            right = self._merge_sort(array[mid:])
        else:
            with multiprocessing.Pool(2) as pool:
                left, right = pool.map(self._merge_sort, [array[:mid], array[mid:]])

        return self._merge(left, right, array)

    def _merge(self, left, right, array):
        i = j = k = 0

        while i < len(left) and j < len(right):
            if left[i] <= right[j]:
                array[k] = left[i]
                i += 1
            else:
                array[k] = right[j]
                j += 1
            k += 1

        while i < len(left):
            array[k] = left[i]
            i += 1
            k += 1

        while j < len(right):
            array[k] = right[j]
            j += 1
            k += 1

        return array
