'''
A pattern that describe a set of strings:
1. alphabet
2. concatenation
3. boolean (OR)
4. precedence
5. quantification

"a" -> set {"a"} describes only the string "a"
"hello" -> set {"hello"} describes the string "hello" (concatenation)
"hello|hi" -> set {"hello", "hi"} descibes the string "hello" OR "hi" (boolean operator "|")
"cl(i|y)ff" -> set {"cliff", "clyff"} describes the string "cliff" OR "clyff" (precedence)
    The scope of "|" operator extends to the start or end or another "|" or "()" ("()" is a pair of operator in order to show precedence)
"(0|1|2|3|4|5|6|7|8|9){2}" -> set of all two digit numbers in string format {"00", "01", ..., "99"} (quantification)
"(0|1|2|3|4|5|6|7|8|9){2, 5}" -> set of all two to five digit numbers in string format{"00", "01", ..., "99999"}
"(ha)*" -> set {"", "ha", "haha", ...} describes all the string that repeats "ha" from zero to infinite times   Kleene Closure
"a*" -> set {"", "a", "aa", ...}    Kleene Closure
"a+" -> set {"a", "aa", ...} (repeat at least one time)
"a?" -> set {"", "a"} (appear or not)
"." is a wild card that can represent anything
"^" outside of braket: start of string
"$": end of string
"[0-9]" -> set {"0", "1", "2", "3", "4", "5", "6", "7", "8", "9"}
"[A-Za-z]" = "[A-Z]|[a-z]"
"[0-9]{2}" -> set of all two digit numbers
"[ACE]" -> set {"A", "C", "E"}
"[^4-7]" -> set that describes anything except {"4", "5", "6", "7"}

^[0-9].*[^0-9]$     means that the string starts with a number from zero to nine, the middle of the string can be any character, and end with anything except number zero to nine
pattern (XXX)-XXX-XXXX => \(?[0-9]{3}\)?\-?[0-9]{3}\-?[0-9]{4}
'''

import re

my_re = re.compile("^[0-9].*[^0-9]$")

if my_re.match("18 older I am"):
    print(True)
else:
    print(False)
    
new_re = re.compile("\(?[0-9]{3}\)?\-?[0-9]{3}\-?[0-9]{4}")
print(new_re.match("3014549845"))

alternate = re.compile("^[A-Z]?([a-z][A-Z])*[a-z]?$")   #regex about alternate between cases
even_vowels = re.compile("^([^aeiou]*[aeiou][^aeiou]*[aeiou][^aeiou]*)*$")  #regex about even vowels
