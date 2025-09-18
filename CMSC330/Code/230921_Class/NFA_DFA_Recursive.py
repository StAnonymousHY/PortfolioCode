class Tree:
    def __init__(self, value, left=None, right=None) -> None:
        self.value = value
        self.left = left
        self.right = right
    
    def __str__(self) -> str:
        if self == None:
            return ""
        #base case
        if self.left == None and self.right == None:
            return str(self.value)
        left = ""
        right = ""
        if self.left != None:
            left = str(self.left)
        if self.right != None:
            right = str(self.right)
        result = " ".join([left, str(self.value), right])
        result = result.strip()
        return result
    
    def tree_map(func, tree):
        if func == None or tree == None: 
            return tree
        if tree.left == tree.right == None:
            return Tree(func(tree.value))
        left = None
        right = None
        if tree.left != None:
            left = Tree.tree_map(func,tree.left)
        if tree.right != None:
            right = Tree.tree_map(func,tree.right)
        return Tree(func(tree.value), left, right)
    
    def tree_reduce(func, tree, initial):
        if tree == None or func == None:
            return initial
        if tree.left == tree.right == None:
            return func(tree.value, initial, initial)
        left = initial
        right = initial
        if tree.left != None:
            left = Tree.tree_reduce(func, tree.left, initial)
        if tree.right != None:
            right = Tree.tree_reduce(func, tree.right, initial)
        return func(tree.value, left, right)
    
    def better_tree_reduce(func, tree, initial):
        if tree == None or func == None:
            return initial
        return func(tree.value, 
                    Tree.better_tree_reduce(func, tree.left, initial), 
                    Tree.better_tree_reduce(func, tree.right, initial))
        
            
        
    
t1 = Tree(1)
t2 = Tree(2, t1, t1)
t3 = Tree(3, t2)
t4 = Tree(4, None, t3)
t5 = Tree(5, t2, t3)

print("t1: ", t1)
print("t2: ", t2)
print("t3: ", t3)
print("t4: ", t4)
print("t5: ", t5)

print(Tree.tree_map(lambda x: x+1, t5))