class Solution {
    public long sum(long num) {
        long s=0;
        while(num>0) 
        {
            int ld=(int)(num%10);
            s=s+ld;
            num=num/10;
        }
        return s;
    }
    public long countPairs(int[] nums, int d) {
        int n=nums.length;
        long count=0;
        long[] digitSum=new long[n];
        for(int i=0;i<n;i++) 
        {
            digitSum[i]=sum(nums[i]);
        }
        long[] freq=new long[100];
        for(int j=0;j<n;j++) 
        {
            int left=j-d;
            if(left>=0) 
            {
                freq[ (int) digitSum[left] ]++;
            }
            count=count+freq[ (int) digitSum[j]];
        }
        return count;
    }
}
