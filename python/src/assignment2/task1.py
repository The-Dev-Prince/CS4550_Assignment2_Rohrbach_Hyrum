output_file = open("results/python/task1.txt", "w")


def log(*args, **kwargs):
    print(*args, **kwargs)  # Print to terminal
    print(*args, **kwargs, file=output_file)  # Write to file


def fnA():
    log("fnA called")
    return False


def fnB():
    log("fnB called")
    return True


log("result1 = fnA() and fnB()")
result1 = fnA() and fnB()
log("Result of fnA() and fnB():", result1)

log("result2 = fnB() or fnA()")
result2 = fnB() or fnA()
log("Result of fnB() or fnA():", result2)

output_file.close()