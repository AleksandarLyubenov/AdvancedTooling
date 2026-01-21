import os
from dataset_reader import load_dataset
from benchmark_runner import BenchmarkRunner
from benchmark_logger import BenchmarkLogger
from algorithms.quick_sort import QuickSort
from algorithms.merge_sort import MergeSort
from algorithms.heap_sort import HeapSort

# Get current working directory to build relative paths
working_dir = os.getcwd()

dataset_relative = os.path.normpath(os.path.join(working_dir, "../../Datasets"))
log_relative = os.path.normpath(os.path.join(working_dir, "../../Logs/Python Logs"))

# Maps user input to sorting class instances
ALGORITHMS = {
    1: QuickSort(),
    2: MergeSort(),
    3: HeapSort()
}

def main():
    os.makedirs(log_relative, exist_ok=True)  # Ensure logs directory exists

    # Load the names of the available datasets
    datasets = [f for f in os.listdir(dataset_relative) if f.endswith(".txt")]

    if not datasets:
        print("No datasets found.")
        return

    # Display dataset selection
    print("\nAvailable datasets:")
    for i, dataset in enumerate(datasets, 1):
        print(f"{i} - {dataset}")

    # User selection dataset
    dataset_choice = int(input("\nSelect dataset by number: "))
    if dataset_choice < 1 or dataset_choice > len(datasets):
        print("Invalid dataset selection.")
        return

    selected_dataset = datasets[dataset_choice - 1]
    dataset_path = os.path.join(dataset_relative, selected_dataset)

    # Display selection
    print("\nWhich algorithm do you wish to use:")
    print("1 - Quick Sort")
    print("2 - Merge Sort")
    print("3 - Heap Sort")

    # User selection
    algo_choice = int(input("\nSelect algorithm by number: "))
    sorter = ALGORITHMS.get(algo_choice)

    if not sorter:
        print("Invalid algorithm selection.")
        return

    # Load dataset into memory
    print("\nLoading dataset...")
    data = load_dataset(dataset_path)
    print(f"Loaded {len(data)} values.")

    # Confirm prompt
    confirm = input("\nDo you wish to run the sorting? (Y/N): ").strip().upper()
    if confirm != 'Y':
        print("Operation cancelled.")
        return

    logger = BenchmarkLogger(log_relative) # Logger setup
    BenchmarkRunner.run(sorter, data, dataset_path, logger) # Run benchmark

if __name__ == "__main__":
    main()