'''
Difference between NFA and DFA:
1. NFA allows epsilon symbol (empty string)
2. All DFAs are NFAs, but not all NFAs are DFAs
3. DFA has only 1 edge per action, but NFA can have more than 1 edge per action

NFA Pros:
Easy to build machine 

DFA Pros:
Easy to traverse the graph

How to convert NFA to DFA?
Say we have an NFA like:
1, a, 2
1, a, 3
State 2 and 3 are being confused, to convert this into a DFA, we combine the 2 confusing states together
1, a, (2,3)
This is a DFA

Epsilon-closure:
What is reachable by an epsilon transition and only by an epsilon transition. 
When we are dealing with NFA like
1, a or epsilon, 2
1, a, 3
2, a, 4
Then the combination of confusions of the DFA couting for 1 when "a" goes on would be 2, 3, and 4
Because there is an epsilon transition between 1 and 2, so when couting confusion state for 1, we take both 1 and 2 into account
so the result should be like the result of (1,2) go on with "a"
'''