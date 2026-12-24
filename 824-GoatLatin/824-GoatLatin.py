# Last updated: 12/24/2026, 11:47:50 AM
1class Solution:
2    def toGoatLatin(self, sentence: str) -> str:
3        vowels=set('aeiouAEIOU')
4        res=[]
5
6        for i,word in enumerate(sentence.split(" "),start=1):
7            stem=word if word[0] in vowels else word[1:]+word[0]
8            res.append(f"{stem}ma{'a'*i}")
9
10        return " ".join(res) 
11