class MergeSort:
    name = "MergeSort"

    def sort(self, array):
        # Best case would be a list with 0 or 1 elements is already sorted
        if len(array) > 1:
            # Find the midpoint
            mid = len(array) // 2

            # Slicing creates copies of the subarrays (unlike C++, where it uses index ranges with merge())
            left = array[:mid]
            right = array[mid:]

            # Recursively sort both halves
            self.sort(left)
            self.sort(right)

            # Merge the sorted halves back into `array`
            i = j = k = 0

            # Compare elements of left and right, insert the smaller one
            while i < len(left) and j < len(right):
                if left[i] <= right[j]:
                    array[k] = left[i]
                    i += 1
                else:
                    array[k] = right[j]
                    j += 1
                k += 1

            # Copy remaining elements from left (if any)
            while i < len(left):
                array[k] = left[i]
                i += 1
                k += 1

            # Copy remaining elements from right (if any)
            while j < len(right):
                array[k] = right[j]
                j += 1
                k += 1
