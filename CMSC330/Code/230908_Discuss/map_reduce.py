from functools import reduce

lst = [1,2,3,4,5]

print(reduce(lambda a, b:a+b, lst, 0))

print(reduce(lambda a, b: a or (b==4), lst, False))

print(reduce(lambda a, b: a or (b==10), lst, False))

print(list(map(lambda x : x*2, lst)))

print(list(map(lambda x : x*3, lst)))