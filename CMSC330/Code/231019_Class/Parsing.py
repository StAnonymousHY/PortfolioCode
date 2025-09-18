class Node:
    def __init__(self, t, value, left=None, right = None):
        self.type = t
        self.value = value
        self.left = left
        self.right = right
    
    def __str__(self):
        ret = str(self.value)
        if self.left:
            ret+=" "+str(self.left)
        if self.right:
            ret+=" "+str(self.right)
        
    def parser(self, toklst):
        tree, remain = self.parse_e(toklst)
        if remain == []:
            return tree
        else:
            raise SyntaxError("left over tokens")
        
    def parse_e(self, toklst):
        mtree, remain=self.parse_m(toklst)
        if len(remain) > 0 and remain[0] == "+":
            right, new_remain = self.parse_e(remain[1:])
            return Node("op", "+", mtree, right), new_remain
        elif len(remain)>0 and remain[0] == "-":
            right, new_remain = self.parse_e(remain[1:])
            return Node("op", "-", mtree, right), new_remain
        else:
            return mtree, remain
        
    def parse_m(self, toklst):
        ntree, remain = self.parse_n(toklst)
        
        if len(remain) > 0 and remain[0] in ["*", "/"]:
            left = ntree
            right, new_remain = self.parse_m(remain[1:])
            return Node("op", remain[0], left, right), new_remain
        else:
            return ntree, remain
        
    def parse_n(self, toklst):
        nxt=toklst[0]
        if nxt == "(":
            etree, remain = self.parse_e(toklst[1:])
            if len(remain) > 0 and remain[0] == ")":
                return etree, remain
            else:
                raise SyntaxError("Unbalanced parens")
        else:
            try:
                int(nxt)
            except:
                raise SyntaxError("expect a number. did not get it")
            return Node("num", int(nxt)), toklst[1:]