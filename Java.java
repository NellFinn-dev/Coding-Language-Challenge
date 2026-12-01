class Solution {
    public int fib(int n) {
        if(n == 0)
        {
            return 0;
        }
        int termOne = 0;
        int termTwo = 1;

        for(int i = 2 ; i <= n; i++)
        {
            int tempTerm = termOne + termTwo;
            termOne = termTwo;
            termTwo = tempTerm;
        }
        return termTwo;
    }
}
