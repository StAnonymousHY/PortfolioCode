import re
from functools import reduce

def load_bounties(bounties):
    res = {}
    r = r'^([A-Za-z ]+): \$((\d{1,3},)?(\d{3},)*\d{1,3})$'
    for bounty in bounties:
        match = re.fullmatch(r,bounty)
        print(match)
        if match:
            res[match[1]] = match[2]
    return res

def total_bounty(bounties):
    data = load_bounties(bounties)
    bounty_amounts = list(map(lambda x: int(x.replace(',','')), data.values()))
    return reduce(lambda a, b: a+b, bounty_amounts,0)