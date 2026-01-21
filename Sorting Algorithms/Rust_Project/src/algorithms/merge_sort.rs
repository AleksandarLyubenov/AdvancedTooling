pub struct MergeSort;

impl MergeSort {
    pub fn sort(&self, data: &mut [i32]) {
        let len = data.len();

        // Base case (already sorted if 0 or 1 element)
        if len <= 1 {
            return;
        }

        // Divide the array into two halves
        let mid = len / 2;

        // Create owned vectors for the left and right halves (Vec<i32>)
        // This is necessary because Rust slices are borrowed, and we need mutable access to each half during recursion
        let mut left = data[..mid].to_vec(); // Copy left half
        let mut right = data[mid..].to_vec(); // Copy right half

        // Recursively sort both halves
        self.sort(&mut left);
        self.sort(&mut right);

        // Merge sorted halves back into original slice
        merge(data, &left, &right);
    }
}

/// Merges two sorted slices (left and right) into output
fn merge(output: &mut [i32], left: &[i32], right: &[i32]) {
    let mut i = 0; // Index for left
    let mut j = 0; // Index for right
    let mut k = 0; // Index for output

    // Compare elements from both sides and insert the smaller one
    while i < left.len() && j < right.len() {
        if left[i] <= right[j] {
            output[k] = left[i];
            i += 1;
        } else {
            output[k] = right[j];
            j += 1;
        }
        k += 1;
    }

    // Copy any remaining elements from left
    while i < left.len() {
        output[k] = left[i];
        i += 1;
        k += 1;
    }

    // Copy any remaining elements from right
    while j < right.len() {
        output[k] = right[j];
        j += 1;
        k += 1;
    }
}
