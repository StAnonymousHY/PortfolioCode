rect_cnt = 0

class Rectangle:
    cnt = 0
    def __init__(self, width, height) -> None:
        global rect_cnt                     #global variable used as static variable
        rect_cnt = rect_cnt + 1             #global variable used as static variable
        self.width = width
        self.height = height
        Rectangle.cnt = Rectangle.cnt +1    #static variable of python, has to call Rectangle.cnt to use it 
        
    def get_area(self) -> int:
        return self.width * self.height
    
    def get_num_rectangles_using_global() -> int:
        return rect_cnt
    
    def get_num_rectangles_using_var_in_class() -> int:
        return Rectangle.cnt
    
rec1 = Rectangle(5, 5)
rec2 = Rectangle(2, 3)

print(Rectangle.get_num_rectangles_using_global())  # prints 2
print("Area of rect1:", rec1.get_area())

rec3 = Rectangle(4, 1)
rec4 = Rectangle(3, 3)

print(Rectangle.get_num_rectangles_using_var_in_class())  # prints 4