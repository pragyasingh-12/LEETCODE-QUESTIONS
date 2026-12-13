class Solution {
    public int alternateDigitSum(int n) {
        int sum=0;
        while(n>0)
        {
            int ld=n%10;
            sum=ld-sum;  
            n=n/10;
        }
        return sum;
    }
}