# Reads a dataset file and returns a list of integers
def load_dataset(file_path):
    data = []
    with open(file_path, 'r') as f:
        for line in f:
            # Skip comments or empty lines
            if line.startswith('#') or not line.strip():
                continue
            data.append(int(line.strip()))
    return data
