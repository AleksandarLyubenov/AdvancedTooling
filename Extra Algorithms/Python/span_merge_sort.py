class SpanMergeSort:
    name = "SpanMergeSort"

    def sort(self, data):
        self._merge_sort(data, 0, len(data) - 1)

    def _merge_sort(self, arr, left, right):
        if left >= right:
            return

        mid = (left + right) // 2
        self._merge_sort(arr, left, mid)
        self._merge_sort(arr, mid + 1, right)
        self._merge(arr, left, mid, right)

    def _merge(self, arr, left, mid, right):
        left_copy = arr[left:mid+1]
        right_copy = arr[mid+1:right+1]

        i = j = 0
        k = left

        while i < len(left_copy) and j < len(right_copy):
            if left_copy[i] <= right_copy[j]:
                arr[k] = left_copy[i]
                i += 1
            else:
                arr[k] = right_copy[j]
                j += 1
            k += 1

        while i < len(left_copy):
            arr[k] = left_copy[i]
            i += 1
            k += 1

        while j < len(right_copy):
            arr[k] = right_copy[j]
            j += 1
            k += 1
