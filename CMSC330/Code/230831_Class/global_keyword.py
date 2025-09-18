def f():
    global a
    a = 5
    # global a = 5 is not a valid statement
    

f()
print(a)

a = a + 3
print(a)

a = a - 2.5
print(a)

a = "hello"
print(type(a))
print(a.upper())
print(a.islower())