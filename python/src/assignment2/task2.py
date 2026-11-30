output_file = open("results/python/task2.txt", "w")


def log(*args, **kwargs):
    print(*args, **kwargs)  # Print to terminal
    print(*args, **kwargs, file=output_file)  # Write to file


# p1

x = 5

def readX():
    return x

def incrementAndReturnX():
    global x
    x += 10
    return x

left = readX()
right = incrementAndReturnX()
total = left + right
log("Left:", left, "Right:", right, "Total:", total, "x:", x)

# p2
x =5

total = readX() + incrementAndReturnX()
log("Total:", total, "x:", x)


output_file.close()