x = 5
a = lambda y : x+y
print(a(5))         #print 10
x = 3
print(a(5))         #print 8

x = 3
sub = lambda x: lambda y: x-y
sub3 = sub(x)
print(sub3(5))      #print -2
x = 5               #closure is created with x = 3, changing x here is no use
print(sub3(5))      #print -2