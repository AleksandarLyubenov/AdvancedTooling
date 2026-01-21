pub struct SpanMergeSort;

impl SpanMergeSort {
    pub fn sort(&self, data: &mut [i32]) {
        merge_sort(data);
    }
}

fn merge_sort(arr: &mut [i32]) {
    let len = arr.len();
    if len <= 1 { return; }

    let mid = len / 2;
    merge_sort(&mut arr[..mid]);
    merge_sort(&mut arr[mid..]);

    let mut merged = arr.to_vec();
    merge(&arr[..mid], &arr[mid..], &mut merged[..]);

    arr.copy_from_slice(&merged);
}

fn merge(left: &[i32], right: &[i32], output: &mut [i32]) {
    let mut i = 0; let mut j = 0; let mut k = 0;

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

    while i < left.len() {
        output[k] = left[i];
        i += 1; k += 1;
    }

    while j < right.len() {
        output[k] = right[j];
        j += 1; k += 1;
    }
}
