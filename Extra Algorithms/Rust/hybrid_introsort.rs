pub struct HybridIntrosort;

impl HybridIntrosort {
    pub fn sort(&self, data: &mut [i32]) {
        data.sort();  // Rust’s built-in introsort
    }
}
