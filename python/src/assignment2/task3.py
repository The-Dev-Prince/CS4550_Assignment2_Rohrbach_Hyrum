output_file = open("results/python/task1.txt", "w")


def log(*args, **kwargs):
    print(*args, **kwargs)  # Print to terminal
    print(*args, **kwargs, file=output_file)  # Write to file


class Box:
    def __init__(self, value):
        self.value = value


def modifyValues(paramA, paramObj):
    paramA = 99
    paramObj.value = 99
    paramObj = Box(500)
    log(
        f"Inside function: paramA = {paramA}, paramObj.value = {paramObj.value}"
        f" (id={id(paramObj)})"
    )

a = 10
obj = Box(10)
original_id = id(obj)

log(f"Before call:     a = {a}, obj.value = {obj.value} (id={id(obj)})")

modifyValues(a, obj)

log(f"After call:      a = {a}, obj.value = {obj.value} (id={id(obj)})")
log(f"Same object?     {id(obj) == original_id}")

output_file.close()