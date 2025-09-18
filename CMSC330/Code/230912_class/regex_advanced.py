import re

pn = re.compile("(\d{3})(\d{3})(\d{4})")
match_goups = pn.match("1234567890")
print(match_goups.group(1))
print(match_goups.group(2))
print(match_goups.group(3))

mre = re.compile("Major: (([A-Za-z]|(\ ))+)")
mg = mre.match("Major: Comp Science")
print(mg.group(0))
print(mg.group(1))
print(mg.group(2))
print(mg.group(3))
print(mg.group(3,2,0))
print(mg.groups())
