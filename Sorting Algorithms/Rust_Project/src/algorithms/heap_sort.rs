pub struct HeapSort;

impl HeapSort {
    pub fn sort(&self, data: &mut [i32]) {
        let n = data.len();

        // Starting from the last non-leaf node and call heapify on each, reversing ensures bottom-up construction
        for i in (0..n / 2).rev() {
            heapify(data, n, i);
        }

        // Extract elements from heap one by one, place current root at the end, reduce heap size, and restore heap property
        for i in (1..n).rev() {
            data.swap(0, i); // Move max element (root) to end
            heapify(data, i, 0); // Heapify the reduced heap
        }
    }
}

/// arr is the slice to operate on, n is heap size, i is current node index
fn heapify(arr: &mut [i32], n: usize, i: usize) {
    let mut largest = i; // Assume current node is largest
    let l = 2 * i + 1; // Index of left child
    let r = 2 * i + 2; // Index of right child

    // If left child exists and is greater than root
    if l < n && arr[l] > arr[largest] {
        largest = l;
    }

    // If right child exists and is greater than current largest
    if r < n && arr[r] > arr[largest] {
        largest = r;
    }

    // If largest is not the root, swap and recursively heapify affected subtree
    if largest != i {
        arr.swap(i, largest);
        heapify(arr, n, largest); // Recursively fix the affected branch
    }
}
