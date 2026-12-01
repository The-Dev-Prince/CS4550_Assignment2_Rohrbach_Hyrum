import traceback

with open("results/python/task4_invalid.txt", "w") as output_file:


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
    
    try:
        log(y)
    except NameError:
        log(traceback.format_exc())
        raise

