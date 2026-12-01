output_file = open("results/python/task4.txt", "w")


def log(*args, **kwargs):
    print(*args, **kwargs)  # Print to terminal
    print(*args, **kwargs, file=output_file)  # Write to file


def outerFunction():
    y = 100
    def innerFunction():
        nonlocal y 
        y += 1
        log(y)
    return innerFunction

savedFunction = outerFunction()
savedFunction()
savedFunction()


output_file.close()