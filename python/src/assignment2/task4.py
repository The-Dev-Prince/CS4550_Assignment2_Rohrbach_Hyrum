output_file = open("results/python/task1.txt", "w")


def log(*args, **kwargs):
    print(*args, **kwargs)  # Print to terminal
    print(*args, **kwargs, file=output_file)  # Write to file




output_file.close()