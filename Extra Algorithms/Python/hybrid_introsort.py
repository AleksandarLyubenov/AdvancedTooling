class HybridIntrosort:
    name = "HybridIntrosort"

    def sort(self, data):
        data.sort()  # Uses Python’s built-in Timsort (introspective stable hybrid)
