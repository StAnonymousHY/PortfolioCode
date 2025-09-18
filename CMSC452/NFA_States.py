import math

input = int(input())
x = math.ceil((math.sqrt(input)))
y = x+1
LargestCannotBeRepresented = x*y-x-y
c = input-LargestCannotBeRepresented

while c <= 0:
    x-=1
    LargestCannotBeRepresented = x*y-x-y
    c = input-LargestCannotBeRepresented
    

def isPrime(n):
    for i in range(2,int(math.sqrt(n))+1):
        if n%i==0:
            return False
        
    return True

product = 1
PrimeArr = []

for i in range(2, int(math.sqrt(input))+1):
    if isPrime(i):
        product*=i
        PrimeArr.append(i)
    if product>= input: 
        break

print(x,y,c, len(PrimeArr), end = " ")

sum = 0

for i in PrimeArr:
    print(i, end = " ")
    sum+=i

print(max(x,y)+c+sum)


