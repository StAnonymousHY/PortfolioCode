from functools import reduce

def del_dup(lst):
    return reduce(lambda a, b: a+[b] if b not in a else a, lst,[])

def is_same(lst1, lst2):
    return list(map(lambda x: x[0] == x[1], zip(lst1, lst2)))
    #return reduce(lambda a, b: a and b, list(map(lambda x: x[0] == x[1], zip(lst1, lst2))),True)

def my_filter(f, lst):
    return reduce(lambda a, b: a+[b] if f(b) else a, lst, [])

