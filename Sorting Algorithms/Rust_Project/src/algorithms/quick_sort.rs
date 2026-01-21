pub struct QuickSort;

impl QuickSort {
    pub fn sort(&self, data: &mut [i32]) {
        self.quick_sort(data); // Delegate to recursive internal method
    }

    /// Internal recursive quicksort function operating on a mutable slice
    fn quick_sort(&self, arr: &mut [i32]) {
        // Base case: empty or single-element slice is already sorted
        if arr.len() <= 1 {
            return;
        }

        // Choose pivot as the middle element
        let pivot = arr[arr.len() / 2];

        // Initialize two pointers
        let (mut left, mut right) = (0, arr.len() - 1);

        // Partition loop
        while left <= right {
            // Move left pointer forward past values smaller than pivot
            while arr[left] < pivot {
                left += 1;
            }

            // Move right pointer backward past values greater than pivot
            // .saturating_sub(1) prevents underflow (Rust safety)
            while arr[right] > pivot {
                right = right.saturating_sub(1);
            }

            // If the two pointers haven't crossed yet, swap and adjust
            if left <= right {
                arr.swap(left, right);
                left += 1;

                // Avoid underflow on unsigned index
                if right > 0 {
                    right -= 1;
                }
            }
        }

        // The slice up to right (inclusive) and from left onward
        if right > 0 {
            self.quick_sort(&mut arr[0..=right]);
        }
        self.quick_sort(&mut arr[left..]);
    }
}
