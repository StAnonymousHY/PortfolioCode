print("high order function: ")
def high_order_func(lst, f):
    arr = []
    for x in lst:
        arr.append(f(x))
    
    return arr
def add_one(x):
    return x+1
def multiply_two(x):
    return x*2
def minus_three(x):
    return x-3
print(high_order_func([1,2,3,4,5], add_one))
print(high_order_func([1,2,3,4,5], multiply_two))
print(high_order_func([1,2,3,4,5], minus_three))

print("\nlambda expression as high order function: ")
add_one_lambda = lambda x:x+1   #giving the value of lambda expression as a function to a variable
print(high_order_func([1,2,3,4,5], add_one))
print(high_order_func([1,2,3,4,5], add_one_lambda))
print(high_order_func([1,2,3,4,5], lambda x : x+1))

print("\nlambda expressions advanced: ")
print((lambda x, y: x+y)(2,3))
#basic mechanics for functions with 2 or more parameters
add = lambda x: lambda y: x+y
partial = add(3)    #partial is pointing to something like (lambda y : x+y)(x:3)
print(partial(2))
print(add(3)(2))
#A closure is a record storing a function together with an environment
#an environment is a mapping associating each free variable of the function with the value or reference to which the name is bound
#A function that takes in no parameter basically works like f(None) and returns something else
#so at the end of the day we are still passing something in, which is the None keyword

print("\nreturning functions:")
def f(x):
    return x+1
def g(x):
    return x*2
def h(x):
    if(x%2 == 0):
        return f(x)
    else:
        return g(x) 
print(h(3))
print(h(4))

print("\nexamples of using the hof: ")
def concat(lst):
    result = ""
    for x in lst:
        result+=x
    return result
def sum_up(lst):
    result = 0
    for x in lst:
        result+=x
    return result
def prod(lst):
    result = 1
    for x in lst:
        result*=x
    return result
def common(lst, init, f):
    result = init
    for x in lst:
        result = f(result, x)
    return result
#using common to acheive concat
print(common(["1","2","3","4"], "", lambda x, y: x+y))
#using common to acheive sum_up
print(common([1,2,3,4], 0, lambda x, y: x+y))
#using common to acheive prod
print(common([1,2,3,4], 1, lambda x, y: x*y))