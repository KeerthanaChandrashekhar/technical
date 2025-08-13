class Example:
    def __init__(self):
        pass
    def classes (self, a, b):
        if a > b:
            return "Class A is greater"
        elif a < b:
            return "Class B is greater"
        else:
            return "Both classes are equal"

a = int(input("enter the values of a :"))
b = int(input("enter the values of b :"))
example = Example()
print(example.classes(a, b))
