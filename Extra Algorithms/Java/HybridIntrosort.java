import java.util.Arrays;

public class HybridIntrosort implements ISorter {
    public String getName() {
        return "HybridIntrosort";

    }

    public void sort(int[] data) {
        Arrays.sort(data); // Built-in hybrid introsort (dual-pivot quicksort for primitives)
    }
}
