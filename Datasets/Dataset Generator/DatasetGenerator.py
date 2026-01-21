import random
import os
import datetime

def generate_dataset(size, max_value):
    base_folder = "../"
    os.makedirs(base_folder, exist_ok=True)

    filename = f"dataset_{size}.txt"
    full_path = os.path.join(base_folder, filename)

    random.seed(42)
    numbers = [random.randint(0, max_value) for _ in range(size)]

    with open(full_path, 'w') as f:
        # Write header metadata
        f.write(f"# Dataset generated: {datetime.datetime.now().strftime('%Y-%m-%d %H:%M:%S')}\n")
        f.write(f"# Size: {size}\n")
        f.write(f"# Max Value: {max_value}\n")
        f.write(f"# Seed: 42\n")
        f.write("# Data:\n")
        for num in numbers:
            f.write(f"{num}\n")

    print("="*60)
    print("Dataset generated successfully!")
    print(f"File: {full_path}")
    print(f"Size: {size} numbers")
    print(f"Max value: {max_value}")
    print("="*60)

def main():
    try:
        size = int(input("Enter how many numbers to generate: "))
        max_value = int(input("Enter maximum value for numbers: "))
    except ValueError:
        print("Invalid input. Please enter integers.")
        return

    generate_dataset(size, max_value)

if __name__ == "__main__":
    main()
