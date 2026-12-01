class Solution:
    def fib(self, n: int) -> int:          
        oneBack = 0
        twoBack = 1
        if n == 0:
            return 0
        for i in range(2, n + 1):
                tempBack = oneBack + twoBack
                oneBack = twoBack
                twoBack = tempBack
             
        return twoBack
         
    
