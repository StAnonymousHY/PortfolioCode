class Square:
    # Python不支持多个constructor method
    def __init__(self, size):
        self.size = size
    
    def area(self):
        s = self.size
        return s*s
    
    def print(self):
        return "The area of the Square is " + str(self.area())

s = Square(4)
print(s.area())
print(s.print())