class Solution:
    def repeatedStringMatch(self, a: str, b: str) -> int:
        rep = math.ceil(len(b)/len(a))
        if b in a * rep : return rep
        elif b in a * (rep + 1) : return rep +1
        else : return -1
        